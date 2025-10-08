package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class v2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f441791d;

    /* renamed from: e */
    public final /* synthetic */ y2 f441792e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(y2 y2Var, Continuation continuation) {
        super(2, continuation);
        this.f441792e = y2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        return new v2(this.f441792e, completion);
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((v2) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441791d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            u2 u2Var = new u2(this.f441792e.f441832a, this);
            r2 r2Var = new r2(this, null);
            this.f441791d = 1;
            if (kotlinx.coroutines.flow.l.e(u2Var, r2Var, this) == aVar) {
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
