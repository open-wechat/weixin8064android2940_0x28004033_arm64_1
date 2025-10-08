package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class zg extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f432346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ th f432347e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg(m82.h hVar, Continuation continuation, th thVar) {
        super(2, continuation);
        this.f432346d = hVar;
        this.f432347e = thVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zg(this.f432346d, continuation, this.f432347e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        zg zgVar = (zg) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        zgVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f432346d).f303333b;
        th thVar = this.f432347e;
        zs4.b.g(new yg(thVar));
        ch0.j jVar = aVar2.f303331a;
        if (jVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(thVar.f431791m, "FinderLiveSwitchGiftSkinReq errCode = " + jVar.f23798f + ", errType = " + jVar.f23797e, null);
        }
        return oh5.f0.f319900a;
    }
}
