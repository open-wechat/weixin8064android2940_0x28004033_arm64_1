package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j1 {

    /* renamed from: e, reason: collision with root package name */
    public static final j1 f434038e;

    /* renamed from: f, reason: collision with root package name */
    public static final j1 f434039f;

    /* renamed from: g, reason: collision with root package name */
    public static final j1 f434040g;

    /* renamed from: h, reason: collision with root package name */
    public static final j1 f434041h;

    /* renamed from: i, reason: collision with root package name */
    public static final j1 f434042i;

    /* renamed from: m, reason: collision with root package name */
    public static final j1 f434043m;

    /* renamed from: n, reason: collision with root package name */
    public static final j1 f434044n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ j1[] f434045o;

    /* renamed from: d, reason: collision with root package name */
    public final int f434046d;

    static {
        j1 j1Var = new j1("CAST_SCREEN_EXPOSE", 0, 1);
        f434038e = j1Var;
        j1 j1Var2 = new j1("CAST_SCREEN_CLICK_MENU", 1, 2);
        f434039f = j1Var2;
        j1 j1Var3 = new j1("CAST_SCREEN_DEVICE_EXPOSE", 2, 3);
        f434040g = j1Var3;
        j1 j1Var4 = new j1("CAST_SCREEN_CLICK_DEVICE", 3, 4);
        f434041h = j1Var4;
        j1 j1Var5 = new j1("CAST_SCREEN_SUCCESS", 4, 5);
        f434042i = j1Var5;
        j1 j1Var6 = new j1("CAST_SCREEN_BREAK", 5, 6);
        f434043m = j1Var6;
        j1 j1Var7 = new j1("CAST_SCREEN_TIMEOUT", 6, 7);
        f434044n = j1Var7;
        j1[] j1VarArr = {j1Var, j1Var2, j1Var3, j1Var4, j1Var5, j1Var6, j1Var7};
        f434045o = j1VarArr;
        wh5.b.a(j1VarArr);
    }

    public j1(String str, int i16, int i17) {
        this.f434046d = i17;
    }

    public static j1 valueOf(String str) {
        return (j1) Enum.valueOf(j1.class, str);
    }

    public static j1[] values() {
        return (j1[]) f434045o.clone();
    }
}
