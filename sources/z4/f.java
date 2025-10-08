package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f441475d;

    /* renamed from: e */
    public final /* synthetic */ i f441476e;

    /* renamed from: f */
    public final /* synthetic */ m4 f441477f;

    /* renamed from: g */
    public final /* synthetic */ w4 f441478g;

    /* renamed from: h */
    public final /* synthetic */ kotlinx.coroutines.q2 f441479h;

    /* renamed from: i */
    public final /* synthetic */ kotlin.jvm.internal.f0 f441480i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, m4 m4Var, w4 w4Var, kotlinx.coroutines.q2 q2Var, kotlin.jvm.internal.f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f441476e = iVar;
        this.f441477f = m4Var;
        this.f441478g = w4Var;
        this.f441479h = q2Var;
        this.f441480i = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        return new f(this.f441476e, this.f441477f, this.f441478g, this.f441479h, this.f441480i, completion);
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441475d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.h0 h0Var = new kotlinx.coroutines.flow.h0(new kotlinx.coroutines.flow.m0(this.f441476e.f441565f.f441614c.f1100b, new b(null)), new c(this, null));
            e eVar = new e(this);
            this.f441475d = 1;
            if (h0Var.a(eVar, this) == aVar) {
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
