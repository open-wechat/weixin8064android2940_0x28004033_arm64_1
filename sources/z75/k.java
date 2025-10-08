package z75;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f442612d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f442613e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(s sVar, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f442612d = sVar;
        this.f442613e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f442612d, this.f442613e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k kVar = (k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        kVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f442612d.f442652n = true;
        rd4.a aVar2 = this.f442612d.f442648g;
        if (aVar2 != null) {
            aVar2.a();
        }
        this.f442612d.f442652n = false;
        this.f442612d.f();
        this.f442613e.invoke();
        return oh5.f0.f319900a;
    }
}
