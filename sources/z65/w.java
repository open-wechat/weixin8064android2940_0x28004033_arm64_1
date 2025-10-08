package z65;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class w extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f442229d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(n0 n0Var, Continuation continuation) {
        super(3, continuation);
        this.f442229d = n0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        w wVar = new w(this.f442229d, (Continuation) obj3);
        oh5.f0 f0Var = oh5.f0.f319900a;
        wVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("MicroMsg.ImageQueryViewModel", "applyNormalReq on completion: " + Thread.currentThread().getName(), null);
        ah0.v.V(new v(this.f442229d));
        return oh5.f0.f319900a;
    }
}
