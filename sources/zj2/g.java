package zj2;

import android.animation.Animator;

/* loaded from: classes3.dex */
public final class g implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f445234d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f445235e;

    public g(h hVar) {
        this.f445235e = hVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f445234d = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        boolean z16 = this.f445234d;
        h hVar = this.f445235e;
        if (z16) {
            String str = hVar.f445236m;
        } else {
            animation.start();
            String str2 = hVar.f445236m;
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
