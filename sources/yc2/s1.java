package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class s1 {

    /* renamed from: e, reason: collision with root package name */
    public static final s1 f434493e;

    /* renamed from: f, reason: collision with root package name */
    public static final s1 f434494f;

    /* renamed from: g, reason: collision with root package name */
    public static final s1 f434495g;

    /* renamed from: h, reason: collision with root package name */
    public static final s1 f434496h;

    /* renamed from: i, reason: collision with root package name */
    public static final s1 f434497i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ s1[] f434498m;

    /* renamed from: d, reason: collision with root package name */
    public final long f434499d;

    static {
        s1 s1Var = new s1("LIVE_LIVING", 0, 1L);
        f434493e = s1Var;
        s1 s1Var2 = new s1("LIVE_STOPPED", 1, 2L);
        f434494f = s1Var2;
        s1 s1Var3 = new s1("LIVE_FORBIDDEN", 2, 3L);
        f434495g = s1Var3;
        s1 s1Var4 = new s1("LIVE_IN_BLACK_LIST", 3, 5L);
        f434496h = s1Var4;
        s1 s1Var5 = new s1("LIVE_NO_ACCESS_PERMISSION", 4, 6L);
        f434497i = s1Var5;
        s1[] s1VarArr = {s1Var, s1Var2, s1Var3, s1Var4, s1Var5, new s1("LIVE_OVERLOAD", 5, 7L)};
        f434498m = s1VarArr;
        wh5.b.a(s1VarArr);
    }

    public s1(String str, int i16, long j16) {
        this.f434499d = j16;
    }

    public static s1 valueOf(String str) {
        return (s1) Enum.valueOf(s1.class, str);
    }

    public static s1[] values() {
        return (s1[]) f434498m.clone();
    }
}
