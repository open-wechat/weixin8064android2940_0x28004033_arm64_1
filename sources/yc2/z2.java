package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class z2 {

    /* renamed from: e, reason: collision with root package name */
    public static final z2 f434732e;

    /* renamed from: f, reason: collision with root package name */
    public static final z2 f434733f;

    /* renamed from: g, reason: collision with root package name */
    public static final z2 f434734g;

    /* renamed from: h, reason: collision with root package name */
    public static final z2 f434735h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ z2[] f434736i;

    /* renamed from: d, reason: collision with root package name */
    public final int f434737d;

    static {
        z2 z2Var = new z2("CLOSE", 0, 1);
        f434732e = z2Var;
        z2 z2Var2 = new z2("OPEN", 1, 2);
        f434733f = z2Var2;
        z2 z2Var3 = new z2("MODIFY", 2, 3);
        f434734g = z2Var3;
        z2 z2Var4 = new z2("FAIL", 3, 4);
        f434735h = z2Var4;
        z2[] z2VarArr = {z2Var, z2Var2, z2Var3, z2Var4};
        f434736i = z2VarArr;
        wh5.b.a(z2VarArr);
    }

    public z2(String str, int i16, int i17) {
        this.f434737d = i17;
    }

    public static z2 valueOf(String str) {
        return (z2) Enum.valueOf(z2.class, str);
    }

    public static z2[] values() {
        return (z2[]) f434736i.clone();
    }
}
