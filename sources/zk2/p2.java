package zk2;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;

/* loaded from: classes12.dex */
public final class p2 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f445721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ us4.n f445722e;

    public p2(r2 r2Var, us4.n nVar) {
        this.f445721d = r2Var;
        this.f445722e = nVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        View childAt;
        r2 r2Var = this.f445721d;
        ViewGroup viewGroup = r2Var.f445764i;
        if (viewGroup != null && (childAt = viewGroup.getChildAt(0)) != null) {
            ViewGroup viewGroup2 = r2Var.f445764i;
            if (viewGroup2 != null) {
                viewGroup2.removeView(childAt);
            }
            ViewGroup viewGroup3 = r2Var.f445764i;
            if (viewGroup3 != null) {
                viewGroup3.addView(childAt);
            }
        }
        ScrollView scrollView = r2Var.f445760e;
        if (scrollView != null) {
            scrollView.setScrollY(0);
        }
        this.f445722e.a(oh5.f0.f319900a);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
