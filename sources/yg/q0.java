package yg;

/* loaded from: classes11.dex */
public class q0 implements dh.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f436486a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f436487b;

    public q0(c1 c1Var, d2 d2Var) {
        this.f436487b = c1Var;
        this.f436486a = d2Var;
    }

    @Override // dh.u0
    public Object apply(Object obj) {
        c3 c3Var = (c3) obj;
        Integer num = (Integer) this.f436486a.k(this.f436487b.f436319k.d()).f436498d.f436542a;
        vi.j.c("Matrix.battery.CompositeMonitors", "onSampling " + c3Var.f436336g + " " + c3Var.f436330a + ", val = " + num, new Object[0]);
        return num.intValue() == -1 ? c3.f436329o : num;
    }
}
