package yq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q2 extends vh5.l implements di5.p {
    public q2(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q2(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q2 q2Var = new q2((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return oh5.f0.f319900a;
    }
}
