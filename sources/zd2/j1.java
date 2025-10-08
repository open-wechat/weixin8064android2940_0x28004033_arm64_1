package zd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f443852d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f443853e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(l1 l1Var, Continuation continuation) {
        super(2, continuation);
        this.f443853e = l1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j1(this.f443853e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((j1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f443852d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l1 l1Var = this.f443853e;
            kotlinx.coroutines.flow.i2 i2Var = ((z0) l1Var.business(z0.class)).f444366m;
            i1 i1Var = new i1(l1Var);
            this.f443852d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(i1Var, this) == aVar) {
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
