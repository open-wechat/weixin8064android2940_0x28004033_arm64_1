package z22;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class l0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f441202d;

    public l0(n0 n0Var) {
        this.f441202d = n0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        n0 n0Var = this.f441202d;
        View bgView = n0Var.getBgView();
        float fMax = Math.max(n0Var.getBgView().getAlpha(), it.getAnimatedFraction());
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(fMax));
        Collections.reverse(arrayList);
        ie0.a.d(bgView, arrayList.toArray(), "com/tencent/mm/plugin/finder/animation/GestureFrameLayout$onTouchCancel$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        bgView.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(bgView, "com/tencent/mm/plugin/finder/animation/GestureFrameLayout$onTouchCancel$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
