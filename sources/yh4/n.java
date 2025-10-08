package yh4;

/* loaded from: classes9.dex */
public final class n extends Enum {

    /* renamed from: e */
    public static final m f436977e;

    /* renamed from: f */
    public static final n f436978f;

    /* renamed from: g */
    public static final n f436979g;

    /* renamed from: h */
    public static final n f436980h;

    /* renamed from: i */
    public static final n f436981i;

    /* renamed from: m */
    public static final /* synthetic */ n[] f436982m;

    /* renamed from: d */
    public final String f436983d;

    static {
        n nVar = new n("Unknown", 0, "");
        f436978f = nVar;
        n nVar2 = new n("Low", 1, "low");
        f436979g = nVar2;
        n nVar3 = new n("Medium", 2, oa.b.MEDIUM);
        f436980h = nVar3;
        n nVar4 = new n("High", 3, "high");
        f436981i = nVar4;
        n[] nVarArr = {nVar, nVar2, nVar3, nVar4};
        f436982m = nVarArr;
        wh5.b.a(nVarArr);
        f436977e = new m(null);
    }

    public n(String str, int i16, String str2) {
        super(str, i16);
        this.f436983d = str2;
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f436982m.clone();
    }
}
