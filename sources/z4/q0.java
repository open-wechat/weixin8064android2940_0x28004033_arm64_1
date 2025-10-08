package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f441700d;

    /* renamed from: e */
    public int f441701e;

    /* renamed from: f */
    public final /* synthetic */ r0 f441702f;

    /* renamed from: g */
    public final /* synthetic */ z f441703g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(r0 r0Var, z zVar, Continuation continuation) {
        super(2, continuation);
        this.f441702f = r0Var;
        this.f441703g = zVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        q0 q0Var = new q0(this.f441702f, this.f441703g, completion);
        q0Var.f441700d = obj;
        return q0Var;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((q0) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441701e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.f441700d;
            di5.q qVar = this.f441702f.f441735g;
            this.f441701e = 1;
            if (qVar.invoke(this.f441703g, obj2, this) == aVar) {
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
