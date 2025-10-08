package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class o2 {

    /* renamed from: e, reason: collision with root package name */
    public static final o2 f434190e;

    /* renamed from: f, reason: collision with root package name */
    public static final o2 f434191f;

    /* renamed from: g, reason: collision with root package name */
    public static final o2 f434192g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ o2[] f434193h;

    /* renamed from: d, reason: collision with root package name */
    public final int f434194d;

    static {
        o2 o2Var = new o2("INVALIDATE", 0, 0);
        f434190e = o2Var;
        o2 o2Var2 = new o2("AUDIO", 1, 1);
        f434191f = o2Var2;
        o2 o2Var3 = new o2("VIDEO", 2, 2);
        f434192g = o2Var3;
        o2[] o2VarArr = {o2Var, o2Var2, o2Var3};
        f434193h = o2VarArr;
        wh5.b.a(o2VarArr);
    }

    public o2(String str, int i16, int i17) {
        this.f434194d = i17;
    }

    public static o2 valueOf(String str) {
        return (o2) Enum.valueOf(o2.class, str);
    }

    public static o2[] values() {
        return (o2[]) f434193h.clone();
    }
}
