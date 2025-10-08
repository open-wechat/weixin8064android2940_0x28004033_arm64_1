package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class p3 {

    /* renamed from: e, reason: collision with root package name */
    public static final p3 f434244e;

    /* renamed from: f, reason: collision with root package name */
    public static final p3 f434245f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ p3[] f434246g;

    /* renamed from: d, reason: collision with root package name */
    public final int f434247d;

    static {
        p3 p3Var = new p3("PUBLIC", 0, 0);
        f434244e = p3Var;
        p3 p3Var2 = new p3("NUMBER_TO_SEE", 1, 1);
        f434245f = p3Var2;
        p3[] p3VarArr = {p3Var, p3Var2, new p3("ONLY_ANCHOR_SHARE", 2, 2)};
        f434246g = p3VarArr;
        wh5.b.a(p3VarArr);
    }

    public p3(String str, int i16, int i17) {
        this.f434247d = i17;
    }

    public static p3 valueOf(String str) {
        return (p3) Enum.valueOf(p3.class, str);
    }

    public static p3[] values() {
        return (p3[]) f434246g.clone();
    }
}
