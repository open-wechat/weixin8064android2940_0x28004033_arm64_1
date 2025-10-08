package zk5;

import java.util.Arrays;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class k0 implements t {

    /* renamed from: d */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f445958d;

    /* renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f445959e;

    /* renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f445960f;

    /* renamed from: g */
    public static final h0 f445961g = new h0(null);

    /* renamed from: h */
    public static final kotlinx.coroutines.internal.l0 f445962h;

    /* renamed from: i */
    public static final i0 f445963i;
    private volatile /* synthetic */ Object _state = f445963i;
    private volatile /* synthetic */ int _updating = 0;
    private volatile /* synthetic */ Object onCloseHandler = null;

    static {
        kotlinx.coroutines.internal.l0 l0Var = new kotlinx.coroutines.internal.l0("UNDEFINED");
        f445962h = l0Var;
        f445963i = new i0(l0Var, null);
        f445958d = AtomicReferenceFieldUpdater.newUpdater(k0.class, Object.class, "_state");
        f445959e = AtomicIntegerFieldUpdater.newUpdater(k0.class, "_updating");
        f445960f = AtomicReferenceFieldUpdater.newUpdater(k0.class, Object.class, "onCloseHandler");
    }

    public static final void a(k0 k0Var, j0 j0Var) {
        boolean z16;
        j0[] j0VarArr;
        do {
            Object obj = k0Var._state;
            if (obj instanceof h0) {
                return;
            }
            if (!(obj instanceof i0)) {
                throw new IllegalStateException(("Invalid state " + obj).toString());
            }
            i0 i0Var = (i0) obj;
            Object obj2 = i0Var.f445952a;
            j0[] j0VarArr2 = i0Var.f445953b;
            kotlin.jvm.internal.o.d(j0VarArr2);
            int length = j0VarArr2.length;
            int iS = ph5.z.S(j0VarArr2, j0Var);
            z16 = true;
            if (length == 1) {
                j0VarArr = null;
            } else {
                j0[] j0VarArr3 = new j0[length - 1];
                ph5.v.o(j0VarArr2, j0VarArr3, 0, 0, iS, 6, null);
                ph5.v.o(j0VarArr2, j0VarArr3, iS, iS + 1, 0, 8, null);
                j0VarArr = j0VarArr3;
            }
            i0 i0Var2 = new i0(obj2, j0VarArr);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f445958d;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(k0Var, obj, i0Var2)) {
                    break;
                } else if (atomicReferenceFieldUpdater.get(k0Var) != obj) {
                    z16 = false;
                    break;
                }
            }
        } while (!z16);
    }

    @Override // zk5.t
    public void b(CancellationException cancellationException) {
        o(cancellationException);
    }

    public final h0 c(Object obj) {
        Object obj2;
        boolean z16;
        if (!f445959e.compareAndSet(this, 0, 1)) {
            return null;
        }
        do {
            try {
                obj2 = this._state;
                if (obj2 instanceof h0) {
                    return (h0) obj2;
                }
                if (!(obj2 instanceof i0)) {
                    throw new IllegalStateException(("Invalid state " + obj2).toString());
                }
                i0 i0Var = new i0(obj, ((i0) obj2).f445953b);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f445958d;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, i0Var)) {
                        z16 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        z16 = false;
                        break;
                    }
                }
            } finally {
                this._updating = 0;
            }
        } while (!z16);
        j0[] j0VarArr = ((i0) obj2).f445953b;
        if (j0VarArr != null) {
            for (j0 j0Var : j0VarArr) {
                j0Var.u(obj);
            }
        }
        return null;
    }

    @Override // zk5.t
    public t0 e() {
        j0[] j0VarArr;
        boolean z16;
        j0 j0Var = new j0(this);
        do {
            Object obj = this._state;
            if (obj instanceof h0) {
                j0Var.o(((h0) obj).f445950a);
                return j0Var;
            }
            if (!(obj instanceof i0)) {
                throw new IllegalStateException(("Invalid state " + obj).toString());
            }
            i0 i0Var = (i0) obj;
            Object obj2 = i0Var.f445952a;
            if (obj2 != f445962h) {
                j0Var.u(obj2);
            }
            Object obj3 = i0Var.f445952a;
            j0[] j0VarArr2 = i0Var.f445953b;
            if (j0VarArr2 == null) {
                j0VarArr = new j0[]{j0Var};
            } else {
                int length = j0VarArr2.length;
                Object[] objArrCopyOf = Arrays.copyOf(j0VarArr2, length + 1);
                objArrCopyOf[length] = j0Var;
                j0VarArr = (j0[]) objArrCopyOf;
            }
            i0 i0Var2 = new i0(obj3, j0VarArr);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f445958d;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, i0Var2)) {
                    z16 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    z16 = false;
                    break;
                }
            }
        } while (!z16);
        return j0Var;
    }

    @Override // zk5.y0
    public Object g(Object obj) {
        h0 h0VarC = c(obj);
        if (h0VarC == null) {
            return oh5.f0.f319900a;
        }
        Throwable g0Var = h0VarC.f445950a;
        if (g0Var == null) {
            g0Var = new g0("Channel was closed");
        }
        return new a0(g0Var);
    }

    @Override // zk5.y0
    public boolean k() {
        return this._state instanceof h0;
    }

    @Override // zk5.y0
    public boolean o(Throwable th6) {
        Object obj;
        boolean z16;
        boolean z17;
        kotlinx.coroutines.internal.l0 l0Var;
        do {
            obj = this._state;
            z16 = false;
            if (obj instanceof h0) {
                return false;
            }
            if (!(obj instanceof i0)) {
                throw new IllegalStateException(("Invalid state " + obj).toString());
            }
            h0 h0Var = th6 == null ? f445961g : new h0(th6);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f445958d;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, h0Var)) {
                    z17 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    z17 = false;
                    break;
                }
            }
        } while (!z17);
        j0[] j0VarArr = ((i0) obj).f445953b;
        if (j0VarArr != null) {
            for (j0 j0Var : j0VarArr) {
                j0Var.o(th6);
            }
        }
        Object obj2 = this.onCloseHandler;
        if (obj2 != null && obj2 != (l0Var = l.f445969f)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f445960f;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, l0Var)) {
                    z16 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                    break;
                }
            }
            if (z16) {
                kotlin.jvm.internal.m0.e(obj2, 1);
                ((di5.l) obj2).invoke(th6);
            }
        }
        return true;
    }

    @Override // zk5.y0
    public Object p(Object obj, Continuation continuation) throws Throwable {
        h0 h0VarC = c(obj);
        if (h0VarC == null) {
            uh5.a aVar = uh5.a.f373049d;
            return oh5.f0.f319900a;
        }
        Throwable th6 = h0VarC.f445950a;
        if (th6 == null) {
            throw new g0("Channel was closed");
        }
        throw th6;
    }
}
