package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j3 {

    /* renamed from: d, reason: collision with root package name */
    public static final j3 f434051d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ j3[] f434052e;

    static {
        j3 j3Var = new j3("FROM_ONCREATE", 0, 0);
        j3 j3Var2 = new j3("FROM_ONRESUME", 1, 1);
        j3 j3Var3 = new j3("FROM_ONPLUGIN", 2, 2);
        f434051d = j3Var3;
        j3[] j3VarArr = {j3Var, j3Var2, j3Var3};
        f434052e = j3VarArr;
        wh5.b.a(j3VarArr);
    }

    public j3(String str, int i16, int i17) {
    }

    public static j3 valueOf(String str) {
        return (j3) Enum.valueOf(j3.class, str);
    }

    public static j3[] values() {
        return (j3[]) f434052e.clone();
    }
}
