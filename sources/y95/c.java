package y95;

import qy1.d;

/* loaded from: classes6.dex */
public abstract class c {
    public static boolean a() {
        StringBuilder sb6 = new StringBuilder(8);
        try {
            sb6.append(ke3.b.a("\u0085\u008b\u0089\u0082\u0084\u0084\u0083\u00ad\u00ac\u00b0\u00ac\u0086\u00aa\u00ba\u008b\u00b0\u00b8\u00b6\u00b2\u00bd\u00b7\u008c\u00ad\u00a1\u00a2\u0090\u00a5\u00a8\u00a4\u00be\u00a2\u00a4\u00a5\u00b3\u00b5\u00b3\u00a7\u00b1"));
            String string = sb6.toString();
            sb6.delete(0, sb6.length());
            sb6.append(((c.class.hashCode() >>> 31) | 1) ^ 1);
            return !sb6.toString().equals(b(string, sb6.toString()));
        } catch (Throwable unused) {
            String string2 = sb6.toString();
            sb6.delete(0, sb6.length());
            sb6.append(((c.class.hashCode() >>> 31) | 1) ^ 1);
            return !sb6.toString().equals(b(string2, sb6.toString()));
        }
    }

    public static String b(String str, String str2) {
        return d.g().j(str, str2, false, true);
    }
}
