package zg4;

import android.view.animation.Animation;
import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;

/* loaded from: classes10.dex */
public class n implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f444745a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GestureGuardLogicUI f444746b;

    public n(GestureGuardLogicUI gestureGuardLogicUI, c0 c0Var) {
        this.f444746b = gestureGuardLogicUI;
        this.f444745a = c0Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f444746b.f171281m.setAnimationListener(null);
        c0 c0Var = this.f444745a;
        if (c0Var != null) {
            c0Var.onDone();
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
