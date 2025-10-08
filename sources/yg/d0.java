package yg;

/* loaded from: classes11.dex */
public class d0 implements dh.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f436348a;

    public d0(c1 c1Var) {
        this.f436348a = c1Var;
    }

    @Override // dh.u0
    public Object apply(Object obj) {
        c3 c3Var = (c3) obj;
        c1 c1Var = this.f436348a;
        if (dh.m.w(c1Var.f436319k.d())) {
            return c3.f436329o;
        }
        long jH = dh.m.h(c1Var.f436319k.d());
        vi.j.c("Matrix.battery.CompositeMonitors", "onSampling " + c3Var.f436336g + " " + c3Var.f436330a + ", val = " + jH, new Object[0]);
        return jH == -1 ? c3.f436329o : Long.valueOf(jH);
    }
}
