package core;

import annotations.Component;
import annotations.InjectConstructor;
import annotations.InjectField;
import annotations.InjectSetter;
import annotations.Value;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import xmlconfig.BeanConfig;
import xmlconfig.BeansConfig;
import xmlconfig.ConstructorArgConfig;
import xmlconfig.PropertyConfig;

import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/**
 * Mini Framework d'injection de dépendances (mini IoC container).
 *
 * Supporte :
 *  - Configuration XML (JAXB / OXM)
 *  - Configuration par annotations
 *  - Injection par constructeur, setter ou field (attribut direct)
 */
public class MiniContainer {

    private final Map<String, Object> beans = new HashMap<>();

    // =========================================================
    // MODE XML
    // =========================================================
    public void loadFromXML(String xmlFilePath) throws Exception {
        JAXBContext ctx = JAXBContext.newInstance(BeansConfig.class);
        Unmarshaller unmarshaller = ctx.createUnmarshaller();
        BeansConfig config = (BeansConfig) unmarshaller.unmarshal(new File(xmlFilePath));

        // 1ère passe : instancier tous les beans avec un constructeur vide
        for (BeanConfig bc : config.getBeans()) {
            if ("constructor".equals(bc.getInjectionType())) {
                continue; // sera instancié directement avec les bons arguments plus bas
            }
            Class<?> clazz = Class.forName(bc.getClasse());
            Object instance = clazz.getDeclaredConstructor().newInstance();
            beans.put(bc.getId(), instance);
        }

        // 2ème passe : traiter l'injection par constructeur (nécessite les refs déjà connues)
        for (BeanConfig bc : config.getBeans()) {
            if ("constructor".equals(bc.getInjectionType())) {
                Object instance = injectByConstructorXML(bc);
                beans.put(bc.getId(), instance);
            }
        }

        // 3ème passe : injection setter / field pour les autres beans
        for (BeanConfig bc : config.getBeans()) {
            Object instance = beans.get(bc.getId());
            Class<?> clazz = instance.getClass();

            if ("setter".equals(bc.getInjectionType())) {
                for (PropertyConfig p : bc.getProperties()) {
                    injectBySetter(instance, clazz, p.getName(), resolveValue(p));
                }
            } else if ("field".equals(bc.getInjectionType())) {
                for (PropertyConfig p : bc.getProperties()) {
                    injectByField(instance, clazz, p.getName(), resolveValue(p));
                }
            }
        }
    }

    private Object resolveValue(PropertyConfig p) {
        return p.getRef() != null ? beans.get(p.getRef()) : p.getValue();
    }

    private Object injectByConstructorXML(BeanConfig bc) throws Exception {
        Class<?> clazz = Class.forName(bc.getClasse());

        Object[] args = new Object[bc.getConstructorArgs().size()];
        Class<?>[] types = new Class<?>[args.length];

        for (int i = 0; i < args.length; i++) {
            ConstructorArgConfig arg = bc.getConstructorArgs().get(i);
            if (arg.getRef() != null) {
                args[i] = beans.get(arg.getRef());
                // On prend la 1ère interface implémentée comme type de paramètre attendu
                types[i] = args[i].getClass().getInterfaces().length > 0
                        ? args[i].getClass().getInterfaces()[0]
                        : args[i].getClass();
            } else {
                args[i] = arg.getValue();
                types[i] = String.class;
            }
        }

        Constructor<?> constructor = clazz.getDeclaredConstructor(types);
        constructor.setAccessible(true);
        return constructor.newInstance(args);
    }

    // =========================================================
    // MODE ANNOTATIONS
    // =========================================================
    public void loadFromAnnotations(String... classNames) throws Exception {
        // 1ère passe : instancier tous les beans (constructeur vide par défaut)
        for (String cn : classNames) {
            Class<?> clazz = Class.forName(cn);
            if (clazz.isAnnotationPresent(Component.class)) {
                Component comp = clazz.getAnnotation(Component.class);
                String id = comp.id().isEmpty() ? decapitalize(clazz.getSimpleName()) : comp.id();

                boolean hasConstructorInjection = hasInjectConstructor(clazz);
                if (!hasConstructorInjection) {
                    Object instance = clazz.getDeclaredConstructor().newInstance();
                    beans.put(id, instance);
                } else {
                    beans.put(id, null); // sera créé en 2ème passe
                }
            }
        }

        // 2ème passe : injection par constructeur (pour les beans pas encore créés)
        for (Map.Entry<String, Object> entry : beans.entrySet()) {
            if (entry.getValue() != null) continue;
            String id = entry.getKey();

            for (String cn : classNames) {
                Class<?> clazz = Class.forName(cn);
                Component comp = clazz.getAnnotation(Component.class);
                if (comp == null) continue;
                String cid = comp.id().isEmpty() ? decapitalize(clazz.getSimpleName()) : comp.id();
                if (!cid.equals(id)) continue;

                for (Constructor<?> c : clazz.getDeclaredConstructors()) {
                    if (c.isAnnotationPresent(InjectConstructor.class)) {
                        String[] refs = c.getAnnotation(InjectConstructor.class).refs();
                        Object[] args = new Object[refs.length];
                        for (int i = 0; i < refs.length; i++) {
                            args[i] = beans.get(refs[i]);
                        }
                        c.setAccessible(true);
                        beans.put(id, c.newInstance(args));
                    }
                }
            }
        }

        // 3ème passe : injection field / setter / value
        for (Object instance : beans.values()) {
            if (instance == null) continue;
            Class<?> clazz = instance.getClass();

            // Injection directe sur l'attribut (Field)
            for (Field f : clazz.getDeclaredFields()) {
                if (f.isAnnotationPresent(InjectField.class)) {
                    String ref = f.getAnnotation(InjectField.class).ref();
                    injectByField(instance, clazz, f.getName(), beans.get(ref));
                }
                if (f.isAnnotationPresent(Value.class)) {
                    f.setAccessible(true);
                    f.set(instance, f.getAnnotation(Value.class).value());
                }
            }

            // Injection par setter
            for (Method m : clazz.getDeclaredMethods()) {
                if (m.isAnnotationPresent(InjectSetter.class)) {
                    String ref = m.getAnnotation(InjectSetter.class).ref();
                    m.setAccessible(true);
                    m.invoke(instance, beans.get(ref));
                }
            }
        }
    }

    private boolean hasInjectConstructor(Class<?> clazz) {
        for (Constructor<?> c : clazz.getDeclaredConstructors()) {
            if (c.isAnnotationPresent(InjectConstructor.class)) return true;
        }
        return false;
    }

    private String decapitalize(String s) {
        return s.substring(0, 1).toLowerCase() + s.substring(1);
    }

    // =========================================================
    // Utilitaires communs d'injection par réflexivité
    // =========================================================
    private void injectByField(Object instance, Class<?> clazz, String fieldName, Object value) throws Exception {
        Field f = clazz.getDeclaredField(fieldName);
        f.setAccessible(true);
        f.set(instance, value);
    }

    private void injectBySetter(Object instance, Class<?> clazz, String fieldName, Object value) throws Exception {
        String setterName = "set" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
        for (Method m : clazz.getMethods()) {
            if (m.getName().equals(setterName) && m.getParameterCount() == 1) {
                m.invoke(instance, value);
                return;
            }
        }
        throw new NoSuchMethodException(setterName + " introuvable dans " + clazz.getName());
    }

    public Object getBean(String id) {
        return beans.get(id);
    }
}
