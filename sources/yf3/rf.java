package yf3;

import android.animation.Animator;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;

/* loaded from: classes7.dex */
public class rf implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f435911d;

    public rf(SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3, Runnable runnable) {
        this.f435911d = runnable;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        Runnable runnable = this.f435911d;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
