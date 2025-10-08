package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class k4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f441609d;

    /* renamed from: e */
    public int f441610e;

    /* renamed from: f */
    public final /* synthetic */ di5.p f441611f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f441611f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        k4 k4Var = new k4(this.f441611f, completion);
        k4Var.f441609d = obj;
        return k4Var;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((k4) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441610e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j4 j4Var = new j4(this, (kotlinx.coroutines.flow.k) this.f441609d, null);
            this.f441610e = 1;
            if (kotlinx.coroutines.y0.f(j4Var, this) == aVar) {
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
