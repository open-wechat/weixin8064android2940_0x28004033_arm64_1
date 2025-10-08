package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class xk extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f432174d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fl f432175e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f432176f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk(fl flVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f432175e = flVar;
        this.f432176f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new xk(this.f432175e, this.f432176f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((xk) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432174d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j72.v0 v0Var = this.f432175e.f430649p;
            if (v0Var != null) {
                this.f432174d = 1;
                if (v0Var.i(this.f432176f, false, true, this) == aVar) {
                    return aVar;
                }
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
