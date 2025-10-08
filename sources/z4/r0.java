package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441732d;

    /* renamed from: e, reason: collision with root package name */
    public int f441733e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f441734f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.q f441735g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(kotlinx.coroutines.flow.j jVar, di5.q qVar, Continuation continuation) {
        super(2, continuation);
        this.f441734f = jVar;
        this.f441735g = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        r0 r0Var = new r0(this.f441734f, this.f441735g, completion);
        r0Var.f441732d = obj;
        return r0Var;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((r0) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441733e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q0 q0Var = new q0(this, new z((m4) this.f441732d), null);
            this.f441733e = 1;
            if (kotlinx.coroutines.flow.l.e(this.f441734f, q0Var, this) == aVar) {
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
