package zd2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class w1 {

    /* renamed from: d, reason: collision with root package name */
    public static final w1 f444292d;

    /* renamed from: e, reason: collision with root package name */
    public static final w1 f444293e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ w1[] f444294f;

    static {
        w1 w1Var = new w1("NormalComment", 0);
        f444292d = w1Var;
        w1 w1Var2 = new w1("Danmaku", 1);
        f444293e = w1Var2;
        w1[] w1VarArr = {w1Var, w1Var2};
        f444294f = w1VarArr;
        wh5.b.a(w1VarArr);
    }

    public w1(String str, int i16) {
    }

    public static w1 valueOf(String str) {
        return (w1) Enum.valueOf(w1.class, str);
    }

    public static w1[] values() {
        return (w1[]) f444294f.clone();
    }
}
