package zk2;

import android.animation.Animator;

/* loaded from: classes3.dex */
public final class o3 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f445709d;

    public o3(s3 s3Var) {
        this.f445709d = s3Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        s3 s3Var = this.f445709d;
        float f16 = 2;
        s3Var.f445779c.setPivotX(r0.getLayoutParams().width / f16);
        s3Var.f445779c.setPivotY(r4.getLayoutParams().height / f16);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
