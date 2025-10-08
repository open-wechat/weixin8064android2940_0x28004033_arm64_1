package yd1;

import android.animation.ValueAnimator;
import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ b f434854d;

    /* renamed from: e */
    public final /* synthetic */ int f434855e;

    /* renamed from: f */
    public final /* synthetic */ int f434856f;

    /* renamed from: g */
    public final /* synthetic */ long f434857g;

    /* renamed from: h */
    public final /* synthetic */ View f434858h;

    public a(b bVar, int i16, int i17, long j16, View view) {
        this.f434854d = bVar;
        this.f434855e = i16;
        this.f434856f = i17;
        this.f434857g = j16;
        this.f434858h = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator animation) {
        o.g(animation, "animation");
        this.f434854d.i(this.f434855e, this.f434856f, this.f434857g, animation);
        Object animatedValue = animation.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        this.f434854d.f434861d = ((Integer) animatedValue).intValue();
        View view = this.f434858h;
        if (view != null) {
            view.invalidate();
        }
    }
}
