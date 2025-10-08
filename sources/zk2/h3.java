package zk2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f445544d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m3 f445545e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qd2.k0 f445546f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(m3 m3Var, qd2.k0 k0Var, Continuation continuation) {
        super(2, continuation);
        this.f445545e = m3Var;
        this.f445546f = k0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h3 h3Var = new h3(this.f445545e, this.f445546f, continuation);
        h3Var.f445544d = obj;
        return h3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h3 h3Var = (h3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f445544d;
        m3 m3Var = this.f445545e;
        kotlinx.coroutines.q2 job = m3Var.getJob();
        if (job != null) {
            kotlinx.coroutines.o2.a(job, null, 1, null);
        }
        m3Var.setJob(kotlinx.coroutines.l.d(x0Var, null, null, new g3(m3Var, this.f445546f, null), 3, null));
        return oh5.f0.f319900a;
    }
}
