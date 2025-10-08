package yl3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y3;
import oh5.f0;

/* loaded from: classes9.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f437690d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f437691e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vl3.g f437692f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(vl3.g gVar, Continuation continuation) {
        super(2, continuation);
        this.f437692f = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o oVar = new o(this.f437692f, continuation);
        oVar.f437691e = obj;
        return oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((kotlinx.coroutines.flow.k) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.k kVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f437690d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kVar = (kotlinx.coroutines.flow.k) this.f437691e;
            n nVar = new n(this.f437692f, null);
            this.f437691e = kVar;
            this.f437690d = 1;
            obj = y3.c(5000L, nVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            kVar = (kotlinx.coroutines.flow.k) this.f437691e;
            ResultKt.throwOnFailure(obj);
        }
        this.f437691e = null;
        this.f437690d = 2;
        if (kVar.emit(obj, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
