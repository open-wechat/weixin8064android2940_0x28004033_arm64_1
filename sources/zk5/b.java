package zk5;

import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.b1;

/* loaded from: classes12.dex */
public class b extends s0 {

    /* renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.q f445935g;

    /* renamed from: h, reason: collision with root package name */
    public final int f445936h;

    public b(kotlinx.coroutines.q qVar, int i16) {
        this.f445935g = qVar;
        this.f445936h = i16;
    }

    @Override // zk5.u0
    public void f(Object obj) {
        kotlinx.coroutines.r rVar = (kotlinx.coroutines.r) this.f445935g;
        rVar.g(rVar.resumeMode);
    }

    @Override // zk5.u0
    public kotlinx.coroutines.internal.l0 h(Object obj, kotlinx.coroutines.internal.q qVar) {
        if (((kotlinx.coroutines.r) this.f445935g).v(this.f445936h == 1 ? new c0(obj) : obj, qVar != null ? qVar.f293167c : null, u(obj)) == null) {
            return null;
        }
        if (qVar != null) {
            qVar.d();
        }
        return kotlinx.coroutines.s.f293225a;
    }

    @Override // kotlinx.coroutines.internal.t
    public String toString() {
        return "ReceiveElement@" + b1.a(this) + "[receiveMode=" + this.f445936h + ']';
    }

    @Override // zk5.s0
    public void w(e0 e0Var) {
        int i16 = this.f445936h;
        kotlinx.coroutines.q qVar = this.f445935g;
        if (i16 == 1) {
            qVar.resumeWith(Result.m311constructorimpl(new c0(new a0(e0Var.f445946g))));
        } else {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(e0Var.A())));
        }
    }
}
