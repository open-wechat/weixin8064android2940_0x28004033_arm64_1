package zd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g6 f443889d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(g6 g6Var, Continuation continuation) {
        super(2, continuation);
        this.f443889d = g6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k6(this.f443889d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k6 k6Var = (k6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f443889d.f443806b.invoke();
        return oh5.f0.f319900a;
    }
}
