package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class z3 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ z3[] f434738d;

    static {
        z3[] z3VarArr = {new z3("FAIL_BY_REWARD_SETTING", 0, 0), new z3("FAIL_BY_FOLLOW_SETTING", 1, 1), new z3("FAIL_BY_BUY_PRODUCT_SETTING", 2, 2)};
        f434738d = z3VarArr;
        wh5.b.a(z3VarArr);
    }

    public z3(String str, int i16, int i17) {
    }

    public static z3 valueOf(String str) {
        return (z3) Enum.valueOf(z3.class, str);
    }

    public static z3[] values() {
        return (z3[]) f434738d.clone();
    }
}
