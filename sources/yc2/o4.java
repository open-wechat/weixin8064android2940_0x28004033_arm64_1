package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class o4 {

    /* renamed from: e, reason: collision with root package name */
    public static final o4 f434196e;

    /* renamed from: f, reason: collision with root package name */
    public static final o4 f434197f;

    /* renamed from: g, reason: collision with root package name */
    public static final o4 f434198g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ o4[] f434199h;

    /* renamed from: d, reason: collision with root package name */
    public final int f434200d;

    static {
        o4 o4Var = new o4("Chat", 0, 1);
        f434196e = o4Var;
        o4 o4Var2 = new o4("Timeline", 1, 2);
        f434197f = o4Var2;
        o4 o4Var3 = new o4("PERSIONAL_STATE_SHARE_SUCC", 2, 5);
        f434198g = o4Var3;
        o4[] o4VarArr = {o4Var, o4Var2, o4Var3};
        f434199h = o4VarArr;
        wh5.b.a(o4VarArr);
    }

    public o4(String str, int i16, int i17) {
        this.f434200d = i17;
    }

    public static o4 valueOf(String str) {
        return (o4) Enum.valueOf(o4.class, str);
    }

    public static o4[] values() {
        return (o4[]) f434199h.clone();
    }
}
