package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class i4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f441577d;

    /* renamed from: e */
    public final /* synthetic */ j4 f441578e;

    /* renamed from: f */
    public final /* synthetic */ zk5.w f441579f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(j4 j4Var, zk5.w wVar, Continuation continuation) {
        super(2, continuation);
        this.f441578e = j4Var;
        this.f441579f = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        return new i4(this.f441578e, this.f441579f, completion);
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((i4) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441577d;
        zk5.w wVar = this.f441579f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                h4 h4Var = new h4(this, null);
                this.f441577d = 1;
                if (kotlinx.coroutines.y0.f(h4Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            zk5.x0.a(wVar, null, 1, null);
        } catch (Throwable th6) {
            wVar.o(th6);
        }
        return oh5.f0.f319900a;
    }
}
