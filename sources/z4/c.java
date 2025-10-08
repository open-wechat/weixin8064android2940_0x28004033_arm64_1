package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class c extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f441421d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, Continuation continuation) {
        super(3, continuation);
        this.f441421d = fVar;
    }

    @Override // di5.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        kotlinx.coroutines.flow.k create = (kotlinx.coroutines.flow.k) obj;
        Continuation continuation = (Continuation) obj3;
        kotlin.jvm.internal.o.g(create, "$this$create");
        kotlin.jvm.internal.o.g(continuation, "continuation");
        c cVar = new c(this.f441421d, continuation);
        oh5.f0 f0Var = oh5.f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        zk5.x0.a(this.f441421d.f441478g.f441804a, null, 1, null);
        return oh5.f0.f319900a;
    }
}
