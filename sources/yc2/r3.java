package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class r3 {

    /* renamed from: d, reason: collision with root package name */
    public static final r3 f434483d;

    /* renamed from: e, reason: collision with root package name */
    public static final r3 f434484e;

    /* renamed from: f, reason: collision with root package name */
    public static final r3 f434485f;

    /* renamed from: g, reason: collision with root package name */
    public static final r3 f434486g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ r3[] f434487h;

    static {
        r3 r3Var = new r3("SHOW_AD_HALF", 0, 1);
        f434483d = r3Var;
        r3 r3Var2 = new r3("AD_HALF_AVATOR_EXPOSE", 1, 2);
        f434484e = r3Var2;
        r3 r3Var3 = new r3("AD_HALF_PROFILE_CLICK", 2, 3);
        f434485f = r3Var3;
        r3 r3Var4 = new r3("AD_HALF_FOLLOW_EXPOSE", 3, 4);
        f434486g = r3Var4;
        r3[] r3VarArr = {r3Var, r3Var2, r3Var3, r3Var4};
        f434487h = r3VarArr;
        wh5.b.a(r3VarArr);
    }

    public r3(String str, int i16, int i17) {
    }

    public static r3 valueOf(String str) {
        return (r3) Enum.valueOf(r3.class, str);
    }

    public static r3[] values() {
        return (r3[]) f434487h.clone();
    }
}
