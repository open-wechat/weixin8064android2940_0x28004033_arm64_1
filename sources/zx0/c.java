package zx0;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.openim.ui.view.BaseDialogView;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseDialogView f447871d;

    public c(BaseDialogView baseDialogView) {
        this.f447871d = baseDialogView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        int i16 = BaseDialogView.f68122l1;
        BaseDialogView baseDialogView = this.f447871d;
        View view = baseDialogView.f68131n;
        if (view == null) {
            o.o("dialogContainer");
            throw null;
        }
        view.setTranslationY(fFloatValue);
        baseDialogView.g(fFloatValue);
    }
}
