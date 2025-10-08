package yg;

/* loaded from: classes11.dex */
public class o0 implements dh.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f436469a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b1 f436470b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ bh.g f436471c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f436472d;

    public o0(c1 c1Var, boolean z16, b1 b1Var, bh.g gVar) {
        this.f436472d = c1Var;
        this.f436469a = z16;
        this.f436470b = b1Var;
        this.f436471c = gVar;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        double d16;
        double d17;
        double d18;
        double d19;
        dh.v1 v1VarA;
        double dA;
        double dA2;
        double dA3;
        double dA4;
        k1 k1Var = (k1) obj;
        if (k1Var.y()) {
            dh.n1 n1Var = k1Var.f436425k;
            l0 l0Var = new l0(this, n1Var);
            c1 c1Var = this.f436472d;
            c1Var.u(f1.class, l0Var);
            w0 w0Var = c1Var.f436324p;
            if (w0Var != null) {
                dA = w0Var.a(w0Var.f436526d);
                dA2 = w0Var.a(w0Var.f436527e);
                dA3 = w0Var.a(w0Var.f436524b);
                dA4 = w0Var.a(w0Var.f436525c);
            } else {
                xg.f0 f0Var = c1Var.f436319k;
                if (f0Var == null || (v1VarA = dh.x1.a(f0Var.d())) == null) {
                    d16 = 0.0d;
                    d17 = 0.0d;
                    d18 = 0.0d;
                    d19 = 0.0d;
                    double d26 = d16;
                    double d27 = d17;
                    double d28 = d18;
                    double d29 = d19;
                    c1Var.u(bh.g.class, new m0(this, n1Var, d26, d27, d28, d29));
                    c1Var.u(n3.class, new n0(this, n1Var, d26, d27, d28, d29));
                }
                dA = v1VarA.f211459c;
                dA2 = v1VarA.f211460d;
                dA3 = v1VarA.f211457a;
                dA4 = v1VarA.f211458b;
            }
            d16 = dA;
            d17 = dA2;
            d18 = dA3;
            d19 = dA4;
            double d262 = d16;
            double d272 = d17;
            double d282 = d18;
            double d292 = d19;
            c1Var.u(bh.g.class, new m0(this, n1Var, d262, d272, d282, d292));
            c1Var.u(n3.class, new n0(this, n1Var, d262, d272, d282, d292));
        }
    }
}
