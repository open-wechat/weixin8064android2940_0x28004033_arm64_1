package zk5;

import java.util.Arrays;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes12.dex */
public class r extends k {

    /* renamed from: g, reason: collision with root package name */
    public final int f445988g;

    /* renamed from: h, reason: collision with root package name */
    public final u f445989h;

    /* renamed from: i, reason: collision with root package name */
    public final ReentrantLock f445990i;

    /* renamed from: m, reason: collision with root package name */
    public Object[] f445991m;

    /* renamed from: n, reason: collision with root package name */
    public int f445992n;
    private volatile /* synthetic */ int size;

    public r(int i16, u uVar, di5.l lVar) {
        super(lVar);
        this.f445988g = i16;
        this.f445989h = uVar;
        if (!(i16 >= 1)) {
            throw new IllegalArgumentException(("ArrayChannel capacity must be at least 1, but " + i16 + " was specified").toString());
        }
        this.f445990i = new ReentrantLock();
        Object[] objArr = new Object[Math.min(i16, 8)];
        ph5.v.t(objArr, l.f445964a, 0, 0, 6, null);
        this.f445991m = objArr;
        this.size = 0;
    }

    @Override // zk5.k
    public void B(boolean z16) {
        di5.l lVar = this.f445979d;
        ReentrantLock reentrantLock = this.f445990i;
        reentrantLock.lock();
        try {
            int i16 = this.size;
            kotlinx.coroutines.internal.v0 v0VarA = null;
            for (int i17 = 0; i17 < i16; i17++) {
                Object obj = this.f445991m[this.f445992n];
                kotlinx.coroutines.internal.l0 l0Var = l.f445964a;
                if (lVar != null && obj != l0Var) {
                    v0VarA = kotlinx.coroutines.internal.d0.a(lVar, obj, v0VarA);
                }
                Object[] objArr = this.f445991m;
                int i18 = this.f445992n;
                objArr[i18] = l0Var;
                this.f445992n = (i18 + 1) % objArr.length;
            }
            this.size = 0;
            reentrantLock.unlock();
            super.B(z16);
            if (v0VarA != null) {
                throw v0VarA;
            }
        } catch (Throwable th6) {
            reentrantLock.unlock();
            throw th6;
        }
    }

    @Override // zk5.k
    public Object D() {
        Object objW;
        ReentrantLock reentrantLock = this.f445990i;
        reentrantLock.lock();
        try {
            int i16 = this.size;
            Object obj = l.f445967d;
            if (i16 == 0) {
                e0 e0VarQ = q();
                if (e0VarQ != null) {
                    obj = e0VarQ;
                }
                return obj;
            }
            Object[] objArr = this.f445991m;
            int i17 = this.f445992n;
            Object obj2 = objArr[i17];
            w0 w0Var = null;
            objArr[i17] = null;
            this.size = i16 - 1;
            boolean z16 = false;
            if (i16 == this.f445988g) {
                w0 w0Var2 = null;
                while (true) {
                    w0 w0VarW = w();
                    if (w0VarW == null) {
                        w0Var = w0Var2;
                        break;
                    }
                    if (w0VarW.y(null) != null) {
                        objW = w0VarW.w();
                        z16 = true;
                        w0Var = w0VarW;
                        break;
                    }
                    w0VarW.z();
                    w0Var2 = w0VarW;
                }
            } else {
                objW = obj;
            }
            if (objW != obj && !(objW instanceof e0)) {
                this.size = i16;
                Object[] objArr2 = this.f445991m;
                objArr2[(this.f445992n + i16) % objArr2.length] = objW;
            }
            this.f445992n = (this.f445992n + 1) % this.f445991m.length;
            if (z16) {
                kotlin.jvm.internal.o.d(w0Var);
                w0Var.u();
            }
            return obj2;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // zk5.k
    public Object E(kotlinx.coroutines.selects.h hVar) {
        boolean z16;
        Object objC;
        ReentrantLock reentrantLock = this.f445990i;
        reentrantLock.lock();
        try {
            int i16 = this.size;
            Object obj = l.f445967d;
            if (i16 == 0) {
                e0 e0VarQ = q();
                if (e0VarQ != null) {
                    obj = e0VarQ;
                }
                return obj;
            }
            Object[] objArr = this.f445991m;
            int i17 = this.f445992n;
            Object obj2 = objArr[i17];
            Object objH = null;
            objArr[i17] = null;
            this.size = i16 - 1;
            if (i16 == this.f445988g) {
                while (true) {
                    g gVar = new g(this.f445980e);
                    kotlinx.coroutines.selects.f fVar = (kotlinx.coroutines.selects.f) hVar;
                    fVar.getClass();
                    objC = new kotlinx.coroutines.selects.a(fVar, gVar).c(null);
                    if (objC != null) {
                        if (objC == obj) {
                            break;
                        }
                        if (objC != kotlinx.coroutines.internal.c.f293135b) {
                            if (objC == kotlinx.coroutines.selects.i.f293285b) {
                                this.size = i16;
                                this.f445991m[this.f445992n] = obj2;
                                return objC;
                            }
                            if (!(objC instanceof e0)) {
                                throw new IllegalStateException(("performAtomicTrySelect(describeTryOffer) returned " + objC).toString());
                            }
                            z16 = true;
                            objH = objC;
                        }
                    } else {
                        objH = gVar.h();
                        objC = ((w0) objH).w();
                        z16 = true;
                        break;
                    }
                }
            } else {
                z16 = false;
                objC = obj;
            }
            if (objC != obj && !(objC instanceof e0)) {
                this.size = i16;
                Object[] objArr2 = this.f445991m;
                objArr2[(this.f445992n + i16) % objArr2.length] = objC;
            } else if (!((kotlinx.coroutines.selects.f) hVar).B()) {
                this.size = i16;
                this.f445991m[this.f445992n] = obj2;
                return kotlinx.coroutines.selects.i.f293285b;
            }
            this.f445992n = (this.f445992n + 1) % this.f445991m.length;
            if (z16) {
                kotlin.jvm.internal.o.d(objH);
                ((w0) objH).u();
            }
            return obj2;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void G(int i16, Object obj) {
        int i17 = this.f445988g;
        if (i16 >= i17) {
            Object[] objArr = this.f445991m;
            int i18 = this.f445992n;
            objArr[i18 % objArr.length] = null;
            objArr[(i16 + i18) % objArr.length] = obj;
            this.f445992n = (i18 + 1) % objArr.length;
            return;
        }
        Object[] objArr2 = this.f445991m;
        if (i16 >= objArr2.length) {
            int iMin = Math.min(objArr2.length * 2, i17);
            Object[] objArr3 = new Object[iMin];
            for (int i19 = 0; i19 < i16; i19++) {
                Object[] objArr4 = this.f445991m;
                objArr3[i19] = objArr4[(this.f445992n + i19) % objArr4.length];
            }
            Arrays.fill(objArr3, i16, iMin, l.f445964a);
            this.f445991m = objArr3;
            this.f445992n = 0;
        }
        Object[] objArr5 = this.f445991m;
        objArr5[(this.f445992n + i16) % objArr5.length] = obj;
    }

    @Override // zk5.o
    public Object c(w0 w0Var) {
        ReentrantLock reentrantLock = this.f445990i;
        reentrantLock.lock();
        try {
            return super.c(w0Var);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // zk5.o
    public String f() {
        return "(buffer:capacity=" + this.f445988g + ",size=" + this.size + ')';
    }

    @Override // zk5.k, zk5.t0
    public boolean isEmpty() {
        ReentrantLock reentrantLock = this.f445990i;
        reentrantLock.lock();
        try {
            return A();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // zk5.k, zk5.t0
    public boolean l() {
        ReentrantLock reentrantLock = this.f445990i;
        reentrantLock.lock();
        try {
            return super.l();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // zk5.o
    public final boolean s() {
        return false;
    }

    @Override // zk5.o
    public final boolean t() {
        return this.size == this.f445988g && this.f445989h == u.SUSPEND;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0039 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003d  */
    @Override // zk5.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object u(java.lang.Object r7) {
        /*
            r6 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r6.f445990i
            r0.lock()
            int r1 = r6.size     // Catch: java.lang.Throwable -> L6a
            zk5.e0 r2 = r6.q()     // Catch: java.lang.Throwable -> L6a
            if (r2 == 0) goto L11
            r0.unlock()
            return r2
        L11:
            int r2 = r6.f445988g     // Catch: java.lang.Throwable -> L6a
            kotlinx.coroutines.internal.l0 r3 = zk5.l.f445965b
            r4 = 0
            if (r1 >= r2) goto L1d
            int r2 = r1 + 1
            r6.size = r2     // Catch: java.lang.Throwable -> L6a
            goto L33
        L1d:
            zk5.u r2 = r6.f445989h     // Catch: java.lang.Throwable -> L6a
            int r2 = r2.ordinal()     // Catch: java.lang.Throwable -> L6a
            if (r2 == 0) goto L35
            r5 = 1
            if (r2 == r5) goto L33
            r5 = 2
            if (r2 != r5) goto L2d
            r2 = r3
            goto L37
        L2d:
            oh5.j r7 = new oh5.j     // Catch: java.lang.Throwable -> L6a
            r7.<init>()     // Catch: java.lang.Throwable -> L6a
            throw r7     // Catch: java.lang.Throwable -> L6a
        L33:
            r2 = r4
            goto L37
        L35:
            kotlinx.coroutines.internal.l0 r2 = zk5.l.f445966c     // Catch: java.lang.Throwable -> L6a
        L37:
            if (r2 == 0) goto L3d
            r0.unlock()
            return r2
        L3d:
            if (r1 != 0) goto L63
        L3f:
            zk5.u0 r2 = r6.v()     // Catch: java.lang.Throwable -> L6a
            if (r2 != 0) goto L46
            goto L63
        L46:
            boolean r5 = r2 instanceof zk5.e0     // Catch: java.lang.Throwable -> L6a
            if (r5 == 0) goto L50
            r6.size = r1     // Catch: java.lang.Throwable -> L6a
            r0.unlock()
            return r2
        L50:
            kotlinx.coroutines.internal.l0 r5 = r2.h(r7, r4)     // Catch: java.lang.Throwable -> L6a
            if (r5 == 0) goto L3f
            r6.size = r1     // Catch: java.lang.Throwable -> L6a
            r0.unlock()
            r2.f(r7)
            java.lang.Object r7 = r2.e()
            return r7
        L63:
            r6.G(r1, r7)     // Catch: java.lang.Throwable -> L6a
            r0.unlock()
            return r3
        L6a:
            r7 = move-exception
            r0.unlock()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: zk5.r.u(java.lang.Object):java.lang.Object");
    }

    @Override // zk5.k
    public boolean x(s0 s0Var) {
        ReentrantLock reentrantLock = this.f445990i;
        reentrantLock.lock();
        try {
            return super.x(s0Var);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // zk5.k
    public final boolean y() {
        return false;
    }

    @Override // zk5.k
    public final boolean z() {
        return this.size == 0;
    }
}
