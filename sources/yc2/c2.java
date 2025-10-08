package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class c2 {

    /* renamed from: e, reason: collision with root package name */
    public static final c2 f433769e;

    /* renamed from: f, reason: collision with root package name */
    public static final c2 f433770f;

    /* renamed from: g, reason: collision with root package name */
    public static final c2 f433771g;

    /* renamed from: h, reason: collision with root package name */
    public static final c2 f433772h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ c2[] f433773i;

    /* renamed from: d, reason: collision with root package name */
    public final int f433774d;

    static {
        c2 c2Var = new c2("ICON_EXPOSE", 0, 1);
        f433769e = c2Var;
        c2 c2Var2 = new c2("ICON_CLICK", 1, 2);
        f433770f = c2Var2;
        c2 c2Var3 = new c2("GET_SUCCESS", 2, 3);
        f433771g = c2Var3;
        c2 c2Var4 = new c2("GET_FAIL", 3, 4);
        f433772h = c2Var4;
        c2[] c2VarArr = {c2Var, c2Var2, c2Var3, c2Var4};
        f433773i = c2VarArr;
        wh5.b.a(c2VarArr);
    }

    public c2(String str, int i16, int i17) {
        this.f433774d = i17;
    }

    public static c2 valueOf(String str) {
        return (c2) Enum.valueOf(c2.class, str);
    }

    public static c2[] values() {
        return (c2[]) f433773i.clone();
    }
}
