package zk5;

/* loaded from: classes12.dex */
public final class g extends kotlinx.coroutines.internal.r {
    public g(kotlinx.coroutines.internal.m mVar) {
        super(mVar);
    }

    @Override // kotlinx.coroutines.internal.r, kotlinx.coroutines.internal.o
    public Object b(kotlinx.coroutines.internal.t tVar) {
        if (tVar instanceof e0) {
            return tVar;
        }
        if (tVar instanceof w0) {
            return null;
        }
        return l.f445967d;
    }

    @Override // kotlinx.coroutines.internal.o
    public Object f(kotlinx.coroutines.internal.q qVar) {
        kotlinx.coroutines.internal.l0 l0VarY = ((w0) qVar.f293165a).y(qVar);
        if (l0VarY == null) {
            return kotlinx.coroutines.internal.u.f293177a;
        }
        Object obj = kotlinx.coroutines.internal.c.f293135b;
        if (l0VarY == obj) {
            return obj;
        }
        return null;
    }

    @Override // kotlinx.coroutines.internal.o
    public void g(kotlinx.coroutines.internal.t tVar) {
        ((w0) tVar).z();
    }
}
