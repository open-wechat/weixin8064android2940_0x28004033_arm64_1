package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class o1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441668d;

    /* renamed from: e, reason: collision with root package name */
    public int f441669e;

    public o1(f4 f4Var, Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        o1 o1Var = new o1(null, completion);
        o1Var.f441668d = obj;
        return o1Var;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((o1) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.k kVar;
        d4 d4Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441669e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kVar = (kotlinx.coroutines.flow.k) this.f441668d;
            d4Var = null;
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            kVar = (kotlinx.coroutines.flow.k) this.f441668d;
            ResultKt.throwOnFailure(obj);
            d4Var = (d4) obj;
        }
        Boolean boolValueOf = Boolean.valueOf(d4Var == d4.LAUNCH_INITIAL_REFRESH);
        this.f441668d = null;
        this.f441669e = 2;
        if (kVar.emit(boolValueOf, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
