package zk5;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b1;

/* loaded from: classes12.dex */
public abstract class o implements y0 {

    /* renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f445978f = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "onCloseHandler");

    /* renamed from: d */
    public final di5.l f445979d;

    /* renamed from: e */
    public final kotlinx.coroutines.internal.m f445980e = new kotlinx.coroutines.internal.m();
    private volatile /* synthetic */ Object onCloseHandler = null;

    public o(di5.l lVar) {
        this.f445979d = lVar;
    }

    public static final void a(o oVar, Continuation continuation, Object obj, e0 e0Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        kotlinx.coroutines.internal.v0 v0VarA;
        oVar.r(e0Var);
        Throwable g0Var = e0Var.f445946g;
        if (g0Var == null) {
            g0Var = new g0("Channel was closed");
        }
        di5.l lVar = oVar.f445979d;
        if (lVar == null || (v0VarA = kotlinx.coroutines.internal.d0.a(lVar, obj, null)) == null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(g0Var)));
        } else {
            oh5.a.a(v0VarA, g0Var);
            Result.Companion companion2 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(v0VarA)));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0032, code lost:
    
        if (r3 != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0036, code lost:
    
        return zk5.l.f445968e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0037, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(zk5.w0 r5) {
        /*
            r4 = this;
            boolean r0 = r4.s()
            kotlinx.coroutines.internal.m r1 = r4.f445980e
            if (r0 == 0) goto L18
        L8:
            kotlinx.coroutines.internal.t r0 = r1.n()
            boolean r2 = r0 instanceof zk5.u0
            if (r2 == 0) goto L11
            return r0
        L11:
            boolean r0 = r0.i(r5, r1)
            if (r0 == 0) goto L8
            goto L37
        L18:
            zk5.n r0 = new zk5.n
            r0.<init>(r5, r4)
        L1d:
            kotlinx.coroutines.internal.t r2 = r1.n()
            boolean r3 = r2 instanceof zk5.u0
            if (r3 == 0) goto L26
            return r2
        L26:
            int r2 = r2.t(r5, r1, r0)
            r3 = 1
            if (r2 == r3) goto L32
            r3 = 2
            if (r2 == r3) goto L31
            goto L1d
        L31:
            r3 = 0
        L32:
            if (r3 != 0) goto L37
            kotlinx.coroutines.internal.l0 r5 = zk5.l.f445968e
            return r5
        L37:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: zk5.o.c(zk5.w0):java.lang.Object");
    }

    @Override // zk5.y0
    public void d(di5.l lVar) {
        boolean z16;
        boolean z17;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f445978f;
        while (true) {
            z16 = false;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, lVar)) {
                z17 = true;
                break;
            } else if (atomicReferenceFieldUpdater.get(this) != null) {
                z17 = false;
                break;
            }
        }
        kotlinx.coroutines.internal.l0 l0Var = l.f445969f;
        if (!z17) {
            Object obj = this.onCloseHandler;
            if (obj == l0Var) {
                throw new IllegalStateException("Another handler was already registered and successfully invoked");
            }
            throw new IllegalStateException("Another handler was already registered: " + obj);
        }
        e0 e0VarQ = q();
        if (e0VarQ != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f445978f;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, lVar, l0Var)) {
                    z16 = true;
                    break;
                } else if (atomicReferenceFieldUpdater2.get(this) != lVar) {
                    break;
                }
            }
            if (z16) {
                lVar.invoke(e0VarQ.f445946g);
            }
        }
    }

    public String f() {
        return "";
    }

    @Override // zk5.y0
    public final Object g(Object obj) {
        a0 a0Var;
        Object objU = u(obj);
        if (objU == l.f445965b) {
            return oh5.f0.f319900a;
        }
        if (objU == l.f445966c) {
            e0 e0VarQ = q();
            if (e0VarQ == null) {
                return c0.f445938b;
            }
            r(e0VarQ);
            Throwable g0Var = e0VarQ.f445946g;
            if (g0Var == null) {
                g0Var = new g0("Channel was closed");
            }
            a0Var = new a0(g0Var);
        } else {
            if (!(objU instanceof e0)) {
                throw new IllegalStateException(("trySend returned " + objU).toString());
            }
            e0 e0Var = (e0) objU;
            r(e0Var);
            Throwable g0Var2 = e0Var.f445946g;
            if (g0Var2 == null) {
                g0Var2 = new g0("Channel was closed");
            }
            a0Var = new a0(g0Var2);
        }
        return a0Var;
    }

    @Override // zk5.y0
    public final boolean k() {
        return q() != null;
    }

    public final e0 m() {
        kotlinx.coroutines.internal.t tVarM = this.f445980e.m();
        e0 e0Var = tVarM instanceof e0 ? (e0) tVarM : null;
        if (e0Var == null) {
            return null;
        }
        r(e0Var);
        return e0Var;
    }

    @Override // zk5.y0
    public boolean o(Throwable th6) {
        boolean z16;
        boolean z17;
        Object obj;
        kotlinx.coroutines.internal.l0 l0Var;
        e0 e0Var = new e0(th6);
        kotlinx.coroutines.internal.t tVar = this.f445980e;
        while (true) {
            kotlinx.coroutines.internal.t tVarN = tVar.n();
            z16 = false;
            if (!(!(tVarN instanceof e0))) {
                z17 = false;
                break;
            }
            if (tVarN.i(e0Var, tVar)) {
                z17 = true;
                break;
            }
        }
        if (!z17) {
            e0Var = (e0) this.f445980e.n();
        }
        r(e0Var);
        if (z17 && (obj = this.onCloseHandler) != null && obj != (l0Var = l.f445969f)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f445978f;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, l0Var)) {
                    z16 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            if (z16) {
                kotlin.jvm.internal.m0.e(obj, 1);
                ((di5.l) obj).invoke(th6);
            }
        }
        return z17;
    }

    @Override // zk5.y0
    public boolean offer(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        kotlinx.coroutines.internal.v0 v0VarA;
        try {
            Object objG = g(obj);
            if (!(objG instanceof b0)) {
                return true;
            }
            Throwable thA = c0.a(objG);
            if (thA == null) {
                return false;
            }
            int i16 = kotlinx.coroutines.internal.k0.f293156a;
            throw thA;
        } catch (Throwable th6) {
            di5.l lVar = this.f445979d;
            if (lVar == null || (v0VarA = kotlinx.coroutines.internal.d0.a(lVar, obj, null)) == null) {
                throw th6;
            }
            oh5.a.a(v0VarA, th6);
            throw v0VarA;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0080  */
    @Override // zk5.y0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object p(java.lang.Object r5, kotlin.coroutines.Continuation r6) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r4 = this;
            java.lang.Object r0 = r4.u(r5)
            kotlinx.coroutines.internal.l0 r1 = zk5.l.f445965b
            oh5.f0 r2 = oh5.f0.f319900a
            if (r0 != r1) goto Lb
            return r2
        Lb:
            kotlin.coroutines.Continuation r6 = uh5.f.b(r6)
            kotlinx.coroutines.r r6 = kotlinx.coroutines.t.a(r6)
        L13:
            kotlinx.coroutines.internal.m r0 = r4.f445980e
            kotlinx.coroutines.internal.t r0 = r0.m()
            boolean r0 = r0 instanceof zk5.u0
            if (r0 != 0) goto L25
            boolean r0 = r4.t()
            if (r0 == 0) goto L25
            r0 = 1
            goto L26
        L25:
            r0 = 0
        L26:
            if (r0 == 0) goto L72
            di5.l r0 = r4.f445979d
            if (r0 != 0) goto L32
            zk5.z0 r0 = new zk5.z0
            r0.<init>(r5, r6)
            goto L38
        L32:
            zk5.a1 r3 = new zk5.a1
            r3.<init>(r5, r6, r0)
            r0 = r3
        L38:
            java.lang.Object r3 = r4.c(r0)
            if (r3 != 0) goto L47
            kotlinx.coroutines.k3 r5 = new kotlinx.coroutines.k3
            r5.<init>(r0)
            r6.l(r5)
            goto L8d
        L47:
            boolean r0 = r3 instanceof zk5.e0
            if (r0 == 0) goto L51
            zk5.e0 r3 = (zk5.e0) r3
            a(r4, r6, r5, r3)
            goto L8d
        L51:
            kotlinx.coroutines.internal.l0 r0 = zk5.l.f445968e
            if (r3 == r0) goto L72
            boolean r0 = r3 instanceof zk5.s0
            if (r0 == 0) goto L5a
            goto L72
        L5a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "enqueueSend returned "
            r6.<init>(r0)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L72:
            java.lang.Object r0 = r4.u(r5)
            if (r0 != r1) goto L80
            java.lang.Object r5 = kotlin.Result.m311constructorimpl(r2)
            r6.resumeWith(r5)
            goto L8d
        L80:
            kotlinx.coroutines.internal.l0 r3 = zk5.l.f445966c
            if (r0 == r3) goto L13
            boolean r1 = r0 instanceof zk5.e0
            if (r1 == 0) goto L9b
            zk5.e0 r0 = (zk5.e0) r0
            a(r4, r6, r5, r0)
        L8d:
            java.lang.Object r5 = r6.i()
            uh5.a r6 = uh5.a.f373049d
            if (r5 != r6) goto L96
            goto L97
        L96:
            r5 = r2
        L97:
            if (r5 != r6) goto L9a
            return r5
        L9a:
            return r2
        L9b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "offerInternal returned "
            r6.<init>(r1)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: zk5.o.p(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final e0 q() {
        kotlinx.coroutines.internal.t tVarN = this.f445980e.n();
        e0 e0Var = tVarN instanceof e0 ? (e0) tVarN : null;
        if (e0Var == null) {
            return null;
        }
        r(e0Var);
        return e0Var;
    }

    public final void r(e0 e0Var) {
        Object objA = null;
        while (true) {
            kotlinx.coroutines.internal.t tVarN = e0Var.n();
            s0 s0Var = tVarN instanceof s0 ? (s0) tVarN : null;
            if (s0Var == null) {
                break;
            } else if (s0Var.q()) {
                objA = kotlinx.coroutines.internal.j.a(objA, s0Var);
            } else {
                ((kotlinx.coroutines.internal.f0) s0Var.l()).f293142a.o();
            }
        }
        if (objA != null) {
            if (!(objA instanceof ArrayList)) {
                ((s0) objA).w(e0Var);
                return;
            }
            ArrayList arrayList = (ArrayList) objA;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                ((s0) arrayList.get(size)).w(e0Var);
            }
        }
    }

    public abstract boolean s();

    public abstract boolean t();

    public String toString() {
        String string;
        String string2;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(getClass().getSimpleName());
        sb6.append('@');
        sb6.append(b1.a(this));
        sb6.append('{');
        kotlinx.coroutines.internal.t tVar = this.f445980e;
        kotlinx.coroutines.internal.t tVarM = tVar.m();
        if (tVarM == tVar) {
            string2 = "EmptyQueue";
        } else {
            if (tVarM instanceof e0) {
                string = tVarM.toString();
            } else if (tVarM instanceof s0) {
                string = "ReceiveQueued";
            } else if (tVarM instanceof w0) {
                string = "SendQueued";
            } else {
                string = "UNEXPECTED:" + tVarM;
            }
            kotlinx.coroutines.internal.t tVarN = tVar.n();
            if (tVarN != tVarM) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(string);
                sb7.append(",queueSize=");
                int i16 = 0;
                for (kotlinx.coroutines.internal.t tVarM2 = (kotlinx.coroutines.internal.t) tVar.l(); !kotlin.jvm.internal.o.b(tVarM2, tVar); tVarM2 = tVarM2.m()) {
                    if (tVarM2 instanceof kotlinx.coroutines.internal.t) {
                        i16++;
                    }
                }
                sb7.append(i16);
                string2 = sb7.toString();
                if (tVarN instanceof e0) {
                    string2 = string2 + ",closedForSend=" + tVarN;
                }
            } else {
                string2 = string;
            }
        }
        sb6.append(string2);
        sb6.append('}');
        sb6.append(f());
        return sb6.toString();
    }

    public Object u(Object obj) {
        u0 u0VarV;
        do {
            u0VarV = v();
            if (u0VarV == null) {
                return l.f445966c;
            }
        } while (u0VarV.h(obj, null) == null);
        u0VarV.f(obj);
        return u0VarV.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.internal.t] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public u0 v() {
        ?? r16;
        kotlinx.coroutines.internal.t tVarR;
        kotlinx.coroutines.internal.m mVar = this.f445980e;
        while (true) {
            r16 = (kotlinx.coroutines.internal.t) mVar.l();
            if (r16 == mVar || !(r16 instanceof u0)) {
                break;
            }
            if (((((u0) r16) instanceof e0) && !r16.p()) || (tVarR = r16.r()) == null) {
                break;
            }
            tVarR.o();
        }
        r16 = 0;
        return (u0) r16;
    }

    public final w0 w() {
        kotlinx.coroutines.internal.t tVar;
        kotlinx.coroutines.internal.t tVarR;
        kotlinx.coroutines.internal.m mVar = this.f445980e;
        while (true) {
            tVar = (kotlinx.coroutines.internal.t) mVar.l();
            if (tVar == mVar || !(tVar instanceof w0)) {
                break;
            }
            if (((((w0) tVar) instanceof e0) && !tVar.p()) || (tVarR = tVar.r()) == null) {
                break;
            }
            tVarR.o();
        }
        tVar = null;
        return (w0) tVar;
    }
}
