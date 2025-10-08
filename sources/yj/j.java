package yj;

import java.util.HashMap;
import java.util.Map;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* loaded from: classes9.dex */
public abstract class j {
    public static void a(Map map, String str, String str2, Node node, int i16) {
        if (node.getNodeName().equals("#text")) {
            map.put(str, node.getNodeValue());
            map.put(str2, node.getNodeValue());
            return;
        }
        if (node.getNodeName().equals("#cdata-section")) {
            map.put(str, node.getNodeValue());
            map.put(str2, node.getNodeValue());
            return;
        }
        String str3 = str + "." + node.getNodeName();
        String str4 = str2 + "." + node.getNodeName();
        if (i16 > 0) {
            str3 = str3 + i16;
            map.put(str3, node.getNodeValue());
            str4 = str4 + "#" + i16;
            map.put(str4, node.getNodeValue());
        } else {
            map.put(str3, node.getNodeValue());
            map.put(str4, node.getNodeValue());
        }
        NamedNodeMap attributes = node.getAttributes();
        if (attributes != null) {
            for (int i17 = 0; i17 < attributes.getLength(); i17++) {
                Node nodeItem = attributes.item(i17);
                map.put(str3 + ".$" + nodeItem.getNodeName(), nodeItem.getNodeValue());
                map.put(str4 + ".$" + nodeItem.getNodeName(), nodeItem.getNodeValue());
            }
        }
        HashMap map2 = new HashMap();
        NodeList childNodes = node.getChildNodes();
        for (int i18 = 0; i18 < childNodes.getLength(); i18++) {
            Node nodeItem2 = childNodes.item(i18);
            Integer num = (Integer) map2.get(nodeItem2.getNodeName());
            int iIntValue = num == null ? 0 : num.intValue();
            a(map, str3, str4, nodeItem2, iIntValue);
            map2.put(nodeItem2.getNodeName(), Integer.valueOf(iIntValue + 1));
        }
    }
}
