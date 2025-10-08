package zx0;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.openim.ui.view.BaseDialogView;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class d implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseDialogView f447872d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f447873e;

    public d(BaseDialogView baseDialogView, boolean z16) {
        this.f447872d = baseDialogView;
        this.f447873e = z16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        boolean z16 = this.f447873e;
        BaseDialogView baseDialogView = this.f447872d;
        baseDialogView.M = z16;
        View view = baseDialogView.f68131n;
        if (view != null) {
            baseDialogView.f68138t = view.getTranslationY();
        } else {
            o.o("dialogContainer");
            throw null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        o.g(animation, "animation");
    }
}
