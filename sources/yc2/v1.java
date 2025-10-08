package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class v1 {

    /* renamed from: e, reason: collision with root package name */
    public static final v1 f434635e;

    /* renamed from: f, reason: collision with root package name */
    public static final v1 f434636f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ v1[] f434637g;

    /* renamed from: d, reason: collision with root package name */
    public final int f434638d;

    static {
        v1 v1Var = new v1("AppendToHistory", 0, 1);
        v1 v1Var2 = new v1("ExposureEmpty", 1, 2);
        f434635e = v1Var2;
        v1 v1Var3 = new v1("InHistory", 2, 3);
        f434636f = v1Var3;
        v1[] v1VarArr = {v1Var, v1Var2, v1Var3};
        f434637g = v1VarArr;
        wh5.b.a(v1VarArr);
    }

    public v1(String str, int i16, int i17) {
        this.f434638d = i17;
    }

    public static v1 valueOf(String str) {
        return (v1) Enum.valueOf(v1.class, str);
    }

    public static v1[] values() {
        return (v1[]) f434637g.clone();
    }
}
