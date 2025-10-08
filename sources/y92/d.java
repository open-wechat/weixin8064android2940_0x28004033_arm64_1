package y92;

import com.tencent.mm.storage.y2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import x52.nl;

/* loaded from: classes.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f432987d;

    /* renamed from: e */
    public final /* synthetic */ g f432988e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(m82.h hVar, Continuation continuation, g gVar) {
        super(2, continuation);
        this.f432987d = hVar;
        this.f432988e = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f432987d, continuation, this.f432988e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePayMicLisence", "saveLicenseState success: 1", null);
        nl nlVar = nl.f420402a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveConfig", "set LIVE_PAY_MIC_LICENSE value:1", null);
        rg0.j1.u().d().x(y2.USERINFO_LIVE_KNOW_LICENSE_PAY_MIC_INT_SYNC, 1);
        g gVar = this.f432988e;
        gVar.a();
        gVar.f433020h.invoke();
        return oh5.f0.f319900a;
    }
}
