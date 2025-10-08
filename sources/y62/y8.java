package y62;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class y8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f432243d;

    /* renamed from: e */
    public final /* synthetic */ int f432244e;

    /* renamed from: f */
    public final /* synthetic */ b9 f432245f;

    /* renamed from: g */
    public final /* synthetic */ boolean f432246g;

    /* renamed from: h */
    public final /* synthetic */ di5.a f432247h;

    public y8(int i16, int i17, b9 b9Var, boolean z16, di5.a aVar) {
        this.f432243d = i16;
        this.f432244e = i17;
        this.f432245f = b9Var;
        this.f432246g = z16;
        this.f432247h = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f432243d, this.f432244e);
        valueAnimatorOfInt.setDuration(300L);
        b9 b9Var = this.f432245f;
        valueAnimatorOfInt.addUpdateListener(new v8(b9Var));
        valueAnimatorOfInt.addListener(new x8(this.f432246g, b9Var, this.f432247h));
        valueAnimatorOfInt.start();
    }
}
