package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class k3 {

    /* renamed from: e, reason: collision with root package name */
    public static final k3 f434063e;

    /* renamed from: f, reason: collision with root package name */
    public static final k3 f434064f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ k3[] f434065g;

    /* renamed from: d, reason: collision with root package name */
    public final int f434066d;

    static {
        k3 k3Var = new k3("LIVE_SCREEN_PORTRAIT", 0, 1);
        f434063e = k3Var;
        k3 k3Var2 = new k3("LIVE_SCREEN_HORIZONTAL", 1, 2);
        f434064f = k3Var2;
        k3[] k3VarArr = {k3Var, k3Var2};
        f434065g = k3VarArr;
        wh5.b.a(k3VarArr);
    }

    public k3(String str, int i16, int i17) {
        this.f434066d = i17;
    }

    public static k3 valueOf(String str) {
        return (k3) Enum.valueOf(k3.class, str);
    }

    public static k3[] values() {
        return (k3[]) f434065g.clone();
    }
}
