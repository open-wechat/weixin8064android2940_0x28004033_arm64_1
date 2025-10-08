package zm5;

import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public abstract class e implements Serializable {

    /* renamed from: o, reason: collision with root package name */
    public static final e f446334o = new b();

    /* renamed from: p, reason: collision with root package name */
    public static final e f446335p;

    /* renamed from: q, reason: collision with root package name */
    public static final ThreadLocal f446336q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f446337d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f446338e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f446339f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f446340g = true;

    /* renamed from: h, reason: collision with root package name */
    public String f446341h = "[";

    /* renamed from: i, reason: collision with root package name */
    public String f446342i = "]";

    /* renamed from: m, reason: collision with root package name */
    public boolean f446343m = false;

    /* renamed from: n, reason: collision with root package name */
    public String f446344n = ",";

    static {
        new c();
        f446335p = new d();
        f446336q = new ThreadLocal();
    }

    public static void d(Object obj) {
        if (obj != null) {
            ThreadLocal threadLocal = f446336q;
            Map weakHashMap = (Map) threadLocal.get();
            if (weakHashMap == null) {
                weakHashMap = new WeakHashMap();
                threadLocal.set(weakHashMap);
            }
            weakHashMap.put(obj, null);
        }
    }

    public static void e(Object obj) {
        if (obj != null) {
            ThreadLocal threadLocal = f446336q;
            Map map = (Map) threadLocal.get();
            if (map != null) {
                map.remove(obj);
                if (map.isEmpty()) {
                    threadLocal.set(null);
                }
            }
        }
    }

    public void a(StringBuffer stringBuffer, String str, Object obj, boolean z16) {
        Map map = (Map) f446336q.get();
        int i16 = 0;
        if ((map != null && map.containsKey(obj)) && !(obj instanceof Number) && !(obj instanceof Boolean) && !(obj instanceof Character)) {
            if (obj == null) {
                throw new NullPointerException("Cannot get the toString of a null identity");
            }
            stringBuffer.append(obj.getClass().getName());
            stringBuffer.append('@');
            stringBuffer.append(Integer.toHexString(System.identityHashCode(obj)));
            return;
        }
        d(obj);
        try {
            if (obj instanceof Collection) {
                if (z16) {
                    stringBuffer.append((Collection) obj);
                } else {
                    b(stringBuffer, str, ((Collection) obj).size());
                }
            } else if (obj instanceof Map) {
                if (z16) {
                    stringBuffer.append((Map) obj);
                } else {
                    b(stringBuffer, str, ((Map) obj).size());
                }
            } else if (obj instanceof long[]) {
                if (z16) {
                    long[] jArr = (long[]) obj;
                    stringBuffer.append("{");
                    while (i16 < jArr.length) {
                        if (i16 > 0) {
                            stringBuffer.append(",");
                        }
                        stringBuffer.append(jArr[i16]);
                        i16++;
                    }
                    stringBuffer.append("}");
                } else {
                    b(stringBuffer, str, ((long[]) obj).length);
                }
            } else if (obj instanceof int[]) {
                if (z16) {
                    int[] iArr = (int[]) obj;
                    stringBuffer.append("{");
                    while (i16 < iArr.length) {
                        if (i16 > 0) {
                            stringBuffer.append(",");
                        }
                        stringBuffer.append(iArr[i16]);
                        i16++;
                    }
                    stringBuffer.append("}");
                } else {
                    b(stringBuffer, str, ((int[]) obj).length);
                }
            } else if (obj instanceof short[]) {
                if (z16) {
                    short[] sArr = (short[]) obj;
                    stringBuffer.append("{");
                    while (i16 < sArr.length) {
                        if (i16 > 0) {
                            stringBuffer.append(",");
                        }
                        stringBuffer.append((int) sArr[i16]);
                        i16++;
                    }
                    stringBuffer.append("}");
                } else {
                    b(stringBuffer, str, ((short[]) obj).length);
                }
            } else if (obj instanceof byte[]) {
                if (z16) {
                    byte[] bArr = (byte[]) obj;
                    stringBuffer.append("{");
                    while (i16 < bArr.length) {
                        if (i16 > 0) {
                            stringBuffer.append(",");
                        }
                        stringBuffer.append((int) bArr[i16]);
                        i16++;
                    }
                    stringBuffer.append("}");
                } else {
                    b(stringBuffer, str, ((byte[]) obj).length);
                }
            } else if (obj instanceof char[]) {
                if (z16) {
                    char[] cArr = (char[]) obj;
                    stringBuffer.append("{");
                    while (i16 < cArr.length) {
                        if (i16 > 0) {
                            stringBuffer.append(",");
                        }
                        stringBuffer.append(cArr[i16]);
                        i16++;
                    }
                    stringBuffer.append("}");
                } else {
                    b(stringBuffer, str, ((char[]) obj).length);
                }
            } else if (obj instanceof double[]) {
                if (z16) {
                    double[] dArr = (double[]) obj;
                    stringBuffer.append("{");
                    while (i16 < dArr.length) {
                        if (i16 > 0) {
                            stringBuffer.append(",");
                        }
                        stringBuffer.append(dArr[i16]);
                        i16++;
                    }
                    stringBuffer.append("}");
                } else {
                    b(stringBuffer, str, ((double[]) obj).length);
                }
            } else if (obj instanceof float[]) {
                if (z16) {
                    float[] fArr = (float[]) obj;
                    stringBuffer.append("{");
                    while (i16 < fArr.length) {
                        if (i16 > 0) {
                            stringBuffer.append(",");
                        }
                        stringBuffer.append(fArr[i16]);
                        i16++;
                    }
                    stringBuffer.append("}");
                } else {
                    b(stringBuffer, str, ((float[]) obj).length);
                }
            } else if (obj instanceof boolean[]) {
                if (z16) {
                    boolean[] zArr = (boolean[]) obj;
                    stringBuffer.append("{");
                    while (i16 < zArr.length) {
                        if (i16 > 0) {
                            stringBuffer.append(",");
                        }
                        stringBuffer.append(zArr[i16]);
                        i16++;
                    }
                    stringBuffer.append("}");
                } else {
                    b(stringBuffer, str, ((boolean[]) obj).length);
                }
            } else if (obj.getClass().isArray()) {
                if (z16) {
                    Object[] objArr = (Object[]) obj;
                    stringBuffer.append("{");
                    while (i16 < objArr.length) {
                        Object obj2 = objArr[i16];
                        if (i16 > 0) {
                            stringBuffer.append(",");
                        }
                        if (obj2 == null) {
                            stringBuffer.append("<null>");
                        } else {
                            a(stringBuffer, str, obj2, true);
                        }
                        i16++;
                    }
                    stringBuffer.append("}");
                } else {
                    b(stringBuffer, str, ((Object[]) obj).length);
                }
            } else if (z16) {
                stringBuffer.append(obj);
            } else {
                stringBuffer.append("<");
                stringBuffer.append(c(obj.getClass()));
                stringBuffer.append(">");
            }
        } finally {
            e(obj);
        }
    }

    public void b(StringBuffer stringBuffer, String str, int i16) {
        stringBuffer.append("<size=");
        stringBuffer.append(i16);
        stringBuffer.append(">");
    }

    public String c(Class cls) {
        Map map = ym5.b.f437863a;
        if (cls == null) {
            return "";
        }
        String name = cls.getName();
        if (name.length() == 0) {
            return "";
        }
        bn5.a aVar = new bn5.a();
        if (name.startsWith("[")) {
            while (name.charAt(0) == '[') {
                name = name.substring(1);
                aVar.c("[]");
            }
            if (name.charAt(0) == 'L' && name.charAt(name.length() - 1) == ';') {
                name = name.substring(1, name.length() - 1);
            }
        }
        HashMap map2 = (HashMap) ym5.b.f437866d;
        if (map2.containsKey(name)) {
            name = (String) map2.get(name);
        }
        int iLastIndexOf = name.lastIndexOf(46);
        int iIndexOf = name.indexOf(36, iLastIndexOf != -1 ? iLastIndexOf + 1 : 0);
        String strSubstring = name.substring(iLastIndexOf + 1);
        if (iIndexOf != -1) {
            strSubstring = strSubstring.replace('$', '.');
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(strSubstring);
        stringBuffer.append(aVar);
        return stringBuffer.toString();
    }
}
