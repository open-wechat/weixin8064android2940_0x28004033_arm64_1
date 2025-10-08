package y62;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class xq extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f432188d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f432189e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq(er erVar, ViewGroup viewGroup, Continuation continuation) {
        super(2, continuation);
        this.f432188d = erVar;
        this.f432189e = viewGroup;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new xq(this.f432188d, this.f432189e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        xq xqVar = (xq) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        xqVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Context context;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        er erVar = this.f432188d;
        ConstraintLayout constraintLayout = erVar.E;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ViewGroup viewGroup = erVar.f430556J;
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            int i16 = context.getResources().getDisplayMetrics().widthPixels;
            float fB = is4.a.b(context, 414);
            float f16 = i16;
            float f17 = (fB <= f16 || fB <= 0.0f || f16 <= 0.0f) ? 1.0f : f16 / fB;
            String str = er.V;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "scale " + f17 + ", " + i16 + ", " + fB, null);
            ValueAnimator duration = ValueAnimator.ofFloat(0.5f, f17).setDuration(300L);
            duration.addUpdateListener(new wq(this.f432189e));
            erVar.Q = duration;
            duration.setInterpolator(new OvershootInterpolator());
            ValueAnimator valueAnimator = erVar.Q;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
        }
        return oh5.f0.f319900a;
    }
}
