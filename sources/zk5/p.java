package zk5;

import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes12.dex */
public final class p extends k implements t0 {
    private volatile /* synthetic */ long _subHead;

    /* renamed from: g */
    public final q f445982g;

    /* renamed from: h */
    public final ReentrantLock f445983h;

    public p(q qVar) {
        super(null);
        this.f445982g = qVar;
        this.f445983h = new ReentrantLock();
        this._subHead = 0L;
    }

    @Override // zk5.k
    public Object D() {
        boolean z16;
        ReentrantLock reentrantLock = this.f445983h;
        reentrantLock.lock();
        try {
            Object objI = I();
            if ((objI instanceof e0) || objI == l.f445967d) {
                z16 = false;
            } else {
                this._subHead++;
                z16 = true;
            }
            reentrantLock.unlock();
            e0 e0Var = objI instanceof e0 ? (e0) objI : null;
            if (e0Var != null) {
                o(e0Var.f445946g);
            }
            if (G() ? true : z16) {
                q.z(this.f445982g, null, null, 3, null);
            }
            return objI;
        } catch (Throwable th6) {
            reentrantLock.unlock();
            throw th6;
        }
    }

    @Override // zk5.k
    public Object E(kotlinx.coroutines.selects.h hVar) {
        ReentrantLock reentrantLock = this.f445983h;
        reentrantLock.lock();
        try {
            Object objI = I();
            boolean z16 = false;
            if (!(objI instanceof e0) && objI != l.f445967d) {
                if (((kotlinx.coroutines.selects.f) hVar).B()) {
                    this._subHead++;
                    z16 = true;
                } else {
                    objI = kotlinx.coroutines.selects.i.f293285b;
                }
            }
            reentrantLock.unlock();
            e0 e0Var = objI instanceof e0 ? (e0) objI : null;
            if (e0Var != null) {
                o(e0Var.f445946g);
            }
            if (G() ? true : z16) {
                q.z(this.f445982g, null, null, 3, null);
            }
            return objI;
        } catch (Throwable th6) {
            reentrantLock.unlock();
            throw th6;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0038, code lost:
    
        r4 = (zk5.e0) r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean G() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            zk5.e0 r2 = r10.m()
            r3 = 1
            if (r2 == 0) goto Lb
        L9:
            r2 = r0
            goto L1b
        Lb:
            boolean r2 = r10.z()
            if (r2 == 0) goto L1a
            zk5.q r2 = r10.f445982g
            zk5.e0 r2 = r2.m()
            if (r2 != 0) goto L1a
            goto L9
        L1a:
            r2 = r3
        L1b:
            r4 = 0
            if (r2 == 0) goto L6c
            java.util.concurrent.locks.ReentrantLock r2 = r10.f445983h
            boolean r2 = r2.tryLock()
            if (r2 == 0) goto L6c
            java.lang.Object r2 = r10.I()     // Catch: java.lang.Throwable -> L65
            kotlinx.coroutines.internal.l0 r5 = zk5.l.f445967d     // Catch: java.lang.Throwable -> L65
            if (r2 != r5) goto L34
        L2e:
            java.util.concurrent.locks.ReentrantLock r2 = r10.f445983h
            r2.unlock()
            goto L2
        L34:
            boolean r5 = r2 instanceof zk5.e0     // Catch: java.lang.Throwable -> L65
            if (r5 == 0) goto L41
            r4 = r2
            zk5.e0 r4 = (zk5.e0) r4     // Catch: java.lang.Throwable -> L65
        L3b:
            java.util.concurrent.locks.ReentrantLock r0 = r10.f445983h
            r0.unlock()
            goto L6c
        L41:
            zk5.u0 r5 = r10.v()     // Catch: java.lang.Throwable -> L65
            if (r5 != 0) goto L48
            goto L3b
        L48:
            boolean r6 = r5 instanceof zk5.e0     // Catch: java.lang.Throwable -> L65
            if (r6 == 0) goto L4d
            goto L3b
        L4d:
            kotlinx.coroutines.internal.l0 r4 = r5.h(r2, r4)     // Catch: java.lang.Throwable -> L65
            if (r4 != 0) goto L54
            goto L2e
        L54:
            long r6 = r10._subHead     // Catch: java.lang.Throwable -> L65
            r8 = 1
            long r6 = r6 + r8
            r10._subHead = r6     // Catch: java.lang.Throwable -> L65
            java.util.concurrent.locks.ReentrantLock r1 = r10.f445983h
            r1.unlock()
            r5.f(r2)
            r1 = r3
            goto L2
        L65:
            r0 = move-exception
            java.util.concurrent.locks.ReentrantLock r1 = r10.f445983h
            r1.unlock()
            throw r0
        L6c:
            if (r4 == 0) goto L73
            java.lang.Throwable r0 = r4.f445946g
            r10.o(r0)
        L73:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: zk5.p.G():boolean");
    }

    public final long H() {
        return this._subHead;
    }

    public final Object I() {
        long j16 = this._subHead;
        e0 e0VarM = this.f445982g.m();
        if (j16 >= q.x(this.f445982g)) {
            if (e0VarM != null) {
                return e0VarM;
            }
            e0 e0VarM2 = m();
            return e0VarM2 == null ? l.f445967d : e0VarM2;
        }
        Object obj = this.f445982g.f445986i[(int) (j16 % r2.f445984g)];
        e0 e0VarM3 = m();
        return e0VarM3 != null ? e0VarM3 : obj;
    }

    public final void J(long j16) {
        this._subHead = j16;
    }

    @Override // zk5.o, zk5.y0
    public boolean o(Throwable th6) {
        boolean zO = super.o(th6);
        if (zO) {
            q.z(this.f445982g, null, this, 1, null);
            ReentrantLock reentrantLock = this.f445983h;
            reentrantLock.lock();
            try {
                this._subHead = q.x(this.f445982g);
            } finally {
                reentrantLock.unlock();
            }
        }
        return zO;
    }

    @Override // zk5.o
    public boolean s() {
        throw new IllegalStateException("Should not be used".toString());
    }

    @Override // zk5.o
    public boolean t() {
        throw new IllegalStateException("Should not be used".toString());
    }

    @Override // zk5.k
    public boolean y() {
        return false;
    }

    @Override // zk5.k
    public boolean z() {
        return this._subHead >= q.x(this.f445982g);
    }
}
