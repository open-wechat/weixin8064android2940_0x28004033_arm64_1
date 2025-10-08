package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441825d;

    /* renamed from: e, reason: collision with root package name */
    public int f441826e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q2 f441827f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f441828g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(kotlinx.coroutines.q2 q2Var, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f441827f = q2Var;
        this.f441828g = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        y yVar = new y(this.f441827f, this.f441828g, completion);
        yVar.f441825d = obj;
        return yVar;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((y) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441826e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m4 m4Var = (m4) this.f441825d;
            ((kotlinx.coroutines.b3) this.f441827f).N(new x(m4Var));
            this.f441826e = 1;
            if (this.f441828g.invoke(m4Var, this) == aVar) {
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
