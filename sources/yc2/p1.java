package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class p1 {

    /* renamed from: e, reason: collision with root package name */
    public static final p1 f434239e;

    /* renamed from: f, reason: collision with root package name */
    public static final p1 f434240f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ p1[] f434241g;

    /* renamed from: d, reason: collision with root package name */
    public final int f434242d;

    static {
        p1 p1Var = new p1("BEFORE", 0, 1);
        f434239e = p1Var;
        p1 p1Var2 = new p1("LIVING", 1, 2);
        f434240f = p1Var2;
        p1[] p1VarArr = {p1Var, p1Var2};
        f434241g = p1VarArr;
        wh5.b.a(p1VarArr);
    }

    public p1(String str, int i16, int i17) {
        this.f434242d = i17;
    }

    public static p1 valueOf(String str) {
        return (p1) Enum.valueOf(p1.class, str);
    }

    public static p1[] values() {
        return (p1[]) f434241g.clone();
    }
}
