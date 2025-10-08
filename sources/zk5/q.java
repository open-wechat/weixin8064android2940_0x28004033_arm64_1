package zk5;

import com.tencent.wcdb.core.Database;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes12.dex */
public final class q extends o implements t {
    private volatile /* synthetic */ long _head;
    private volatile /* synthetic */ int _size;
    private volatile /* synthetic */ long _tail;

    /* renamed from: g, reason: collision with root package name */
    public final int f445984g;

    /* renamed from: h, reason: collision with root package name */
    public final ReentrantLock f445985h;

    /* renamed from: i, reason: collision with root package name */
    public final Object[] f445986i;

    /* renamed from: m, reason: collision with root package name */
    public final List f445987m;

    public q(int i16) {
        super(null);
        this.f445984g = i16;
        if (!(i16 >= 1)) {
            throw new IllegalArgumentException(("ArrayBroadcastChannel capacity must be at least 1, but " + i16 + " was specified").toString());
        }
        this.f445985h = new ReentrantLock();
        this.f445986i = new Object[i16];
        this._head = 0L;
        this._tail = 0L;
        this._size = 0;
        Method method = kotlinx.coroutines.internal.e.f293140a;
        this.f445987m = new CopyOnWriteArrayList();
    }

    public static final long x(q qVar) {
        return qVar._tail;
    }

    public static void z(q qVar, p pVar, p pVar2, int i16, Object obj) {
        w0 w0VarW;
        if ((i16 & 1) != 0) {
            pVar = null;
        }
        if ((i16 & 2) != 0) {
            pVar2 = null;
        }
        while (true) {
            ReentrantLock reentrantLock = qVar.f445985h;
            reentrantLock.lock();
            if (pVar != null) {
                try {
                    pVar.J(qVar._tail);
                    boolean zIsEmpty = ((CopyOnWriteArrayList) qVar.f445987m).isEmpty();
                    ((CopyOnWriteArrayList) qVar.f445987m).add(pVar);
                    if (!zIsEmpty) {
                        return;
                    }
                } finally {
                    reentrantLock.unlock();
                }
            }
            if (pVar2 != null) {
                ((CopyOnWriteArrayList) qVar.f445987m).remove(pVar2);
                if (qVar._head != pVar2.H()) {
                    return;
                }
            }
            Iterator it = ((CopyOnWriteArrayList) qVar.f445987m).iterator();
            long j16 = Database.DictDefaultMatchValue;
            while (it.hasNext()) {
                long jH = ((p) it.next()).H();
                if (j16 > jH) {
                    j16 = jH;
                }
            }
            long j17 = qVar._tail;
            long j18 = qVar._head;
            if (j16 > j17) {
                j16 = j17;
            }
            if (j16 <= j18) {
                return;
            }
            int i17 = qVar._size;
            while (j18 < j16) {
                Object[] objArr = qVar.f445986i;
                int i18 = qVar.f445984g;
                objArr[(int) (j18 % i18)] = null;
                boolean z16 = i17 >= i18;
                j18++;
                qVar._head = j18;
                i17--;
                qVar._size = i17;
                if (z16) {
                    do {
                        w0VarW = qVar.w();
                        if (w0VarW != null && !(w0VarW instanceof e0)) {
                        }
                    } while (w0VarW.y(null) == null);
                    qVar.f445986i[(int) (j17 % qVar.f445984g)] = w0VarW.w();
                    qVar._size = i17 + 1;
                    qVar._tail = j17 + 1;
                    reentrantLock.unlock();
                    w0VarW.u();
                    qVar.y();
                    pVar = null;
                    pVar2 = null;
                }
            }
            return;
        }
    }

    @Override // zk5.t
    public void b(CancellationException cancellationException) {
        o(cancellationException);
        Iterator it = ((CopyOnWriteArrayList) this.f445987m).iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            pVar.B(pVar.o(cancellationException));
        }
    }

    @Override // zk5.t
    public t0 e() {
        p pVar = new p(this);
        z(this, pVar, null, 2, null);
        return pVar;
    }

    @Override // zk5.o
    public String f() {
        return "(buffer:capacity=" + this.f445986i.length + ",size=" + this._size + ')';
    }

    @Override // zk5.o, zk5.y0
    public boolean o(Throwable th6) {
        if (!super.o(th6)) {
            return false;
        }
        y();
        return true;
    }

    @Override // zk5.o
    public boolean s() {
        return false;
    }

    @Override // zk5.o
    public boolean t() {
        return this._size >= this.f445984g;
    }

    @Override // zk5.o
    public Object u(Object obj) {
        ReentrantLock reentrantLock = this.f445985h;
        reentrantLock.lock();
        try {
            e0 e0VarQ = q();
            if (e0VarQ != null) {
                return e0VarQ;
            }
            int i16 = this._size;
            if (i16 >= this.f445984g) {
                return l.f445966c;
            }
            long j16 = this._tail;
            this.f445986i[(int) (j16 % this.f445984g)] = obj;
            this._size = i16 + 1;
            this._tail = j16 + 1;
            reentrantLock.unlock();
            y();
            return l.f445965b;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void y() {
        boolean z16;
        Iterator it = ((CopyOnWriteArrayList) this.f445987m).iterator();
        boolean z17 = false;
        loop0: while (true) {
            z16 = z17;
            while (it.hasNext()) {
                if (((p) it.next()).G()) {
                    break;
                } else {
                    z16 = true;
                }
            }
            z17 = true;
        }
        if (z17 || !z16) {
            z(this, null, null, 3, null);
        }
    }
}
