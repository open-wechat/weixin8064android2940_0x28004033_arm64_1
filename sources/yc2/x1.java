package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class x1 {

    /* renamed from: e, reason: collision with root package name */
    public static final x1 f434681e;

    /* renamed from: f, reason: collision with root package name */
    public static final x1 f434682f;

    /* renamed from: g, reason: collision with root package name */
    public static final x1 f434683g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ x1[] f434684h;

    /* renamed from: d, reason: collision with root package name */
    public final int f434685d;

    static {
        x1 x1Var = new x1("EXPOSE", 0, 1);
        f434681e = x1Var;
        x1 x1Var2 = new x1("CLICK_2_FOLLOW", 1, 2);
        f434682f = x1Var2;
        x1 x1Var3 = new x1("CLICK_2_PROFILE", 2, 3);
        x1 x1Var4 = new x1("CLICK_2_AD_PROFILE", 3, 5);
        f434683g = x1Var4;
        x1[] x1VarArr = {x1Var, x1Var2, x1Var3, x1Var4, new x1("CLICK_2_FOLLOW_AND_AUDIENCE", 4, 6)};
        f434684h = x1VarArr;
        wh5.b.a(x1VarArr);
    }

    public x1(String str, int i16, int i17) {
        this.f434685d = i17;
    }

    public static x1 valueOf(String str) {
        return (x1) Enum.valueOf(x1.class, str);
    }

    public static x1[] values() {
        return (x1[]) f434684h.clone();
    }
}
