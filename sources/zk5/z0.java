package zk5;

import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.b1;

/* loaded from: classes12.dex */
public class z0 extends w0 {

    /* renamed from: g, reason: collision with root package name */
    public final Object f446000g;

    /* renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.q f446001h;

    public z0(Object obj, kotlinx.coroutines.q qVar) {
        this.f446000g = obj;
        this.f446001h = qVar;
    }

    @Override // kotlinx.coroutines.internal.t
    public String toString() {
        return getClass().getSimpleName() + '@' + b1.a(this) + '(' + this.f446000g + ')';
    }

    @Override // zk5.w0
    public void u() {
        kotlinx.coroutines.r rVar = (kotlinx.coroutines.r) this.f446001h;
        rVar.g(rVar.resumeMode);
    }

    @Override // zk5.w0
    public Object w() {
        return this.f446000g;
    }

    @Override // zk5.w0
    public void x(e0 e0Var) {
        Result.Companion companion = Result.INSTANCE;
        Throwable g0Var = e0Var.f445946g;
        if (g0Var == null) {
            g0Var = new g0("Channel was closed");
        }
        ((kotlinx.coroutines.r) this.f446001h).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(g0Var)));
    }

    @Override // zk5.w0
    public kotlinx.coroutines.internal.l0 y(kotlinx.coroutines.internal.q qVar) {
        if (((kotlinx.coroutines.r) this.f446001h).v(oh5.f0.f319900a, qVar != null ? qVar.f293167c : null, null) == null) {
            return null;
        }
        if (qVar != null) {
            qVar.d();
        }
        return kotlinx.coroutines.s.f293225a;
    }
}
