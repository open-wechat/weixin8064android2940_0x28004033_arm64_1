package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f441522d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m4 f441523e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w4 f441524f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f441525g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m4 m4Var, w4 w4Var, kotlin.jvm.internal.f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f441523e = m4Var;
        this.f441524f = w4Var;
        this.f441525g = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        return new h(this.f441523e, this.f441524f, this.f441525g, completion);
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441522d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.j jVarF = kotlinx.coroutines.flow.l.f(this.f441524f.f441804a);
            g gVar = new g(this);
            this.f441522d = 1;
            if (((kotlinx.coroutines.flow.e) jVarF).a(gVar, this) == aVar) {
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
