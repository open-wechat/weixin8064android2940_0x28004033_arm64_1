package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f441628d;

    /* renamed from: e */
    public int f441629e;

    /* renamed from: f */
    public final /* synthetic */ kotlinx.coroutines.flow.j f441630f;

    /* renamed from: g */
    public final /* synthetic */ di5.q f441631g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(kotlinx.coroutines.flow.j jVar, di5.q qVar, Continuation continuation) {
        super(2, continuation);
        this.f441630f = jVar;
        this.f441631g = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        m0 m0Var = new m0(this.f441630f, this.f441631g, completion);
        m0Var.f441628d = obj;
        return m0Var;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((m0) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441629e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.k kVar = (kotlinx.coroutines.flow.k) this.f441628d;
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            h0Var.f292782d = s0.f441747a;
            l0 l0Var = new l0(this, kVar, h0Var);
            this.f441629e = 1;
            if (this.f441630f.a(l0Var, this) == aVar) {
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
