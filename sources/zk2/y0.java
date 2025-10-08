package zk2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class y0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f445871d;

    public y0(MMPAGView mMPAGView) {
        this.f445871d = mMPAGView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShopHotSellView", "sellAnim dismiss anim onAnimationEnd!", null);
        MMPAGView mMPAGView = this.f445871d;
        mMPAGView.setVisibility(8);
        mMPAGView.animate().setListener(null);
        mMPAGView.n();
    }
}
