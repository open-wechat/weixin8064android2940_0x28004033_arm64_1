package zd2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class v1 {

    /* renamed from: d, reason: collision with root package name */
    public static final v1 f444264d;

    /* renamed from: e, reason: collision with root package name */
    public static final v1 f444265e;

    /* renamed from: f, reason: collision with root package name */
    public static final v1 f444266f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ v1[] f444267g;

    static {
        v1 v1Var = new v1("Light", 0);
        f444264d = v1Var;
        v1 v1Var2 = new v1("Stand", 1);
        f444265e = v1Var2;
        v1 v1Var3 = new v1("Weak", 2);
        f444266f = v1Var3;
        v1[] v1VarArr = {v1Var, v1Var2, v1Var3};
        f444267g = v1VarArr;
        wh5.b.a(v1VarArr);
    }

    public v1(String str, int i16) {
    }

    public static v1 valueOf(String str) {
        return (v1) Enum.valueOf(v1.class, str);
    }

    public static v1[] values() {
        return (v1[]) f444267g.clone();
    }
}
