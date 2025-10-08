package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a2 {

    /* renamed from: e, reason: collision with root package name */
    public static final a2 f433730e;

    /* renamed from: f, reason: collision with root package name */
    public static final a2 f433731f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a2[] f433732g;

    /* renamed from: d, reason: collision with root package name */
    public final int f433733d;

    static {
        a2 a2Var = new a2("TASK_EXPOSURE", 0, 1);
        f433730e = a2Var;
        a2 a2Var2 = new a2("GET_EXPOSURE", 1, 2);
        a2 a2Var3 = new a2("TASK_CLICK", 2, 3);
        f433731f = a2Var3;
        a2[] a2VarArr = {a2Var, a2Var2, a2Var3, new a2("GET_CLICK", 3, 4)};
        f433732g = a2VarArr;
        wh5.b.a(a2VarArr);
    }

    public a2(String str, int i16, int i17) {
        this.f433733d = i17;
    }

    public static a2 valueOf(String str) {
        return (a2) Enum.valueOf(a2.class, str);
    }

    public static a2[] values() {
        return (a2[]) f433732g.clone();
    }
}
