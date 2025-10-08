package zk5;

import kotlinx.coroutines.b1;

/* loaded from: classes12.dex */
public class d extends s0 {

    /* renamed from: g */
    public final a f445940g;

    /* renamed from: h */
    public final kotlinx.coroutines.q f445941h;

    public d(a aVar, kotlinx.coroutines.q qVar) {
        this.f445940g = aVar;
        this.f445941h = qVar;
    }

    @Override // zk5.u0
    public void f(Object obj) {
        this.f445940g.f445932b = obj;
        kotlinx.coroutines.r rVar = (kotlinx.coroutines.r) this.f445941h;
        rVar.g(rVar.resumeMode);
    }

    @Override // zk5.u0
    public kotlinx.coroutines.internal.l0 h(Object obj, kotlinx.coroutines.internal.q qVar) {
        if (((kotlinx.coroutines.r) this.f445941h).v(Boolean.TRUE, qVar != null ? qVar.f293167c : null, u(obj)) == null) {
            return null;
        }
        if (qVar != null) {
            qVar.d();
        }
        return kotlinx.coroutines.s.f293225a;
    }

    @Override // kotlinx.coroutines.internal.t
    public String toString() {
        return "ReceiveHasNext@" + b1.a(this);
    }

    @Override // zk5.s0
    public di5.l u(Object obj) {
        di5.l lVar = this.f445940g.f445931a.f445979d;
        if (lVar != null) {
            return new kotlinx.coroutines.internal.c0(lVar, obj, ((kotlinx.coroutines.r) this.f445941h).f293222e);
        }
        return null;
    }

    @Override // zk5.s0
    public void w(e0 e0Var) {
        kotlinx.coroutines.internal.l0 l0VarV;
        Throwable th6 = e0Var.f445946g;
        kotlinx.coroutines.q qVar = this.f445941h;
        if (th6 == null) {
            l0VarV = ((kotlinx.coroutines.r) qVar).v(Boolean.FALSE, null, null);
        } else {
            Throwable thA = e0Var.A();
            kotlinx.coroutines.r rVar = (kotlinx.coroutines.r) qVar;
            rVar.getClass();
            l0VarV = rVar.v(new kotlinx.coroutines.d0(thA, false, 2, null), null, null);
        }
        if (l0VarV != null) {
            this.f445940g.f445932b = e0Var;
            kotlinx.coroutines.r rVar2 = (kotlinx.coroutines.r) qVar;
            rVar2.g(rVar2.resumeMode);
        }
    }
}
