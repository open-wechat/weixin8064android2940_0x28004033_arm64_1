package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class x3 {

    /* renamed from: e, reason: collision with root package name */
    public static final x3 f434687e;

    /* renamed from: f, reason: collision with root package name */
    public static final x3 f434688f;

    /* renamed from: g, reason: collision with root package name */
    public static final x3 f434689g;

    /* renamed from: h, reason: collision with root package name */
    public static final x3 f434690h;

    /* renamed from: i, reason: collision with root package name */
    public static final x3 f434691i;

    /* renamed from: m, reason: collision with root package name */
    public static final x3 f434692m;

    /* renamed from: n, reason: collision with root package name */
    public static final x3 f434693n;

    /* renamed from: o, reason: collision with root package name */
    public static final x3 f434694o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ x3[] f434695p;

    /* renamed from: d, reason: collision with root package name */
    public final int f434696d;

    static {
        x3 x3Var = new x3("CLICK_LIVE_DEFAULT", 0, 0);
        f434687e = x3Var;
        x3 x3Var2 = new x3("CLICK_LIVE_CARD", 1, 1);
        f434688f = x3Var2;
        x3 x3Var3 = new x3("CLICK_LIVE_CARD_AVATAR_LIVING", 2, 2);
        f434689g = x3Var3;
        x3 x3Var4 = new x3("CLICK_CARD_AVATAR_LIVING", 3, 3);
        f434690h = x3Var4;
        x3 x3Var5 = new x3("CLICK_AVATAR_LIVING", 4, 4);
        f434691i = x3Var5;
        x3 x3Var6 = new x3("CLICK_SNSAD_ENTER_LIVE_ROOM", 5, 5);
        f434692m = x3Var6;
        x3 x3Var7 = new x3("CLICK_MIXED_TIMELINE_ENTER_LIVE_ROOM", 6, 6);
        f434693n = x3Var7;
        x3 x3Var8 = new x3("CLICK_JSAPI_HEJI_ENTER_LIVE_ROOM", 7, 1001);
        f434694o = x3Var8;
        x3[] x3VarArr = {x3Var, x3Var2, x3Var3, x3Var4, x3Var5, x3Var6, x3Var7, x3Var8};
        f434695p = x3VarArr;
        wh5.b.a(x3VarArr);
    }

    public x3(String str, int i16, int i17) {
        this.f434696d = i17;
    }

    public static x3 valueOf(String str) {
        return (x3) Enum.valueOf(x3.class, str);
    }

    public static x3[] values() {
        return (x3[]) f434695p.clone();
    }
}
