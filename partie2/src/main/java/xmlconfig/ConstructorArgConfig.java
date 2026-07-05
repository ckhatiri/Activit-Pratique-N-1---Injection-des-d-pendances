package xmlconfig;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;

@XmlAccessorType(XmlAccessType.FIELD)
public class ConstructorArgConfig {

    @XmlAttribute
    private String ref; // référence vers un autre bean (id)

    @XmlAttribute
    private String value; // valeur littérale (String)

    public String getRef() {
        return ref;
    }

    public String getValue() {
        return value;
    }
}
