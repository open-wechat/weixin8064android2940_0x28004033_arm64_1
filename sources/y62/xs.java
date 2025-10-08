package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class xs extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f432191d;

    /* renamed from: e */
    public final /* synthetic */ ys f432192e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs(ys ysVar, Continuation continuation) {
        super(2, continuation);
        this.f432192e = ysVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new xs(this.f432192e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((xs) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432191d;
        ys ysVar = this.f432192e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (((zd2.v0) ysVar.business(zd2.v0.class)).W4()) {
                boolean z16 = ((h62.n) ysVar.business(h62.n.class)).C3() != null;
                this.f432191d = 1;
                if (ys.N3(ysVar, "onViewMount_liveStarted", z16, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                throw new oh5.d();
            }
            ResultKt.throwOnFailure(obj);
        }
        kotlinx.coroutines.flow.h2 h2Var = ((h62.n) ysVar.business(h62.n.class)).f259288n;
        ws wsVar = new ws(ysVar);
        this.f432191d = 2;
        kotlinx.coroutines.flow.p2 p2Var = (kotlinx.coroutines.flow.p2) h2Var;
        p2Var.getClass();
        if (kotlinx.coroutines.flow.p2.k(p2Var, wsVar, this) == aVar) {
            return aVar;
        }
        throw new oh5.d();
    }
}
