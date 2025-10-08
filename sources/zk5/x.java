package zk5;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.r2;

/* loaded from: classes12.dex */
public abstract class x extends kotlinx.coroutines.a implements w {

    /* renamed from: f */
    public final w f445999f;

    public x(th5.l lVar, w wVar, boolean z16, boolean z17) {
        super(lVar, z16, z17);
        this.f445999f = wVar;
    }

    @Override // kotlinx.coroutines.b3, kotlinx.coroutines.q2
    public final void b(CancellationException cancellationException) throws Throwable {
        if (P()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new r2(x(), null, this);
        }
        v(cancellationException);
    }

    @Override // zk5.y0
    public void d(di5.l lVar) {
        this.f445999f.d(lVar);
    }

    @Override // zk5.y0
    public Object g(Object obj) {
        return this.f445999f.g(obj);
    }

    @Override // zk5.t0
    public kotlinx.coroutines.selects.g h() {
        return this.f445999f.h();
    }

    @Override // zk5.t0
    public Object i() {
        return this.f445999f.i();
    }

    @Override // zk5.t0
    public boolean isEmpty() {
        return this.f445999f.isEmpty();
    }

    @Override // zk5.t0
    public y iterator() {
        return this.f445999f.iterator();
    }

    @Override // zk5.t0
    public Object j(Continuation continuation) {
        Object objJ = this.f445999f.j(continuation);
        uh5.a aVar = uh5.a.f373049d;
        return objJ;
    }

    @Override // zk5.y0
    public boolean k() {
        return this.f445999f.k();
    }

    @Override // zk5.t0
    public boolean l() {
        return this.f445999f.l();
    }

    @Override // zk5.t0
    public Object n(Continuation continuation) {
        return this.f445999f.n(continuation);
    }

    @Override // zk5.y0
    public boolean o(Throwable th6) {
        return this.f445999f.o(th6);
    }

    @Override // zk5.y0
    public boolean offer(Object obj) {
        return this.f445999f.offer(obj);
    }

    @Override // zk5.y0
    public Object p(Object obj, Continuation continuation) {
        return this.f445999f.p(obj, continuation);
    }

    @Override // kotlinx.coroutines.b3
    public void v(Throwable th6) throws Throwable {
        CancellationException r2Var = th6 instanceof CancellationException ? (CancellationException) th6 : null;
        if (r2Var == null) {
            r2Var = new r2(x(), th6, this);
        }
        this.f445999f.b(r2Var);
        u(r2Var);
    }
}
