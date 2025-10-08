package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f441619d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p2 f441620e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zk5.w f441621f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(p2 p2Var, zk5.w wVar, Continuation continuation) {
        super(2, continuation);
        this.f441620e = p2Var;
        this.f441621f = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        return new l2(this.f441620e, this.f441621f, completion);
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((l2) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441619d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.j jVar = this.f441620e.f441691h.f441842k;
            k2 k2Var = new k2(this);
            this.f441619d = 1;
            if (jVar.a(k2Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
