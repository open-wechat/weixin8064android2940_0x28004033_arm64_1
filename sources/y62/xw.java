package y62;

import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class xw extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f432200d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gx f432201e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xw(kotlinx.coroutines.q qVar, gx gxVar, Continuation continuation) {
        super(2, continuation);
        this.f432200d = qVar;
        this.f432201e = gxVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new xw(this.f432200d, this.f432201e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        xw xwVar = (xw) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        xwVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        us4.n nVar = new us4.n(this.f432200d);
        gx gxVar = this.f432201e;
        MMPAGView mMPAGViewP3 = gxVar.P3();
        if (mMPAGViewP3 != null) {
            mMPAGViewP3.setComposition(gxVar.f430782q);
            mMPAGViewP3.d();
            mMPAGViewP3.setRepeatCount(1);
            mMPAGViewP3.setProgress(0.0d);
            mMPAGViewP3.g();
            mMPAGViewP3.a(new ww(mMPAGViewP3, gxVar, nVar));
        }
        return oh5.f0.f319900a;
    }
}
