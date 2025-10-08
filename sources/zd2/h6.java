package zd2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class h6 {

    /* renamed from: f, reason: collision with root package name */
    public static final h6 f443822f;

    /* renamed from: g, reason: collision with root package name */
    public static final h6 f443823g;

    /* renamed from: h, reason: collision with root package name */
    public static final h6 f443824h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ h6[] f443825i;

    /* renamed from: d, reason: collision with root package name */
    public final String f443826d;

    /* renamed from: e, reason: collision with root package name */
    public final int f443827e;

    static {
        h6 h6Var = new h6("SPRING_SNG_TOAST", 0, "SPRING_SNG_TOAST", 1);
        f443822f = h6Var;
        h6 h6Var2 = new h6("LOTTERY_RESULT_TOAST", 1, "LOTTERY_RESULT_TOAST", 1);
        f443823g = h6Var2;
        h6 h6Var3 = new h6("LIVE_BOX_TOAST", 2, "LIVE_BOX_TOAST", 2);
        f443824h = h6Var3;
        h6[] h6VarArr = {h6Var, h6Var2, h6Var3};
        f443825i = h6VarArr;
        wh5.b.a(h6VarArr);
    }

    public h6(String str, int i16, String str2, int i17) {
        this.f443826d = str2;
        this.f443827e = i17;
    }

    public static h6 valueOf(String str) {
        return (h6) Enum.valueOf(h6.class, str);
    }

    public static h6[] values() {
        return (h6[]) f443825i.clone();
    }
}
