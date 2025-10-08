package zp0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f446578d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f446579e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(v0 v0Var, Continuation continuation) {
        super(2, continuation);
        this.f446579e = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g1(this.f446579e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f446578d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = this.f446579e.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f446578d = 1;
            if (y8.k4(y8VarG3, false, this, 1, null) == aVar) {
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
