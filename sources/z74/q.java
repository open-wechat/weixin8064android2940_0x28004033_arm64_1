package z74;

import b94.r2;
import gf5.hc0;
import gf5.ic0;
import gf5.jc0;
import gf5.kc0;
import vj.ja;
import vj.ka;

/* loaded from: classes9.dex */
public final class q extends r2 {

    /* renamed from: d */
    public int f442514d;

    /* renamed from: e */
    public final /* synthetic */ s f442515e;

    public q(s sVar) {
        this.f442515e = sVar;
        ja jaVar = ka.f383150e;
        this.f442514d = 0;
    }

    @Override // do5.o
    public void F0(hc0 hc0Var, kc0 state, ic0 event, jc0 jc0Var) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(event, "event");
        if (state.f241619d != this.f442514d) {
            s sVar = this.f442515e;
            for (t tVar : sVar.f442541e) {
                b0 b0Var = sVar.f442539c;
                a84.c cVarO0 = b0Var != null ? b0Var.o0() : null;
                ja jaVar = ka.f383150e;
                tVar.A(cVarO0, jaVar.a(state.f241619d), jaVar.a(this.f442514d));
            }
            this.f442514d = state.f241619d;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new o(this.f442515e, hc0Var, jc0Var, state, event));
    }

    @Override // b94.r2, do5.o
    public void L0(do5.a aVar, do5.a aVar2) {
        this.f442515e.a();
    }

    @Override // b94.r2, do5.o
    public void R0(hc0 hc0Var) {
        ((rd5.t0) rd5.t0.f344539d).B(new n(this.f442515e, hc0Var));
    }

    @Override // b94.r2, b94.q2
    public void y0(hc0 hc0Var, int i16, int i17, jc0 jc0Var) {
        ((rd5.t0) rd5.t0.f344539d).B(new p(this, hc0Var, i16, i17, jc0Var));
    }
}
