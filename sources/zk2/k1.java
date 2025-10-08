package zk2;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class k1 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopHotSellView f445609d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f445610e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Continuation f445611f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f445612g;

    public k1(FinderLiveShopHotSellView finderLiveShopHotSellView, kotlin.jvm.internal.c0 c0Var, Continuation continuation, String str) {
        this.f445609d = finderLiveShopHotSellView;
        this.f445610e = c0Var;
        this.f445611f = continuation;
        this.f445612g = str;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        kotlin.jvm.internal.c0 c0Var = this.f445610e;
        if (c0Var.f292771d) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveShopHotSellView", this.f445612g + " startSellNumAnim onAnimationCancel again!", null);
            return;
        }
        c0Var.f292771d = true;
        Result.Companion companion = Result.INSTANCE;
        this.f445611f.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        FinderLiveShopHotSellView finderLiveShopHotSellView = this.f445609d;
        ObjectAnimator sellNumAlpha1 = finderLiveShopHotSellView.getSellNumAlpha1();
        Object target = sellNumAlpha1 != null ? sellNumAlpha1.getTarget() : null;
        View view = target instanceof View ? (View) target : null;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShopHotSellView$startSellNumAnim$2$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShopHotSellView$startSellNumAnim$2$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        ObjectAnimator sellNumScalex1 = finderLiveShopHotSellView.getSellNumScalex1();
        Object target2 = sellNumScalex1 != null ? sellNumScalex1.getTarget() : null;
        View view2 = target2 instanceof View ? (View) target2 : null;
        if (view2 != null) {
            view2.setScaleX(1.0f);
        }
        ObjectAnimator sellNumScaley1 = finderLiveShopHotSellView.getSellNumScaley1();
        Object target3 = sellNumScaley1 != null ? sellNumScaley1.getTarget() : null;
        View view3 = target3 instanceof View ? (View) target3 : null;
        if (view3 != null) {
            view3.setScaleY(1.0f);
        }
        kotlin.jvm.internal.c0 c0Var = this.f445610e;
        if (c0Var.f292771d) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveShopHotSellView", this.f445612g + " startSellNumAnim onAnimationEnd again!", null);
        } else {
            c0Var.f292771d = true;
            Result.Companion companion = Result.INSTANCE;
            this.f445611f.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        }
        ObjectAnimator sellNumAlpha12 = finderLiveShopHotSellView.getSellNumAlpha1();
        if (sellNumAlpha12 != null) {
            sellNumAlpha12.removeAllListeners();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }
}
