package zd2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class t1 {

    /* renamed from: d, reason: collision with root package name */
    public static final t1 f444080d;

    /* renamed from: e, reason: collision with root package name */
    public static final t1 f444081e;

    /* renamed from: f, reason: collision with root package name */
    public static final t1 f444082f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ t1[] f444083g;

    static {
        t1 t1Var = new t1("Top", 0);
        f444080d = t1Var;
        t1 t1Var2 = new t1("HalfScreen", 1);
        f444081e = t1Var2;
        t1 t1Var3 = new t1("FullScreen", 2);
        f444082f = t1Var3;
        t1[] t1VarArr = {t1Var, t1Var2, t1Var3};
        f444083g = t1VarArr;
        wh5.b.a(t1VarArr);
    }

    public t1(String str, int i16) {
    }

    public static t1 valueOf(String str) {
        return (t1) Enum.valueOf(t1.class, str);
    }

    public static t1[] values() {
        return (t1[]) f444083g.clone();
    }
}
