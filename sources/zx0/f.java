package zx0;

import android.animation.Animator;
import com.tencent.mm.openim.ui.view.BaseDialogView;
import kotlin.jvm.internal.o;
import rd5.t0;

/* loaded from: classes7.dex */
public final class f implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseDialogView f447876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f447877e;

    public f(BaseDialogView baseDialogView, int i16) {
        this.f447876d = baseDialogView;
        this.f447877e = i16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        o.g(animation, "animation");
        this.f447876d.N = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        BaseDialogView baseDialogView = this.f447876d;
        baseDialogView.N = false;
        n nVar = baseDialogView.f68135q;
        if (nVar != null) {
        }
        ((t0) t0.f344539d).B(new e(this.f447876d, this.f447877e));
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        o.g(animation, "animation");
        n nVar = this.f447876d.f68135q;
        if (nVar != null) {
        }
    }
}
