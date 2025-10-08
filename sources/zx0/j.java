package zx0;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.openim.ui.view.BaseDialogView;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class j implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseDialogView f447881d;

    public j(BaseDialogView baseDialogView) {
        this.f447881d = baseDialogView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        BaseDialogView baseDialogView = this.f447881d;
        View view = baseDialogView.f68131n;
        if (view == null) {
            o.o("dialogContainer");
            throw null;
        }
        baseDialogView.f68138t = view.getTranslationY();
        View view2 = baseDialogView.f68131n;
        if (view2 != null) {
            baseDialogView.g(view2.getTranslationY());
        } else {
            o.o("dialogContainer");
            throw null;
        }
    }
}
