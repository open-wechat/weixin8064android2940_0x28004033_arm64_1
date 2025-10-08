package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class t1 {

    /* renamed from: e, reason: collision with root package name */
    public static final t1 f434527e;

    /* renamed from: f, reason: collision with root package name */
    public static final t1 f434528f;

    /* renamed from: g, reason: collision with root package name */
    public static final t1 f434529g;

    /* renamed from: h, reason: collision with root package name */
    public static final t1 f434530h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ t1[] f434531i;

    /* renamed from: d, reason: collision with root package name */
    public final long f434532d;

    static {
        t1 t1Var = new t1("LIVE_EXIT_OK", 0, 1L);
        f434527e = t1Var;
        t1 t1Var2 = new t1("LIVE_EXIT_ERROR", 1, 2L);
        f434528f = t1Var2;
        t1 t1Var3 = new t1("LIVE_EXIT_CANCEL_TIMER", 2, 3L);
        f434529g = t1Var3;
        t1 t1Var4 = new t1("LIVE_EXIT_NOTHING", 3, 4L);
        f434530h = t1Var4;
        t1[] t1VarArr = {t1Var, t1Var2, t1Var3, t1Var4};
        f434531i = t1VarArr;
        wh5.b.a(t1VarArr);
    }

    public t1(String str, int i16, long j16) {
        this.f434532d = j16;
    }

    public static t1 valueOf(String str) {
        return (t1) Enum.valueOf(t1.class, str);
    }

    public static t1[] values() {
        return (t1[]) f434531i.clone();
    }
}
