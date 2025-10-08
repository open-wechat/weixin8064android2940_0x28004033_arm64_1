package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class w2 {

    /* renamed from: e, reason: collision with root package name */
    public static final w2 f434661e;

    /* renamed from: f, reason: collision with root package name */
    public static final w2 f434662f;

    /* renamed from: g, reason: collision with root package name */
    public static final w2 f434663g;

    /* renamed from: h, reason: collision with root package name */
    public static final w2 f434664h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ w2[] f434665i;

    /* renamed from: d, reason: collision with root package name */
    public final long f434666d;

    static {
        w2 w2Var = new w2("LIVE_VERIFIED_PAGE_EXPOSURE", 0, 1L);
        f434661e = w2Var;
        w2 w2Var2 = new w2("LIVE_ENTER_VERIFIED_PAGE", 1, 2L);
        f434662f = w2Var2;
        w2 w2Var3 = new w2("LIVE_PASS_VERIFIED_SUCC", 2, 3L);
        f434663g = w2Var3;
        w2 w2Var4 = new w2("LIVE_PASS_VERIFIED_FAIL", 3, 4L);
        f434664h = w2Var4;
        w2[] w2VarArr = {w2Var, w2Var2, w2Var3, w2Var4};
        f434665i = w2VarArr;
        wh5.b.a(w2VarArr);
    }

    public w2(String str, int i16, long j16) {
        this.f434666d = j16;
    }

    public static w2 valueOf(String str) {
        return (w2) Enum.valueOf(w2.class, str);
    }

    public static w2[] values() {
        return (w2[]) f434665i.clone();
    }
}
