package zx0;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.openim.ui.view.BaseDialogView;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class k implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseDialogView f447882d;

    public k(BaseDialogView baseDialogView, float f16, float f17) {
        this.f447882d = baseDialogView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        o.g(animation, "animation");
        this.f447882d.N = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        i15.a aVar;
        o.g(animation, "animation");
        BaseDialogView baseDialogView = this.f447882d;
        n nVar = baseDialogView.f68135q;
        if (nVar != null && (aVar = ((yx0.h) nVar).f440196a.f440199g) != null) {
            aVar.a();
        }
        baseDialogView.P = true;
        baseDialogView.N = false;
        View view = baseDialogView.f68131n;
        if (view != null) {
            view.getTranslationY();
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
        BaseDialogView baseDialogView = this.f447882d;
        n nVar = baseDialogView.f68135q;
        if (nVar != null) {
            int i16 = baseDialogView.f68137s;
            int i17 = baseDialogView.I;
            yx0.j jVar = ((yx0.h) nVar).f440196a;
            jVar.getClass();
            jVar.f440204o = i17;
            i15.a aVar = jVar.f440199g;
            if (aVar != null) {
                aVar.e();
            }
        }
    }
}
