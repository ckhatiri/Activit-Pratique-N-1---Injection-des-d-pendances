package xmlconfig;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;

import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
public class BeanConfig {

    @XmlAttribute
    private String id;

    @XmlAttribute
    private String classe; // nom complet (FQCN) de la classe à instancier

    @XmlAttribute
    private String injectionType; // "constructor", "setter" ou "field"

    @XmlElement(name = "constructor-arg")
    private List<ConstructorArgConfig> constructorArgs = new ArrayList<>();

    @XmlElement(name = "property")
    private List<PropertyConfig> properties = new ArrayList<>();

    public String getId() {
        return id;
    }

    public String getClasse() {
        return classe;
    }

    public String getInjectionType() {
        return injectionType;
    }

    public List<ConstructorArgConfig> getConstructorArgs() {
        return constructorArgs;
    }

    public List<PropertyConfig> getProperties() {
        return properties;
    }
}
