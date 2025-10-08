package yg;

/* loaded from: classes11.dex */
public class v0 implements dh.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o3 f436513a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f436514b;

    public v0(c1 c1Var, o3 o3Var) {
        this.f436514b = c1Var;
        this.f436513a = o3Var;
    }

    @Override // dh.u0
    public Object apply(Object obj) {
        c3 c3Var = (c3) obj;
        n3 n3VarK = this.f436513a.k(this.f436514b.f436319k.d());
        if (n3VarK != null) {
            StringBuilder sb6 = new StringBuilder("onSampling ");
            sb6.append(c3Var.f436336g);
            sb6.append(" ");
            String str = c3Var.f436330a;
            sb6.append(str);
            sb6.append(" wifiRx, val = ");
            sb6.append(n3VarK.f436460d);
            vi.j.c("Matrix.battery.CompositeMonitors", sb6.toString(), new Object[0]);
            vi.j.c("Matrix.battery.CompositeMonitors", "onSampling " + c3Var.f436336g + " " + str + " wifiTx, val = " + n3VarK.f436461e, new Object[0]);
            vi.j.c("Matrix.battery.CompositeMonitors", "onSampling " + c3Var.f436336g + " " + str + " mobileRx, val = " + n3VarK.f436464h, new Object[0]);
            vi.j.c("Matrix.battery.CompositeMonitors", "onSampling " + c3Var.f436336g + " " + str + " mobileTx, val = " + n3VarK.f436465i, new Object[0]);
        }
        return 0;
    }
}
