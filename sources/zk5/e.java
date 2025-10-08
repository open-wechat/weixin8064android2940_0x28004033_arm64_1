package zk5;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.r1;

/* loaded from: classes12.dex */
public final class e extends s0 implements r1 {

    /* renamed from: g, reason: collision with root package name */
    public final k f445942g;

    /* renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.selects.h f445943h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.p f445944i;

    /* renamed from: m, reason: collision with root package name */
    public final int f445945m;

    public e(k kVar, kotlinx.coroutines.selects.h hVar, di5.p pVar, int i16) {
        this.f445942g = kVar;
        this.f445943h = hVar;
        this.f445944i = pVar;
        this.f445945m = i16;
    }

    @Override // kotlinx.coroutines.internal.t, kotlinx.coroutines.r1
    public void dispose() {
        if (q()) {
            this.f445942g.getClass();
        }
    }

    @Override // zk5.u0
    public void f(Object obj) {
        Object c0Var = this.f445945m == 1 ? new c0(obj) : obj;
        kotlinx.coroutines.selects.f fVar = (kotlinx.coroutines.selects.f) this.f445943h;
        fVar.getClass();
        di5.l lVarU = u(obj);
        try {
            Continuation continuationB = uh5.f.b(uh5.f.a(this.f445944i, c0Var, fVar));
            Result.Companion companion = Result.INSTANCE;
            kotlinx.coroutines.internal.i.a(continuationB, Result.m311constructorimpl(oh5.f0.f319900a), lVarU);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            fVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(th6)));
            throw th6;
        }
    }

    @Override // zk5.u0
    public kotlinx.coroutines.internal.l0 h(Object obj, kotlinx.coroutines.internal.q qVar) {
        return (kotlinx.coroutines.internal.l0) ((kotlinx.coroutines.selects.f) this.f445943h).C(qVar);
    }

    @Override // kotlinx.coroutines.internal.t
    public String toString() {
        return "ReceiveSelect@" + b1.a(this) + '[' + this.f445943h + ",receiveMode=" + this.f445945m + ']';
    }

    @Override // zk5.s0
    public di5.l u(Object obj) {
        di5.l lVar = this.f445942g.f445979d;
        if (lVar == null) {
            return null;
        }
        kotlinx.coroutines.selects.f fVar = (kotlinx.coroutines.selects.f) this.f445943h;
        fVar.getClass();
        return new kotlinx.coroutines.internal.c0(lVar, obj, fVar.getContext());
    }

    @Override // zk5.s0
    public void w(e0 e0Var) {
        kotlinx.coroutines.selects.f fVar = (kotlinx.coroutines.selects.f) this.f445943h;
        if (fVar.B()) {
            int i16 = this.f445945m;
            if (i16 == 0) {
                fVar.A(e0Var.A());
                return;
            }
            if (i16 != 1) {
                return;
            }
            di5.p pVar = this.f445944i;
            c0 c0Var = new c0(new a0(e0Var.f445946g));
            fVar.getClass();
            try {
                Continuation continuationB = uh5.f.b(uh5.f.a(pVar, c0Var, fVar));
                Result.Companion companion = Result.INSTANCE;
                kotlinx.coroutines.internal.i.a(continuationB, Result.m311constructorimpl(oh5.f0.f319900a), null);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                fVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(th6)));
                throw th6;
            }
        }
    }
}
