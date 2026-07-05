package xmlconfig;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;

@XmlAccessorType(XmlAccessType.FIELD)
public class PropertyConfig {

    @XmlAttribute
    private String name; // nom de l'attribut ou du setter (sans "set")

    @XmlAttribute
    private String ref; // référence vers un autre bean

    @XmlAttribute
    private String value; // valeur littérale

    public String getName() {
        return name;
    }

    public String getRef() {
        return ref;
    }

    public String getValue() {
        return value;
    }
}
