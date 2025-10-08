package zz1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f448366d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f448367e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f448368f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(a0 a0Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f448367e = a0Var;
        this.f448368f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f448367e, this.f448368f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f448366d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f448366d = 1;
            if (this.f448367e.O3(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f448368f.invoke();
        return f0.f319900a;
    }
}
