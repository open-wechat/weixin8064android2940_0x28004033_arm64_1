package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441563d;

    /* renamed from: e, reason: collision with root package name */
    public int f441564e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f441565f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, Continuation continuation) {
        super(2, continuation);
        this.f441565f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        i iVar = new i(this.f441565f, completion);
        iVar.f441563d = obj;
        return iVar;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((i) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        m4 m4Var;
        Object objA;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441564e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m4Var = (m4) this.f441563d;
            i0 i0Var = this.f441565f.f441612a;
            this.f441563d = m4Var;
            this.f441564e = 1;
            objA = i0Var.a(this);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            m4Var = (m4) this.f441563d;
            ResultKt.throwOnFailure(obj);
            objA = obj;
        }
        m4 m4Var2 = m4Var;
        w4 w4Var = (w4) objA;
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = Integer.MIN_VALUE;
        kotlinx.coroutines.q2 q2VarD = kotlinx.coroutines.l.d(m4Var2, null, null, new h(m4Var2, w4Var, f0Var, null), 3, null);
        kotlinx.coroutines.q2[] q2VarArr = {kotlinx.coroutines.l.d(m4Var2, null, null, new f(this, m4Var2, w4Var, q2VarD, f0Var, null), 3, null), q2VarD};
        this.f441563d = null;
        this.f441564e = 2;
        if (kotlinx.coroutines.h.d(q2VarArr, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
