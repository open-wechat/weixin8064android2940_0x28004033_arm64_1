package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class k1 {

    /* renamed from: e, reason: collision with root package name */
    public static final k1 f434057e;

    /* renamed from: f, reason: collision with root package name */
    public static final k1 f434058f;

    /* renamed from: g, reason: collision with root package name */
    public static final k1 f434059g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ k1[] f434060h;

    /* renamed from: d, reason: collision with root package name */
    public final int f434061d;

    static {
        k1 k1Var = new k1("CLICK_CLEAR_SCREEN", 0, 1);
        f434057e = k1Var;
        k1 k1Var2 = new k1("CLICK_CLEAR_SCREEN_CANCEL", 1, 2);
        f434058f = k1Var2;
        k1 k1Var3 = new k1("CLICK_CLEAR_SCREEN_MENU", 2, 3);
        f434059g = k1Var3;
        k1[] k1VarArr = {k1Var, k1Var2, k1Var3};
        f434060h = k1VarArr;
        wh5.b.a(k1VarArr);
    }

    public k1(String str, int i16, int i17) {
        this.f434061d = i17;
    }

    public static k1 valueOf(String str) {
        return (k1) Enum.valueOf(k1.class, str);
    }

    public static k1[] values() {
        return (k1[]) f434060h.clone();
    }
}
