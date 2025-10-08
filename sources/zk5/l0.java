package zk5;

import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes12.dex */
public class l0 extends k {

    /* renamed from: g */
    public final ReentrantLock f445970g;

    /* renamed from: h */
    public Object f445971h;

    public l0(di5.l lVar) {
        super(lVar);
        this.f445970g = new ReentrantLock();
        this.f445971h = l.f445964a;
    }

    @Override // zk5.k
    public void B(boolean z16) {
        di5.l lVar;
        ReentrantLock reentrantLock = this.f445970g;
        reentrantLock.lock();
        try {
            kotlinx.coroutines.internal.l0 l0Var = l.f445964a;
            Object obj = this.f445971h;
            kotlinx.coroutines.internal.v0 v0VarA = null;
            if (obj != l0Var && (lVar = this.f445979d) != null) {
                v0VarA = kotlinx.coroutines.internal.d0.a(lVar, obj, null);
            }
            this.f445971h = l0Var;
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
        ReentrantLock reentrantLock = this.f445970g;
        reentrantLock.lock();
        try {
            Object obj = this.f445971h;
            kotlinx.coroutines.internal.l0 l0Var = l.f445964a;
            if (obj != l0Var) {
                this.f445971h = l0Var;
                return obj;
            }
            Object objQ = q();
            if (objQ == null) {
                objQ = l.f445967d;
            }
            return objQ;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // zk5.k
    public Object E(kotlinx.coroutines.selects.h hVar) {
        ReentrantLock reentrantLock = this.f445970g;
        reentrantLock.lock();
        try {
            Object obj = this.f445971h;
            kotlinx.coroutines.internal.l0 l0Var = l.f445964a;
            if (obj == l0Var) {
                Object objQ = q();
                if (objQ == null) {
                    objQ = l.f445967d;
                }
                return objQ;
            }
            if (!((kotlinx.coroutines.selects.f) hVar).B()) {
                return kotlinx.coroutines.selects.i.f293285b;
            }
            Object obj2 = this.f445971h;
            this.f445971h = l0Var;
            return obj2;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // zk5.o
    public String f() {
        ReentrantLock reentrantLock = this.f445970g;
        reentrantLock.lock();
        try {
            return "(value=" + this.f445971h + ')';
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // zk5.k, zk5.t0
    public boolean isEmpty() {
        ReentrantLock reentrantLock = this.f445970g;
        reentrantLock.lock();
        try {
            return A();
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
        return false;
    }

    @Override // zk5.o
    public Object u(Object obj) {
        di5.l lVar;
        u0 u0VarV;
        ReentrantLock reentrantLock = this.f445970g;
        reentrantLock.lock();
        try {
            e0 e0VarQ = q();
            if (e0VarQ != null) {
                return e0VarQ;
            }
            Object obj2 = this.f445971h;
            kotlinx.coroutines.internal.l0 l0Var = l.f445964a;
            kotlinx.coroutines.internal.v0 v0VarA = null;
            if (obj2 == l0Var) {
                do {
                    u0VarV = v();
                    if (u0VarV != null) {
                        if (u0VarV instanceof e0) {
                            return u0VarV;
                        }
                    }
                } while (u0VarV.h(obj, null) == null);
                reentrantLock.unlock();
                u0VarV.f(obj);
                return u0VarV.e();
            }
            Object obj3 = this.f445971h;
            if (obj3 != l0Var && (lVar = this.f445979d) != null) {
                v0VarA = kotlinx.coroutines.internal.d0.a(lVar, obj3, null);
            }
            this.f445971h = obj;
            if (v0VarA == null) {
                return l.f445965b;
            }
            throw v0VarA;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // zk5.k
    public boolean x(s0 s0Var) {
        ReentrantLock reentrantLock = this.f445970g;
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
        ReentrantLock reentrantLock = this.f445970g;
        reentrantLock.lock();
        try {
            return this.f445971h == l.f445964a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
