package zd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f443764d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f443765e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(l1 l1Var, Continuation continuation) {
        super(2, continuation);
        this.f443765e = l1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f1(this.f443765e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((f1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f443764d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l1 l1Var = this.f443765e;
            kotlinx.coroutines.flow.i2 i2Var = ((z0) l1Var.business(z0.class)).f444362f;
            e1 e1Var = new e1(l1Var);
            this.f443764d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(e1Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
