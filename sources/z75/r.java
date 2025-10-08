package z75;

import com.tencent.pigeon.voipmp.ILinkVoIPFlutterFeature;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f442638d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f442639e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f442640f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, boolean z16, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f442638d = sVar;
        this.f442639e = z16;
        this.f442640f = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f442638d, this.f442639e, this.f442640f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r rVar = (r) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        rVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ILinkVoIPFlutterFeature iLinkVoIPFlutterFeature = this.f442638d.f442651m;
        if (iLinkVoIPFlutterFeature != null) {
            iLinkVoIPFlutterFeature.onCameraStateChange(this.f442639e, this.f442640f, q.f442636d);
        }
        return oh5.f0.f319900a;
    }
}
