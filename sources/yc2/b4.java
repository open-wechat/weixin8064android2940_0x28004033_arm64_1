package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class b4 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b4[] f433761d;

    static {
        b4[] b4VarArr = {new b4("LIKE", 0, 1), new b4("COMMENT", 1, 2), new b4("FOLLOW", 2, 3), new b4("FAN", 3, 4)};
        f433761d = b4VarArr;
        wh5.b.a(b4VarArr);
    }

    public b4(String str, int i16, int i17) {
    }

    public static b4 valueOf(String str) {
        return (b4) Enum.valueOf(b4.class, str);
    }

    public static b4[] values() {
        return (b4[]) f433761d.clone();
    }
}
