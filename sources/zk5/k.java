package zk5;

import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class k extends o implements w {
    public final boolean A() {
        return !(this.f445980e.m() instanceof w0) && z();
    }

    public void B(boolean z16) {
        e0 e0VarQ = q();
        if (e0VarQ == null) {
            throw new IllegalStateException("Cannot happen".toString());
        }
        Object objA = null;
        while (true) {
            kotlinx.coroutines.internal.t tVarN = e0VarQ.n();
            if (tVarN instanceof kotlinx.coroutines.internal.m) {
                C(objA, e0VarQ);
                return;
            } else if (tVarN.q()) {
                objA = kotlinx.coroutines.internal.j.a(objA, (w0) tVarN);
            } else {
                ((kotlinx.coroutines.internal.f0) tVarN.l()).f293142a.o();
            }
        }
    }

    public void C(Object obj, e0 e0Var) {
        if (obj == null) {
            return;
        }
        if (!(obj instanceof ArrayList)) {
            ((w0) obj).x(e0Var);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            } else {
                ((w0) arrayList.get(size)).x(e0Var);
            }
        }
    }

    public Object D() {
        while (true) {
            w0 w0VarW = w();
            if (w0VarW == null) {
                return l.f445967d;
            }
            if (w0VarW.y(null) != null) {
                w0VarW.u();
                return w0VarW.w();
            }
            w0VarW.z();
        }
    }

    public Object E(kotlinx.coroutines.selects.h hVar) {
        g gVar = new g(this.f445980e);
        kotlinx.coroutines.selects.f fVar = (kotlinx.coroutines.selects.f) hVar;
        fVar.getClass();
        Object objC = new kotlinx.coroutines.selects.a(fVar, gVar).c(null);
        if (objC != null) {
            return objC;
        }
        ((w0) gVar.h()).u();
        return ((w0) gVar.h()).w();
    }

    public final Object F(int i16, Continuation continuation) {
        kotlinx.coroutines.r rVarA = kotlinx.coroutines.t.a(uh5.f.b(continuation));
        di5.l lVar = this.f445979d;
        b bVar = lVar == null ? new b(rVarA, i16) : new c(rVarA, i16, lVar);
        while (true) {
            if (x(bVar)) {
                rVarA.l(new f(this, bVar));
                break;
            }
            Object objD = D();
            if (objD instanceof e0) {
                bVar.w((e0) objD);
                break;
            }
            if (objD != l.f445967d) {
                rVarA.r(bVar.f445936h == 1 ? new c0(objD) : objD, bVar.u(objD));
            }
        }
        Object objI = rVarA.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    @Override // zk5.t0
    public final void b(CancellationException cancellationException) {
        if (l()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new CancellationException(getClass().getSimpleName().concat(" was cancelled"));
        }
        B(o(cancellationException));
    }

    @Override // zk5.t0
    public final kotlinx.coroutines.selects.g h() {
        return new i(this);
    }

    @Override // zk5.t0
    public final Object i() {
        Object objD = D();
        return objD == l.f445967d ? c0.f445938b : objD instanceof e0 ? new a0(((e0) objD).f445946g) : objD;
    }

    @Override // zk5.t0
    public boolean isEmpty() {
        return A();
    }

    @Override // zk5.t0
    public final y iterator() {
        return new a(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0013  */
    @Override // zk5.t0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof zk5.j
            if (r0 == 0) goto L13
            r0 = r5
            zk5.j r0 = (zk5.j) r0
            int r1 = r0.f445956f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f445956f = r1
            goto L18
        L13:
            zk5.j r0 = new zk5.j
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f445954d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f445956f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r5)
            goto L52
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r5)
            java.lang.Object r5 = r4.D()
            kotlinx.coroutines.internal.l0 r2 = zk5.l.f445967d
            if (r5 == r2) goto L49
            boolean r0 = r5 instanceof zk5.e0
            if (r0 == 0) goto L48
            zk5.e0 r5 = (zk5.e0) r5
            java.lang.Throwable r5 = r5.f445946g
            zk5.a0 r0 = new zk5.a0
            r0.<init>(r5)
            r5 = r0
        L48:
            return r5
        L49:
            r0.f445956f = r3
            java.lang.Object r5 = r4.F(r3, r0)
            if (r5 != r1) goto L52
            return r1
        L52:
            zk5.c0 r5 = (zk5.c0) r5
            java.lang.Object r5 = r5.f445939a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: zk5.k.j(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // zk5.t0
    public boolean l() {
        return m() != null && z();
    }

    @Override // zk5.t0
    public final Object n(Continuation continuation) {
        Object objD = D();
        return (objD == l.f445967d || (objD instanceof e0)) ? F(0, continuation) : objD;
    }

    @Override // zk5.o
    public u0 v() {
        u0 u0VarV = super.v();
        if (u0VarV != null) {
            boolean z16 = u0VarV instanceof e0;
        }
        return u0VarV;
    }

    public boolean x(s0 s0Var) {
        int iT;
        kotlinx.coroutines.internal.t tVarN;
        boolean zY = y();
        kotlinx.coroutines.internal.t tVar = this.f445980e;
        if (!zY) {
            h hVar = new h(s0Var, this);
            do {
                kotlinx.coroutines.internal.t tVarN2 = tVar.n();
                if (!(!(tVarN2 instanceof w0))) {
                    return false;
                }
                iT = tVarN2.t(s0Var, tVar, hVar);
                if (iT != 1) {
                }
            } while (iT != 2);
            return false;
        }
        do {
            tVarN = tVar.n();
            if (!(!(tVarN instanceof w0))) {
                return false;
            }
        } while (!tVarN.i(s0Var, tVar));
        return true;
    }

    public abstract boolean y();

    public abstract boolean z();
}
