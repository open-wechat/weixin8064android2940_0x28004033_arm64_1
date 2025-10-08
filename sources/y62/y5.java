package y62;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class y5 {

    /* renamed from: d, reason: collision with root package name */
    public static final y5 f432230d;

    /* renamed from: e, reason: collision with root package name */
    public static final y5 f432231e;

    /* renamed from: f, reason: collision with root package name */
    public static final y5 f432232f;

    /* renamed from: g, reason: collision with root package name */
    public static final y5 f432233g;

    /* renamed from: h, reason: collision with root package name */
    public static final y5 f432234h;

    /* renamed from: i, reason: collision with root package name */
    public static final y5 f432235i;

    /* renamed from: m, reason: collision with root package name */
    public static final y5 f432236m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ y5[] f432237n;

    static {
        y5 y5Var = new y5("COUNT_DOWN", 0);
        f432230d = y5Var;
        y5 y5Var2 = new y5("SEND_AGAIN", 1);
        f432231e = y5Var2;
        y5 y5Var3 = new y5("COUNT_DOWN_FINISH", 2);
        f432232f = y5Var3;
        y5 y5Var4 = new y5("FUNDING_SUCCESS", 3);
        f432233g = y5Var4;
        y5 y5Var5 = new y5("FUNDING_SUCCESS_ANIM_PLAYING", 4);
        f432234h = y5Var5;
        y5 y5Var6 = new y5("FUNDING_SUCCESS_ANIM_FINISH", 5);
        f432235i = y5Var6;
        y5 y5Var7 = new y5("CLOSED", 6);
        f432236m = y5Var7;
        y5[] y5VarArr = {y5Var, y5Var2, y5Var3, y5Var4, y5Var5, y5Var6, y5Var7};
        f432237n = y5VarArr;
        wh5.b.a(y5VarArr);
    }

    public y5(String str, int i16) {
    }

    public static y5 valueOf(String str) {
        return (y5) Enum.valueOf(y5.class, str);
    }

    public static y5[] values() {
        return (y5[]) f432237n.clone();
    }
}
