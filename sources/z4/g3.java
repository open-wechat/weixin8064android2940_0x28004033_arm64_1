package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g3 extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f441521d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(di5.a aVar, Continuation continuation) {
        super(1, continuation);
        this.f441521d = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        return new g3(this.f441521d, completion);
    }

    @Override // di5.l
    public final Object invoke(Object obj) {
        return ((g3) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return this.f441521d.invoke();
    }
}
