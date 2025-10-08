package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class t1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f441766d;

    /* renamed from: e */
    public int f441767e;

    /* renamed from: f */
    public final /* synthetic */ x1 f441768f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(x1 x1Var, Continuation continuation) {
        super(2, continuation);
        this.f441768f = x1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        t1 t1Var = new t1(this.f441768f, completion);
        t1Var.f441766d = obj;
        return t1Var;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((t1) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441767e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m4 m4Var = (m4) this.f441766d;
            x1 x1Var = this.f441768f;
            x1Var.getClass();
            kotlinx.coroutines.flow.j0 j0Var = new kotlinx.coroutines.flow.j0(new o1(null, null), x1Var.f441808a.f441462b);
            q1 q1Var = new q1(this, null, null);
            Object obj2 = s0.f441747a;
            kotlinx.coroutines.flow.j jVarA = l4.a(new r0(new kotlinx.coroutines.flow.w1(new kotlinx.coroutines.flow.l2(new p0(j0Var, null, q1Var, null))), new s1(null, this, null), null));
            r1 r1Var = new r1(m4Var);
            this.f441767e = 1;
            if (jVarA.a(r1Var, this) == aVar) {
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
