package yc1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class c extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f433701d;

    public c(e eVar) {
        this.f433701d = eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        ViewGroup viewGroup = this.f433701d.f433706f;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setTag(Boolean.FALSE);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        o.g(animation, "animation");
        ViewGroup viewGroup = this.f433701d.f433706f;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setTag(Boolean.TRUE);
    }
}
