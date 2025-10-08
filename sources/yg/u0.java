package yg;

/* loaded from: classes11.dex */
public class u0 implements dh.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k1 f436504a;

    public u0(c1 c1Var, k1 k1Var) {
        this.f436504a = k1Var;
    }

    @Override // dh.u0
    public Object apply(Object obj) {
        c3 c3Var = (c3) obj;
        f1 f1VarW = this.f436504a.w();
        for (int i16 = 0; i16 < f1VarW.f436375d.size(); i16++) {
            vi.j.c("Matrix.battery.CompositeMonitors", "onSampling " + c3Var.f436336g + " " + c3Var.f436330a + " cpuCore" + i16 + ", val = " + ((y2) f1VarW.f436375d.get(i16)).f436550a, new Object[0]);
        }
        for (int i17 = 0; i17 < f1VarW.f436376e.size(); i17++) {
            vi.j.c("Matrix.battery.CompositeMonitors", "onSampling " + c3Var.f436336g + " " + c3Var.f436330a + " procCpuCluster" + i17 + ", val = " + ((y2) f1VarW.f436376e.get(i17)).f436550a, new Object[0]);
        }
        return 0;
    }
}
