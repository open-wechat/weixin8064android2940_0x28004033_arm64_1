package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class r2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f441737d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(v2 v2Var, Continuation continuation) {
        super(2, continuation);
        this.f441737d = v2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        return new r2(this.f441737d, completion);
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        r2 r2Var = (r2) create(obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f441737d.f441792e.f441843l.invoke();
        return oh5.f0.f319900a;
    }
}
