package z22;

import android.animation.Animator;
import android.view.ViewPropertyAnimator;

/* loaded from: classes3.dex */
public final class a0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final ViewPropertyAnimator f441165d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f441166e;

    public a0(ViewPropertyAnimator animator, di5.l callback) {
        kotlin.jvm.internal.o.g(animator, "animator");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f441165d = animator;
        this.f441166e = callback;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f441166e.invoke(p06);
        this.f441165d.setListener(null);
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
