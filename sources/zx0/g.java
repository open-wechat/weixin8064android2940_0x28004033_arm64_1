package zx0;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.openim.ui.view.BaseDialogView;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseDialogView f447878d;

    public g(BaseDialogView baseDialogView) {
        this.f447878d = baseDialogView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator animation) {
        o.g(animation, "animation");
        BaseDialogView baseDialogView = this.f447878d;
        View view = baseDialogView.f68131n;
        if (view != null) {
            baseDialogView.g(view.getTranslationY());
        } else {
            o.o("dialogContainer");
            throw null;
        }
    }
}
