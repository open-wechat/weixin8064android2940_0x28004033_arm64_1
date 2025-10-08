package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441407d;

    public b(Continuation continuation) {
        super(3, continuation);
    }

    @Override // di5.q
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        kotlinx.coroutines.flow.k create = (kotlinx.coroutines.flow.k) obj;
        Throwable throwable = (Throwable) obj2;
        Continuation continuation = (Continuation) obj3;
        kotlin.jvm.internal.o.g(create, "$this$create");
        kotlin.jvm.internal.o.g(throwable, "throwable");
        kotlin.jvm.internal.o.g(continuation, "continuation");
        b bVar = new b(continuation);
        bVar.f441407d = throwable;
        oh5.f0 f0Var = oh5.f0.f319900a;
        bVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Throwable th6 = (Throwable) this.f441407d;
        if (th6 instanceof zk5.g0) {
            return oh5.f0.f319900a;
        }
        throw th6;
    }
}
