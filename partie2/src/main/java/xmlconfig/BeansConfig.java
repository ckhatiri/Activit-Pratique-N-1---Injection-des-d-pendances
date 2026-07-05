package xmlconfig;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.ArrayList;
import java.util.List;

/**
 * Racine du fichier XML de configuration (équivalent du <beans> de Spring).
 * Mapping Objet-XML (OXM) réalisé avec JAXB.
 */
@XmlRootElement(name = "beans")
@XmlAccessorType(XmlAccessType.FIELD)
public class BeansConfig {

    @XmlElement(name = "bean")
    private List<BeanConfig> beans = new ArrayList<>();

    public List<BeanConfig> getBeans() {
        return beans;
    }

    public void setBeans(List<BeanConfig> beans) {
        this.beans = beans;
    }
}
