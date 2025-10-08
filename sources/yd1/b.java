package yd1;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public class b implements h {

    /* renamed from: b, reason: collision with root package name */
    public final k6 f434859b;

    /* renamed from: c, reason: collision with root package name */
    public int f434860c;

    /* renamed from: d, reason: collision with root package name */
    public int f434861d;

    public b(k6 runtime, int i16) {
        o.g(runtime, "runtime");
        this.f434859b = runtime;
        this.f434860c = i16;
    }

    @Override // yd1.h
    public void a() {
        this.f434860c = Color.argb(0, Color.red(this.f434860c), Color.green(this.f434860c), Color.blue(this.f434860c));
        this.f434861d = 0;
    }

    @Override // yd1.h
    public void b(int i16) {
        this.f434860c = i16;
    }

    @Override // yd1.h
    public void c() {
    }

    @Override // yd1.h
    public ValueAnimator d(int i16, int i17, long j16) {
        if (i16 == i17) {
            return null;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i16, i17);
        valueAnimatorOfInt.setDuration(j16);
        View viewG = g();
        valueAnimatorOfInt.addUpdateListener(new a(this, i16, i17, j16, (View) (viewG != null ? viewG.getParent() : null)));
        valueAnimatorOfInt.start();
        m2.j("MicroMsg.HalfScreenBackgroundCommonRenderer", "animator[" + valueAnimatorOfInt + ']', null);
        return valueAnimatorOfInt;
    }

    @Override // yd1.h
    public int e() {
        return Color.alpha(this.f434860c);
    }

    @Override // yd1.h
    public void f(Canvas canvas, View view) {
        int i16 = this.f434861d;
        int i17 = this.f434860c;
        if (canvas != null) {
            ColorDrawable colorDrawable = new ColorDrawable(Color.argb(i16, Color.red(i17), Color.green(i17), Color.blue(i17)));
            colorDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            colorDrawable.draw(canvas);
        }
    }

    @Override // yd1.h
    public View g() {
        return this.f434859b.f70478r;
    }

    @Override // yd1.h
    public int h() {
        return this.f434861d;
    }

    public void i(int i16, int i17, long j16, ValueAnimator animation) {
        o.g(animation, "animation");
    }

    @Override // yd1.h
    public void reset() {
        this.f434861d = 0;
    }

    @Override // yd1.h
    public g type() {
        return g.f434873e;
    }
}
