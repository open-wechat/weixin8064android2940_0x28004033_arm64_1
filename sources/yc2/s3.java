package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class s3 {

    /* renamed from: e, reason: collision with root package name */
    public static final s3 f434501e;

    /* renamed from: f, reason: collision with root package name */
    public static final s3 f434502f;

    /* renamed from: g, reason: collision with root package name */
    public static final s3 f434503g;

    /* renamed from: h, reason: collision with root package name */
    public static final s3 f434504h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ s3[] f434505i;

    /* renamed from: d, reason: collision with root package name */
    public final int f434506d;

    static {
        s3 s3Var = new s3("AuthExposure", 0, 1);
        f434501e = s3Var;
        s3 s3Var2 = new s3("AuthEnter", 1, 2);
        f434502f = s3Var2;
        s3 s3Var3 = new s3("AuthSucc", 2, 3);
        f434503g = s3Var3;
        s3 s3Var4 = new s3("AuthFail", 3, 4);
        f434504h = s3Var4;
        s3[] s3VarArr = {s3Var, s3Var2, s3Var3, s3Var4};
        f434505i = s3VarArr;
        wh5.b.a(s3VarArr);
    }

    public s3(String str, int i16, int i17) {
        this.f434506d = i17;
    }

    public static s3 valueOf(String str) {
        return (s3) Enum.valueOf(s3.class, str);
    }

    public static s3[] values() {
        return (s3[]) f434505i.clone();
    }
}
