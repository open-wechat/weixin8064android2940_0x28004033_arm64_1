package z65;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b0 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f442104d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(n0 n0Var, Continuation continuation) {
        super(3, continuation);
        this.f442104d = n0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        b0 b0Var = new b0(this.f442104d, (Continuation) obj3);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("MicroMsg.ImageQueryViewModel", "applyPersonReq on completion: " + Thread.currentThread().getName(), null);
        ah0.v.V(new a0(this.f442104d));
        return oh5.f0.f319900a;
    }
}
