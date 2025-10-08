package yo;

import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.storage.v7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QueryImageData f437975d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(QueryImageData queryImageData, Continuation continuation) {
        super(2, continuation);
        this.f437975d = queryImageData;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f437975d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g0 g0Var = (g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v7.f183842a.k(this.f437975d, o.f438024b);
        return oh5.f0.f319900a;
    }
}
