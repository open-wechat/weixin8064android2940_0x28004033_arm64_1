package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class d3 {

    /* renamed from: e, reason: collision with root package name */
    public static final d3 f433830e;

    /* renamed from: f, reason: collision with root package name */
    public static final d3 f433831f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d3[] f433832g;

    /* renamed from: d, reason: collision with root package name */
    public final int f433833d;

    static {
        d3 d3Var = new d3("START_LIVE_BY_FINDER_IDENTITY", 0, 1);
        f433830e = d3Var;
        d3 d3Var2 = new d3("CREATE_FINDER", 1, 2);
        f433831f = d3Var2;
        d3[] d3VarArr = {d3Var, d3Var2, new d3("WECHAT_REALNAME_AUTH", 2, 3)};
        f433832g = d3VarArr;
        wh5.b.a(d3VarArr);
    }

    public d3(String str, int i16, int i17) {
        this.f433833d = i17;
    }

    public static d3 valueOf(String str) {
        return (d3) Enum.valueOf(d3.class, str);
    }

    public static d3[] values() {
        return (d3[]) f433832g.clone();
    }
}
