package zd2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e4 {

    /* renamed from: d, reason: collision with root package name */
    public static final e4 f443746d;

    /* renamed from: e, reason: collision with root package name */
    public static final e4 f443747e;

    /* renamed from: f, reason: collision with root package name */
    public static final e4 f443748f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ e4[] f443749g;

    static {
        e4 e4Var = new e4("CACHE", 0);
        f443746d = e4Var;
        e4 e4Var2 = new e4("SEI", 1);
        f443747e = e4Var2;
        e4 e4Var3 = new e4("LIST", 2);
        f443748f = e4Var3;
        e4[] e4VarArr = {e4Var, e4Var2, e4Var3};
        f443749g = e4VarArr;
        wh5.b.a(e4VarArr);
    }

    public e4(String str, int i16) {
    }

    public static e4 valueOf(String str) {
        return (e4) Enum.valueOf(e4.class, str);
    }

    public static e4[] values() {
        return (e4[]) f443749g.clone();
    }
}
