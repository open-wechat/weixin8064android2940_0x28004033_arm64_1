package zk2;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView;
import com.tencent.mm.view.MMPAGView;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class v0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopHotSellView f445818d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f445819e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Continuation f445820f;

    public v0(FinderLiveShopHotSellView finderLiveShopHotSellView, kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        this.f445818d = finderLiveShopHotSellView;
        this.f445819e = c0Var;
        this.f445820f = continuation;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.c0 c0Var = this.f445819e;
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        Result.Companion companion = Result.INSTANCE;
        this.f445820f.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        md2.k4 k4Var = md2.k4.f304092a;
        StringBuilder sb6 = new StringBuilder("sellAnim alpha:");
        FinderLiveShopHotSellView finderLiveShopHotSellView = this.f445818d;
        MMPAGView mMPAGView = finderLiveShopHotSellView.f118864h;
        sb6.append(mMPAGView != null ? Float.valueOf(mMPAGView.getAlpha()) : null);
        sb6.append(",scaleX:");
        MMPAGView mMPAGView2 = finderLiveShopHotSellView.f118864h;
        sb6.append(mMPAGView2 != null ? Float.valueOf(mMPAGView2.getScaleX()) : null);
        sb6.append(",scaleY:");
        MMPAGView mMPAGView3 = finderLiveShopHotSellView.f118864h;
        sb6.append(mMPAGView3 != null ? Float.valueOf(mMPAGView3.getScaleY()) : null);
        k4Var.M2("FinderLiveShopHotSellView", sb6.toString());
        kotlin.jvm.internal.c0 c0Var = this.f445819e;
        if (c0Var.f292771d) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveShopHotSellView", "bgEnterAnimSet onAnimationEnd again!", null);
        } else {
            c0Var.f292771d = true;
            Result.Companion companion = Result.INSTANCE;
            this.f445820f.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        }
        ObjectAnimator bgEnterAlphaAnimator = finderLiveShopHotSellView.getBgEnterAlphaAnimator();
        if (bgEnterAlphaAnimator != null) {
            bgEnterAlphaAnimator.removeAllListeners();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
