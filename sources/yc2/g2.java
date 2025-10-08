package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class g2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ g2[] f433898d;

    static {
        g2[] g2VarArr = {new g2("FINDER", 0, 1), new g2("ALIAS", 1, 2), new g2("WECHAT", 2, 3)};
        f433898d = g2VarArr;
        wh5.b.a(g2VarArr);
    }

    public g2(String str, int i16, int i17) {
    }

    public static g2 valueOf(String str) {
        return (g2) Enum.valueOf(g2.class, str);
    }

    public static g2[] values() {
        return (g2[]) f433898d.clone();
    }
}
