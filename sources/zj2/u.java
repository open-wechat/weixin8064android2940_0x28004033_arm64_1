package zj2;

import android.os.Bundle;
import android.view.animation.Animation;
import d72.c0;
import zd2.v0;

/* loaded from: classes3.dex */
public final class u implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ x f445270a;

    public u(x xVar) {
        this.f445270a = xVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        x xVar = this.f445270a;
        c0 c0Var = xVar.f445273m;
        if (c0Var != null) {
            c0Var.c(8);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", false);
        ((v0) xVar.business(v0.class)).D1 = false;
        xVar.L3(aj0.b.S2, bundle);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
