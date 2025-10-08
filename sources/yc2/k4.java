package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class k4 {

    /* renamed from: e, reason: collision with root package name */
    public static final k4 f434067e;

    /* renamed from: f, reason: collision with root package name */
    public static final k4 f434068f;

    /* renamed from: g, reason: collision with root package name */
    public static final k4 f434069g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ k4[] f434070h;

    /* renamed from: d, reason: collision with root package name */
    public final int f434071d;

    static {
        k4 k4Var = new k4("UNKNOWN", 0, -1);
        f434067e = k4Var;
        k4 k4Var2 = new k4("ANCHOR", 1, 1);
        f434068f = k4Var2;
        k4 k4Var3 = new k4("LINKMIC_VISITOR", 2, 2);
        f434069g = k4Var3;
        k4[] k4VarArr = {k4Var, k4Var2, k4Var3};
        f434070h = k4VarArr;
        wh5.b.a(k4VarArr);
    }

    public k4(String str, int i16, int i17) {
        this.f434071d = i17;
    }

    public static k4 valueOf(String str) {
        return (k4) Enum.valueOf(k4.class, str);
    }

    public static k4[] values() {
        return (k4[]) f434070h.clone();
    }
}
