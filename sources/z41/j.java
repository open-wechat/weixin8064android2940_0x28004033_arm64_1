package z41;

import com.tencent.mm.sdk.platformtools.m2;
import java.security.SignatureException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.c1;

/* loaded from: classes8.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ l f441885d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, Continuation continuation) {
        super(2, continuation);
        this.f441885d = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f441885d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws n {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            l lVar = this.f441885d;
            return c1.h(new oh5.l("data", Boolean.valueOf(lVar.f441888d.verify(zc1.h.a(lVar.f441889e)))));
        } catch (SignatureException e16) {
            m2.n("MicroMsg.AppBrand.JsApiOperateCryptoVerify", e16, "verify fail", new Object[0]);
            throw new n(f51.f.f225949d, "fail:verify");
        }
    }
}
