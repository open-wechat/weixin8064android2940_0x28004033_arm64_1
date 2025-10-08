package zk5;

import kotlinx.coroutines.b1;

/* loaded from: classes12.dex */
public final class m extends w0 {

    /* renamed from: g, reason: collision with root package name */
    public final Object f445972g;

    public m(Object obj) {
        this.f445972g = obj;
    }

    @Override // kotlinx.coroutines.internal.t
    public String toString() {
        return "SendBuffered@" + b1.a(this) + '(' + this.f445972g + ')';
    }

    @Override // zk5.w0
    public void u() {
    }

    @Override // zk5.w0
    public Object w() {
        return this.f445972g;
    }

    @Override // zk5.w0
    public void x(e0 e0Var) {
    }

    @Override // zk5.w0
    public kotlinx.coroutines.internal.l0 y(kotlinx.coroutines.internal.q qVar) {
        kotlinx.coroutines.internal.l0 l0Var = kotlinx.coroutines.s.f293225a;
        if (qVar != null) {
            qVar.d();
        }
        return l0Var;
    }
}
