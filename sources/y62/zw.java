package y62;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class zw extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gx f432381d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw(gx gxVar, Continuation continuation) {
        super(2, continuation);
        this.f432381d = gxVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zw(this.f432381d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        zw zwVar = (zw) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        zwVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        gx gxVar = this.f432381d;
        com.tencent.mm.sdk.platformtools.m2.j(gxVar.f430778m, "notify show, animView = " + gxVar.P3(), null);
        ViewGroup viewGroup = (ViewGroup) gxVar.F3(R.id.rp7);
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        MMPAGView mMPAGViewP3 = gxVar.P3();
        if (mMPAGViewP3 != null) {
            mMPAGViewP3.setComposition(gxVar.f430781p);
            mMPAGViewP3.d();
            mMPAGViewP3.setRepeatCount(1);
            mMPAGViewP3.setProgress(0.0d);
            mMPAGViewP3.a(new yw(gxVar));
            mMPAGViewP3.g();
        }
        return oh5.f0.f319900a;
    }
}
