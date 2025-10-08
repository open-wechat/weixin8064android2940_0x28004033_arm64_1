package z75;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f442584d;

    /* renamed from: e */
    public final /* synthetic */ d0 f442585e;

    /* renamed from: f */
    public final /* synthetic */ String f442586f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f442585e = d0Var;
        this.f442586f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f442585e, this.f442586f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f442584d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f442584d = 1;
            if (d0.aa(this.f442585e, this.f442586f, this) == aVar) {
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
