package z41;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.c1;

/* loaded from: classes8.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ c f441871d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, Continuation continuation) {
        super(2, continuation);
        this.f441871d = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f441871d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws n {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            c cVar = this.f441871d;
            return c1.h(new oh5.l("data", cVar.b(cVar.f441874d.doFinal())));
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrand.JsApiOperateCryptoCipher", e16, "doFinal fail", new Object[0]);
            throw new n(f51.f.f225949d, "fail:doFinal fail");
        }
    }
}
