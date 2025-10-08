package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class n2 {

    /* renamed from: e, reason: collision with root package name */
    public static final n2 f434156e;

    /* renamed from: f, reason: collision with root package name */
    public static final n2 f434157f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ n2[] f434158g;

    /* renamed from: d, reason: collision with root package name */
    public final int f434159d;

    static {
        n2 n2Var = new n2("OPEN", 0, 1);
        f434156e = n2Var;
        n2 n2Var2 = new n2("CLOSE", 1, 2);
        f434157f = n2Var2;
        n2[] n2VarArr = {n2Var, n2Var2, new n2("MIC_SETTING_NO", 2, 3), new n2("MIC_SETTING_REWARD", 3, 4), new n2("MIC_SETTING_FOLLOW", 4, 5), new n2("MIC_SETTING_BUY_PRODUCT", 5, 7)};
        f434158g = n2VarArr;
        wh5.b.a(n2VarArr);
    }

    public n2(String str, int i16, int i17) {
        this.f434159d = i17;
    }

    public static n2 valueOf(String str) {
        return (n2) Enum.valueOf(n2.class, str);
    }

    public static n2[] values() {
        return (n2[]) f434158g.clone();
    }
}
