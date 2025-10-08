package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class y6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f432238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j7 f432239e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(j7 j7Var, Continuation continuation) {
        super(2, continuation);
        this.f432239e = j7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y6(this.f432239e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432238d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f432238d = 1;
            if (kotlinx.coroutines.j1.b(1200L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        j7.N3(this.f432239e, "curTaskInfo");
        return oh5.f0.f319900a;
    }
}
