package ye2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o0 extends vh5.l implements di5.p {
    public o0(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o0(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new o0((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean zSa = ((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).sa();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (zSa) {
            return f0Var;
        }
        ((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).ya();
        return f0Var;
    }
}
