package zk5;

import kotlinx.coroutines.b1;

/* loaded from: classes12.dex */
public final class e0 extends w0 implements u0 {

    /* renamed from: g */
    public final Throwable f445946g;

    public e0(Throwable th6) {
        this.f445946g = th6;
    }

    public final Throwable A() {
        Throwable th6 = this.f445946g;
        return th6 == null ? new f0("Channel was closed") : th6;
    }

    @Override // zk5.u0
    public Object e() {
        return this;
    }

    @Override // zk5.u0
    public void f(Object obj) {
    }

    @Override // zk5.u0
    public kotlinx.coroutines.internal.l0 h(Object obj, kotlinx.coroutines.internal.q qVar) {
        kotlinx.coroutines.internal.l0 l0Var = kotlinx.coroutines.s.f293225a;
        if (qVar != null) {
            qVar.d();
        }
        return l0Var;
    }

    @Override // kotlinx.coroutines.internal.t
    public String toString() {
        return "Closed@" + b1.a(this) + '[' + this.f445946g + ']';
    }

    @Override // zk5.w0
    public void u() {
    }

    @Override // zk5.w0
    public Object w() {
        return this;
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
