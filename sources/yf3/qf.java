package yf3;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;

/* loaded from: classes7.dex */
public class qf implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f435881d;

    public qf(SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3, TextView textView) {
        this.f435881d = textView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f435881d.setTextColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
