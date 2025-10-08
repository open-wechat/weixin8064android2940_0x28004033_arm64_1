package zp0;

/* loaded from: classes6.dex */
public final class y implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f446647d;

    public y(v0 v0Var) {
        this.f446647d = v0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        nq0.f fVar = (nq0.f) obj;
        v0 v0Var = this.f446647d;
        if (v0Var.L3().f348262w == null || fVar == null) {
            return;
        }
        kotlinx.coroutines.l.d(v0Var.getMainScope(), null, null, new g0(fVar, v0Var, null), 3, null);
    }
}
