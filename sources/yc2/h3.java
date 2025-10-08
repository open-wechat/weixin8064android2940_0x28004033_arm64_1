package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class h3 {

    /* renamed from: e, reason: collision with root package name */
    public static final h3 f433932e;

    /* renamed from: f, reason: collision with root package name */
    public static final h3 f433933f;

    /* renamed from: g, reason: collision with root package name */
    public static final h3 f433934g;

    /* renamed from: h, reason: collision with root package name */
    public static final h3 f433935h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ h3[] f433936i;

    /* renamed from: d, reason: collision with root package name */
    public final int f433937d;

    static {
        h3 h3Var = new h3("HORIZONTAL_BY_CLICK_BTN", 0, 1);
        f433932e = h3Var;
        h3 h3Var2 = new h3("HORIZONTAL_BY_ROTATE_PHONE", 1, 2);
        f433933f = h3Var2;
        h3 h3Var3 = new h3("PORTRAIT_BY_CLICK_BTN", 2, 3);
        f433934g = h3Var3;
        h3 h3Var4 = new h3("PORTRAIT_BY_ROTATE_PHONE", 3, 4);
        f433935h = h3Var4;
        h3[] h3VarArr = {h3Var, h3Var2, h3Var3, h3Var4};
        f433936i = h3VarArr;
        wh5.b.a(h3VarArr);
    }

    public h3(String str, int i16, int i17) {
        this.f433937d = i17;
    }

    public static h3 valueOf(String str) {
        return (h3) Enum.valueOf(h3.class, str);
    }

    public static h3[] values() {
        return (h3[]) f433936i.clone();
    }
}
