package zc1;

/* loaded from: classes5.dex */
public abstract class l0 {
    public static String a(Object obj) {
        StringBuilder sb6 = new StringBuilder("Token@");
        sb6.append(obj != null ? Integer.valueOf(obj.hashCode()) : "null");
        return sb6.toString();
    }
}
