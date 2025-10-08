package zj0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: d, reason: collision with root package name */
    public static final u0 f445196d;

    /* renamed from: e, reason: collision with root package name */
    public static final u0 f445197e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ u0[] f445198f;

    static {
        u0 u0Var = new u0("Video", 0);
        f445196d = u0Var;
        u0 u0Var2 = new u0("Image", 1);
        f445197e = u0Var2;
        u0[] u0VarArr = {u0Var, u0Var2};
        f445198f = u0VarArr;
        wh5.b.a(u0VarArr);
    }

    public u0(String str, int i16) {
    }

    public static u0 valueOf(String str) {
        return (u0) Enum.valueOf(u0.class, str);
    }

    public static u0[] values() {
        return (u0[]) f445198f.clone();
    }
}
