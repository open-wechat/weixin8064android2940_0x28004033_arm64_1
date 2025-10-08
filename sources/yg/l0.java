package yg;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$UidJiffiesSnapshot;

/* loaded from: classes11.dex */
public class l0 implements dh.t0 {

    /* renamed from: a */
    public final /* synthetic */ dh.n1 f436431a;

    /* renamed from: b */
    public final /* synthetic */ o0 f436432b;

    public l0(o0 o0Var, dh.n1 n1Var) {
        this.f436432b = o0Var;
        this.f436431a = n1Var;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        o0 o0Var = this.f436432b;
        boolean z16 = o0Var.f436469a;
        c1 c1Var = o0Var.f436472d;
        if (z16) {
            c1Var.u(bh.g.class, new i0(this));
        }
        c1Var.u(JiffiesMonitorFeature$UidJiffiesSnapshot.class, new k0(this));
    }
}
