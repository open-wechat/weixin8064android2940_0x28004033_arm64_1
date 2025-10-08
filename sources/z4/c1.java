package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f441423d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(d1 d1Var, Continuation continuation) {
        super(3, continuation);
        this.f441423d = d1Var;
    }

    @Override // di5.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        kotlinx.coroutines.flow.k create = (kotlinx.coroutines.flow.k) obj;
        Continuation continuation = (Continuation) obj3;
        kotlin.jvm.internal.o.g(create, "$this$create");
        kotlin.jvm.internal.o.g(continuation, "continuation");
        c1 c1Var = new c1(this.f441423d, continuation);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f441423d.getClass();
        return oh5.f0.f319900a;
    }
}
