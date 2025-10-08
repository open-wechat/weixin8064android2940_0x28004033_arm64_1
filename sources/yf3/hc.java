package yf3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import uh5.a;
import wq4.dp3;

/* loaded from: classes.dex */
public final class hc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f435624d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dp3 f435625e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc(di5.l lVar, dp3 dp3Var, Continuation continuation) {
        super(2, continuation);
        this.f435624d = lVar;
        this.f435625e = dp3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new hc(this.f435624d, this.f435625e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        hc hcVar = (hc) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        hcVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f435624d.invoke(this.f435625e);
        return oh5.f0.f319900a;
    }
}
