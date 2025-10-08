package zp0;

/* loaded from: classes6.dex */
public final class x implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f446643d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f446644e;

    public x(g gVar, v0 v0Var) {
        this.f446643d = gVar;
        this.f446644e = v0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        pq0.r rVarN;
        if (this.f446643d.getCurrentPage() == dq0.f.f215438g) {
            v0 v0Var = this.f446644e;
            if (!v0Var.G3().e4()) {
                v0Var.l4();
                return;
            }
            pq0.a0 a0Var = v0Var.L3().f348262w;
            if (a0Var == null || (rVarN = a0Var.n()) == null || w.f446641a[rVarN.f329849c.ordinal()] != 1) {
                return;
            }
            v0Var.s4(rVarN.f329848b);
        }
    }
}
