package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xn extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f432184d;

    /* renamed from: e */
    public final /* synthetic */ zn f432185e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn(zn znVar, Continuation continuation) {
        super(2, continuation);
        this.f432185e = znVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new xn(this.f432185e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((xn) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432184d;
        zn znVar = this.f432185e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f432184d = 1;
            if (zn.N3(znVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        wn wnVar = new wn(znVar, null);
        this.f432184d = 2;
        if (kotlinx.coroutines.l.g(f3Var, wnVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
