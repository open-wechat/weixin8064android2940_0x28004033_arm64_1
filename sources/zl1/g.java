package zl1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class g {

    /* renamed from: e, reason: collision with root package name */
    public static final g f446024e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f446025f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ g[] f446026g;

    /* renamed from: d, reason: collision with root package name */
    public final int f446027d;

    static {
        g gVar = new g("ReqScene_HalfPage", 0, 1);
        f446024e = gVar;
        g gVar2 = new g("ReqScene_MyPlateInfo", 1, 2);
        f446025f = gVar2;
        g[] gVarArr = {gVar, gVar2};
        f446026g = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16, int i17) {
        this.f446027d = i17;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f446026g.clone();
    }
}
