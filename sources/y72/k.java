package y72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f432742d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(long j16, Continuation continuation) {
        super(2, continuation);
        this.f432742d = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f432742d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k kVar = (k) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        kVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m.f432745a.e(this.f432742d);
        return f0.f319900a;
    }
}
