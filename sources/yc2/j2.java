package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class j2 {

    /* renamed from: e, reason: collision with root package name */
    public static final j2 f434047e;

    /* renamed from: f, reason: collision with root package name */
    public static final j2 f434048f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ j2[] f434049g;

    /* renamed from: d, reason: collision with root package name */
    public final int f434050d;

    static {
        j2 j2Var = new j2("YES", 0, 1);
        f434047e = j2Var;
        j2 j2Var2 = new j2("NO", 1, 2);
        f434048f = j2Var2;
        j2[] j2VarArr = {j2Var, j2Var2};
        f434049g = j2VarArr;
        wh5.b.a(j2VarArr);
    }

    public j2(String str, int i16, int i17) {
        this.f434050d = i17;
    }

    public static j2 valueOf(String str) {
        return (j2) Enum.valueOf(j2.class, str);
    }

    public static j2[] values() {
        return (j2[]) f434049g.clone();
    }
}
