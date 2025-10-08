package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class o1 {

    /* renamed from: e, reason: collision with root package name */
    public static final o1 f434185e;

    /* renamed from: f, reason: collision with root package name */
    public static final o1 f434186f;

    /* renamed from: g, reason: collision with root package name */
    public static final o1 f434187g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ o1[] f434188h;

    /* renamed from: d, reason: collision with root package name */
    public final int f434189d;

    static {
        o1 o1Var = new o1("LIVE_COVER_DEFAULT", 0, 0);
        f434185e = o1Var;
        o1 o1Var2 = new o1("LIVE_COVER_FRONT_CAMERA", 1, 6);
        f434186f = o1Var2;
        o1 o1Var3 = new o1("LIVE_COVER_BACK_CAMERA", 2, 7);
        o1 o1Var4 = new o1("LIVE_COVER_ALBUM", 3, 8);
        f434187g = o1Var4;
        o1[] o1VarArr = {o1Var, o1Var2, o1Var3, o1Var4};
        f434188h = o1VarArr;
        wh5.b.a(o1VarArr);
    }

    public o1(String str, int i16, int i17) {
        this.f434189d = i17;
    }

    public static o1 valueOf(String str) {
        return (o1) Enum.valueOf(o1.class, str);
    }

    public static o1[] values() {
        return (o1[]) f434188h.clone();
    }
}
