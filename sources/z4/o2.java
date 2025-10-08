package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class o2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f441670d;

    /* renamed from: e */
    public int f441671e;

    /* renamed from: f */
    public final /* synthetic */ p2 f441672f;

    /* renamed from: g */
    public final /* synthetic */ zk5.w f441673g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(p2 p2Var, zk5.w wVar, Continuation continuation) {
        super(2, continuation);
        this.f441672f = p2Var;
        this.f441673g = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        o2 o2Var = new o2(this.f441672f, this.f441673g, completion);
        o2Var.f441670d = obj;
        return o2Var;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((o2) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441671e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f441670d;
            kotlinx.coroutines.flow.j jVarF = kotlinx.coroutines.flow.l.f(this.f441673g);
            n2 n2Var = new n2(this, x0Var);
            this.f441671e = 1;
            if (((kotlinx.coroutines.flow.e) jVarF).a(n2Var, this) == aVar) {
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
