package zr1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import ym5.l;

/* loaded from: classes3.dex */
public abstract class f {
    public static void a(Map map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        Object[] objArr = {null};
        d(map, new b(objArr));
        Object obj = objArr[0];
        if (obj == null) {
            return;
        }
        d(map, new c(obj));
        m2.e("Amoeba.ParamsUtils", "[compressMaxLengthParams] maxLengthParam : " + obj, null);
    }

    public static Map b(Map map) {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Object obj : map.keySet()) {
            if (obj instanceof String) {
                Object obj2 = map.get(obj);
                if (obj2 instanceof Map) {
                    map2.put((String) obj, b((Map) obj2));
                } else {
                    map2.put((String) obj, obj2);
                }
            }
        }
        return map2;
    }

    public static Object c(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object objC = c(it.next());
                    if (objC != null) {
                        jSONArray.put(objC);
                    }
                }
                return jSONArray;
            } catch (Exception e16) {
                m2.e("Amoeba.ParamsUtils", "[genJSONObject] object : " + obj + ", throw Exception : " + e16.getMessage(), null);
            }
        } else if (obj instanceof Map) {
            Map map = (Map) obj;
            try {
                JSONObject jSONObject = new JSONObject();
                for (Object obj2 : map.keySet()) {
                    Object obj3 = map.get(obj2);
                    if (obj3 != null && (obj2 instanceof String) && (!(obj3 instanceof String) || !l.e((String) obj3))) {
                        String str = (String) obj2;
                        String lowerCase = str.toLowerCase(Locale.ROOT);
                        if (!l.c(lowerCase, str)) {
                            if (a.j()) {
                                m2.e("Amoeba.ParamsUtils", "[genJSONObject] key contain upperCase, key : " + obj2, null);
                            } else {
                                Objects.toString(obj2);
                            }
                        }
                        Object objC2 = c(map.get(obj2));
                        if (objC2 != null) {
                            jSONObject.put(lowerCase, objC2);
                        }
                    }
                }
                return jSONObject;
            } catch (Exception e17) {
                m2.e("Amoeba.ParamsUtils", "[genJSONObject] object : " + obj + ", throw Exception : " + e17.getMessage(), null);
            }
        } else {
            if (!(obj instanceof Set)) {
                if (!(obj instanceof String) && !(obj instanceof StringBuilder) && !(obj instanceof StringBuffer)) {
                    if ((obj instanceof Number) || (obj instanceof JSONObject) || (obj instanceof JSONArray)) {
                        return obj;
                    }
                    m2.e("Amoeba.ParamsUtils", "[genJSONObject] type is error, object : " + obj + ", type : " + obj.getClass(), null);
                    return obj.toString();
                }
                String string = obj.toString();
                try {
                    if (string.contains(",")) {
                        if (string.contains("|")) {
                            m2.e("Amoeba.ParamsUtils", "[genJSONObject] str contain '|' , str : ".concat(string), null);
                        }
                        return string.replace(",", "|");
                    }
                } catch (Exception e18) {
                    m2.e("Amoeba.ParamsUtils", "[genJSONObject] object : " + obj + ", throw Exception : " + e18.getMessage(), null);
                }
                return string;
            }
            Set set = (Set) obj;
            try {
                JSONArray jSONArray2 = new JSONArray();
                Iterator it5 = set.iterator();
                while (it5.hasNext()) {
                    Object objC3 = c(it5.next());
                    if (objC3 != null) {
                        jSONArray2.put(objC3);
                    }
                }
                return jSONArray2;
            } catch (Exception e19) {
                m2.e("Amoeba.ParamsUtils", "[genJSONObject] object : " + obj + ", throw Exception : " + e19.getMessage(), null);
            }
        }
        return null;
    }

    public static boolean d(Object obj, d dVar) {
        if (obj != null && dVar != null) {
            if (obj instanceof List) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    if (d(it.next(), dVar)) {
                        return true;
                    }
                }
            } else if (obj instanceof Map) {
                Map map = (Map) obj;
                if (dVar.a(map)) {
                    return true;
                }
                Iterator it5 = map.values().iterator();
                while (it5.hasNext()) {
                    if (d(it5.next(), dVar)) {
                        return true;
                    }
                }
            } else if (obj instanceof Set) {
                Iterator it6 = ((Set) obj).iterator();
                while (it6.hasNext()) {
                    if (d(it6.next(), dVar)) {
                        return true;
                    }
                }
            } else if (obj instanceof String) {
            } else if (obj instanceof Number) {
            }
        }
        return false;
    }
}
