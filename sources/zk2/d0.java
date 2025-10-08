package zk2;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopCountDownAnimView;

/* loaded from: classes3.dex */
public final class d0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShopCountDownAnimView f445459d;

    public d0(FinderLiveShopCountDownAnimView finderLiveShopCountDownAnimView) {
        this.f445459d = finderLiveShopCountDownAnimView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this.f445459d.setTranslationX(((Float) animatedValue).floatValue());
    }
}
