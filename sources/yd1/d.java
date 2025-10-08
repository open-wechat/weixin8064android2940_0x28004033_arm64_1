package yd1;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import cb1.v;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.plugin.appbrand.xb;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class d extends b {

    /* renamed from: e, reason: collision with root package name */
    public float f434867e;

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f434868f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f434869g;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f434870h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k6 runtime, int i16) {
        super(runtime, i16);
        o.g(runtime, "runtime");
    }

    @Override // yd1.b, yd1.h
    public void c() {
        w0 w0VarD = x0.d(this.f434859b.f70470m);
        if (w0VarD == w0.HOME_PRESSED || w0VarD == w0.RECENT_APPS_PRESSED || w0VarD == w0.LAUNCH_NATIVE_PAGE || w0VarD == w0.LAUNCH_MINI_PROGRAM) {
            return;
        }
        Bitmap bitmap = this.f434868f;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f434868f = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0086  */
    @Override // yd1.b, yd1.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(android.graphics.Canvas r23, android.view.View r24) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yd1.d.f(android.graphics.Canvas, android.view.View):void");
    }

    @Override // yd1.b, yd1.h
    public View g() {
        v vVar;
        k6 k6Var = this.f434859b;
        AppBrandRuntime appBrandRuntimeI = null;
        try {
            xb xbVar = k6Var.f70464e;
            if (xbVar != null) {
                appBrandRuntimeI = xbVar.i(k6Var);
            }
        } catch (Throwable unused) {
        }
        return (appBrandRuntimeI == null || (vVar = appBrandRuntimeI.f70493y) == null) ? k6Var.f70478r : vVar.c();
    }

    @Override // yd1.b
    public void i(int i16, int i17, long j16, ValueAnimator animation) {
        float fIntValue;
        o.g(animation, "animation");
        if (i16 - i17 == 0) {
            fIntValue = 1.0f;
        } else {
            o.e(animation.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
            fIntValue = (((Integer) r3).intValue() - i16) / (i17 - i16);
        }
        this.f434867e = fIntValue;
    }

    @Override // yd1.b, yd1.h
    public g type() {
        return g.f434874f;
    }
}
