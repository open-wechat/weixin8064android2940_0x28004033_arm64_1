package yc1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class d extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f433702d;

    public d(e eVar) {
        this.f433702d = eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        e eVar = this.f433702d;
        ViewGroup viewGroup = eVar.f433706f;
        if (viewGroup != null) {
            viewGroup.setTag(Boolean.FALSE);
        }
        ViewGroup viewGroup2 = eVar.f433706f;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(8);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        o.g(animation, "animation");
        ViewGroup viewGroup = this.f433702d.f433706f;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setTag(Boolean.TRUE);
    }
}
