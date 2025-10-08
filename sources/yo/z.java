package yo;

import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.storage.v7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QueryImageData f438111d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(QueryImageData queryImageData, Continuation continuation) {
        super(2, continuation);
        this.f438111d = queryImageData;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f438111d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z zVar = (z) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        zVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v7 v7Var = v7.f183842a;
        QueryImageData image = this.f438111d;
        kotlin.jvm.internal.o.f(image, "$image");
        v7Var.j(image, o.f438024b);
        return oh5.f0.f319900a;
    }
}
