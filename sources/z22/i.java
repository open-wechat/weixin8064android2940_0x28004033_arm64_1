package z22;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class i implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f441189d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f441190e;

    public i(n0 n0Var, float f16) {
        this.f441189d = n0Var;
        this.f441190e = f16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        View bgView = this.f441189d.getBgView();
        float fMin = Math.min(this.f441190e, 1.0f - it.getAnimatedFraction());
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(fMin));
        Collections.reverse(arrayList);
        ie0.a.d(bgView, arrayList.toArray(), "com/tencent/mm/plugin/finder/animation/ActivityToggleAnimator$exitAnimation$1$3", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        bgView.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(bgView, "com/tencent/mm/plugin/finder/animation/ActivityToggleAnimator$exitAnimation$1$3", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
