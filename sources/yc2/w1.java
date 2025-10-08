package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class w1 {

    /* renamed from: e, reason: collision with root package name */
    public static final w1 f434651e;

    /* renamed from: f, reason: collision with root package name */
    public static final w1 f434652f;

    /* renamed from: g, reason: collision with root package name */
    public static final w1 f434653g;

    /* renamed from: h, reason: collision with root package name */
    public static final w1 f434654h;

    /* renamed from: i, reason: collision with root package name */
    public static final w1 f434655i;

    /* renamed from: m, reason: collision with root package name */
    public static final w1 f434656m;

    /* renamed from: n, reason: collision with root package name */
    public static final w1 f434657n;

    /* renamed from: o, reason: collision with root package name */
    public static final w1 f434658o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ w1[] f434659p;

    /* renamed from: d, reason: collision with root package name */
    public final int f434660d;

    static {
        w1 w1Var = new w1("LIVE_FLOAT_ACTION_UNKNOWN", 0, 0);
        f434651e = w1Var;
        w1 w1Var2 = new w1("LIVE_FLOAT_ACTION_MAXIMIZE", 1, 1);
        f434652f = w1Var2;
        w1 w1Var3 = new w1("LIVE_FLOAT_ACTION_COLLAPSE_ANIMATION", 2, 2);
        f434653g = w1Var3;
        w1 w1Var4 = new w1("LIVE_FLOAT_ACTION_MINIMIZE_INTERACTIVE", 3, 3);
        f434654h = w1Var4;
        w1 w1Var5 = new w1("LIVE_FLOAT_ACTION_MINIMIZE_FOR_WEAPP", 4, 4);
        f434655i = w1Var5;
        w1 w1Var6 = new w1("LIVE_FLOAT_ACTION_MINIMIZE_FOR_BG", 5, 5);
        f434656m = w1Var6;
        w1 w1Var7 = new w1("LIVE_FLOAT_ACTION_ENTER_PROFILE", 6, 6);
        f434657n = w1Var7;
        w1 w1Var8 = new w1("VISITOR_CLICK_ENTER_LOTTERY_RECORD", 7, 7);
        f434658o = w1Var8;
        w1[] w1VarArr = {w1Var, w1Var2, w1Var3, w1Var4, w1Var5, w1Var6, w1Var7, w1Var8};
        f434659p = w1VarArr;
        wh5.b.a(w1VarArr);
    }

    public w1(String str, int i16, int i17) {
        this.f434660d = i17;
    }

    public static w1 valueOf(String str) {
        return (w1) Enum.valueOf(w1.class, str);
    }

    public static w1[] values() {
        return (w1[]) f434659p.clone();
    }
}
