package yd1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f434872d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f434873e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f434874f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ g[] f434875g;

    static {
        g gVar = new g("TYPE_NONE", 0);
        f434872d = gVar;
        g gVar2 = new g("TYPE_NORMAL", 1);
        f434873e = gVar2;
        g gVar3 = new g("TYPE_EMBED", 2);
        f434874f = gVar3;
        g[] gVarArr = {gVar, gVar2, gVar3};
        f434875g = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f434875g.clone();
    }
}
