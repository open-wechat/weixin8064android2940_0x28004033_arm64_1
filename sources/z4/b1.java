package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f441411d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(d1 d1Var, Continuation continuation) {
        super(2, continuation);
        this.f441411d = d1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        return new b1(this.f441411d, completion);
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        b1 b1Var = (b1) create(obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f441411d.getClass();
        return oh5.f0.f319900a;
    }
}
