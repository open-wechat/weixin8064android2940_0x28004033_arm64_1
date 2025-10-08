package zk2;

import android.animation.Animator;

/* loaded from: classes3.dex */
public final class p3 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f445723d;

    public p3(s3 s3Var) {
        this.f445723d = s3Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        s3 s3Var = this.f445723d;
        s3Var.f445779c.setPivotX(r0.getLayoutParams().width);
        s3Var.f445779c.setPivotY(0.0f);
    }
}
