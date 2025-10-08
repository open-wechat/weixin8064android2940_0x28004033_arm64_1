package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class n1 {

    /* renamed from: e, reason: collision with root package name */
    public static final n1 f434153e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ n1[] f434154f;

    /* renamed from: d, reason: collision with root package name */
    public final int f434155d;

    static {
        n1 n1Var = new n1("COMMENT_ZONE", 0, 1);
        f434153e = n1Var;
        n1[] n1VarArr = {n1Var, new n1("HOT_LIST", 1, 2)};
        f434154f = n1VarArr;
        wh5.b.a(n1VarArr);
    }

    public n1(String str, int i16, int i17) {
        this.f434155d = i17;
    }

    public static n1 valueOf(String str) {
        return (n1) Enum.valueOf(n1.class, str);
    }

    public static n1[] values() {
        return (n1[]) f434154f.clone();
    }
}
