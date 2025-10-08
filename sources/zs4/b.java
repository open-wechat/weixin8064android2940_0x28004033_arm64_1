package zs4;

import android.os.Looper;
import di5.l;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import wk5.n0;

/* loaded from: classes8.dex */
public abstract class b {
    public static final String a(String str, String tagName) {
        o.g(tagName, "tagName");
        if (str != null) {
            int I = n0.I(str, "<".concat(tagName), 0, false, 6, null);
            int iM = n0.M(str, "</" + tagName + '>', 0, false, 6, null);
            boolean z16 = false;
            if (I >= 0 && I < iM) {
                z16 = true;
            }
            if (z16) {
                StringBuilder sb6 = new StringBuilder();
                String strSubstring = str.substring(I, iM);
                o.f(strSubstring, "substring(...)");
                sb6.append(strSubstring);
                sb6.append("</");
                sb6.append(tagName);
                sb6.append('>');
                return sb6.toString();
            }
        }
        return null;
    }

    public static final Class b(Class clazz, int i16) {
        o.g(clazz, "clazz");
        Type genericSuperclass = clazz.getGenericSuperclass();
        o.f(genericSuperclass, "getGenericSuperclass(...)");
        while (!(genericSuperclass instanceof ParameterizedType)) {
            genericSuperclass = clazz.getSuperclass().getGenericSuperclass();
            o.f(genericSuperclass, "getGenericSuperclass(...)");
        }
        Type type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[i16];
        if (type instanceof Class) {
            return (Class) type;
        }
        return null;
    }

    public static final List c(List originList, int i16) {
        int size;
        o.g(originList, "originList");
        ArrayList arrayList = new ArrayList();
        int i17 = 0;
        do {
            int i18 = i16 * i17;
            i17++;
            size = i16 * i17;
            if (originList.size() <= size) {
                size = originList.size();
            }
            arrayList.add(originList.subList(i18, size));
        } while (size < originList.size());
        return arrayList;
    }

    public static final Map d(List list, l keyMethod) {
        o.g(list, "<this>");
        o.g(keyMethod, "keyMethod");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            linkedHashMap.put(keyMethod.invoke(obj), obj);
        }
        return linkedHashMap;
    }

    public static final Map e(JSONObject jSONObject, l transform) throws JSONException {
        o.g(jSONObject, "<this>");
        o.g(transform, "transform");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            o.d(next);
            Object obj = jSONObject.get(next);
            o.f(obj, "get(...)");
            map.put(next, transform.invoke(obj));
        }
        return map;
    }

    public static final int f(String str) throws NoSuchAlgorithmException {
        int iHashCode;
        if (str == null) {
            return 0;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            Charset UTF_8 = StandardCharsets.UTF_8;
            o.f(UTF_8, "UTF_8");
            byte[] bytes = str.getBytes(UTF_8);
            o.f(bytes, "getBytes(...)");
            iHashCode = new BigInteger(1, messageDigest.digest(bytes)).intValue();
        } catch (NoSuchAlgorithmException unused) {
            iHashCode = str.hashCode();
        }
        return iHashCode & Integer.MAX_VALUE;
    }

    public static final void g(di5.a block) {
        o.g(block, "block");
        if (o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            block.invoke();
            return;
        }
        ((t0) t0.f344539d).B(new a(block));
    }

    public static final String h(String str, String tagName) {
        o.g(tagName, "tagName");
        if (str == null) {
            return null;
        }
        return "<" + tagName + '>' + str + "</" + tagName + '>';
    }
}
