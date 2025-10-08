package yj4;

import android.view.animation.Animation;
import y45.h0;

/* loaded from: classes8.dex */
public class a extends h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f437392a;

    public a(b bVar) {
        this.f437392a = bVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f437392a.setVisibility(8);
    }
}
