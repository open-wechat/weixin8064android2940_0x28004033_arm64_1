package yf3;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* loaded from: classes3.dex */
public final class ub implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup.LayoutParams f435991d;

    /* renamed from: e */
    public final /* synthetic */ wb f435992e;

    public ub(ViewGroup.LayoutParams layoutParams, wb wbVar) {
        this.f435991d = layoutParams;
        this.f435992e = wbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = this.f435991d;
        layoutParams.height = iIntValue;
        ((LinearLayout) ((oh5.n) this.f435992e.f436053d).getValue()).setLayoutParams(layoutParams);
    }
}
