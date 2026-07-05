# TP1 – Injection de dépendances

Ce dépôt contient le code source complet du TP, séparé en deux projets Maven indépendants.

## Structure

```
tp-injection-dependances/
├── partie1/   → Fondamentaux (IDao, IMetier, injection statique/dynamique/Spring XML/Spring annotations)
└── partie2/   → Mini framework d'injection de dépendances (XML via JAXB + annotations, injection constructeur/setter/field)
```

## Partie 1 – Compilation et exécution

```bash
cd partie1
mvn compile

# Injection statique
mvn exec:java -Dexec.mainClass="presentation.TestStatique"

# Injection dynamique (réflexivité)
mvn exec:java -Dexec.mainClass="presentation.TestDynamique"

# Spring - version XML
mvn exec:java -Dexec.mainClass="presentation.TestSpringXML"

# Spring - version annotations
mvn exec:java -Dexec.mainClass="presentation.TestSpringAnnotation"
```

> Si le plugin `exec-maven-plugin` n'est pas configuré, ouvrez simplement le projet
> dans votre IDE (IntelliJ / Eclipse) et exécutez chaque classe `main` directement.

## Partie 2 – Mini Framework

```bash
cd partie2
mvn compile

# Mode XML (JAXB)
mvn exec:java -Dexec.mainClass="presentation.TestMiniFrameworkXML"

# Mode annotations
mvn exec:java -Dexec.mainClass="presentation.TestMiniFrameworkAnnotations"
```

Le mini framework (`core.MiniContainer`) supporte :
- Configuration **XML** (mapping objet-XML via JAXB) — voir `partie2/src/main/resources/beans.xml`
- Configuration par **annotations** — voir les classes du package `metier`
- Injection par **constructeur**, **setter** et **field** (accès direct à l'attribut)

## Journal des commits

*(à compléter au fil de la séance : un commit toutes les ~30 min)*

| Date/Heure | Contenu du commit |
|---|---|
| | Création de la structure du projet + IDao/DaoImpl |
| | IMetier/MetierImpl + injection statique |
| | Injection dynamique |
| | Spring XML |
| | Spring annotations |
| | Mini framework - annotations + XML (JAXB) |
| | Mini framework - injection constructeur/setter/field |

## Notes / limites connues du mini framework

- Pas de gestion de portée (singleton/prototype) : chaque bean est un singleton implicite dans la map interne.
- Pas de détection des dépendances circulaires.
- Les valeurs littérales (`value=`) sont limitées au type `String` (pas de conversion automatique en `int`, `boolean`, etc.).
