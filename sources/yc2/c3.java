package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class c3 {

    /* renamed from: e, reason: collision with root package name */
    public static final c3 f433775e;

    /* renamed from: f, reason: collision with root package name */
    public static final c3 f433776f;

    /* renamed from: g, reason: collision with root package name */
    public static final c3 f433777g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ c3[] f433778h;

    /* renamed from: d, reason: collision with root package name */
    public final int f433779d;

    static {
        c3 c3Var = new c3("ENTER_PAGE_EXPLORE", 0, 1);
        f433775e = c3Var;
        c3 c3Var2 = new c3("CLICK_CANCEL_RETURN", 1, 2);
        f433776f = c3Var2;
        c3 c3Var3 = new c3("CLICK_START_LIVE", 2, 3);
        f433777g = c3Var3;
        c3[] c3VarArr = {c3Var, c3Var2, c3Var3};
        f433778h = c3VarArr;
        wh5.b.a(c3VarArr);
    }

    public c3(String str, int i16, int i17) {
        this.f433779d = i17;
    }

    public static c3 valueOf(String str) {
        return (c3) Enum.valueOf(c3.class, str);
    }

    public static c3[] values() {
        return (c3[]) f433778h.clone();
    }
}
