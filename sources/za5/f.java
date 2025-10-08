package za5;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import bb5.g;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.h;
import oh5.n;
import va5.p;
import va5.r;
import wa5.k;

/* loaded from: classes14.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final k f443217a;

    /* renamed from: b, reason: collision with root package name */
    public final View f443218b;

    /* renamed from: c, reason: collision with root package name */
    public final g f443219c;

    /* renamed from: d, reason: collision with root package name */
    public final ya5.e f443220d;

    /* renamed from: e, reason: collision with root package name */
    public final Rect f443221e;

    /* renamed from: f, reason: collision with root package name */
    public final Rect f443222f;

    /* renamed from: g, reason: collision with root package name */
    public final Matrix f443223g;

    /* renamed from: h, reason: collision with root package name */
    public final Paint f443224h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f443225i;

    public f(k logger, View view, g zoomableEngine, ya5.e subsamplingEngine) {
        o.g(logger, "logger");
        o.g(view, "view");
        o.g(zoomableEngine, "zoomableEngine");
        o.g(subsamplingEngine, "subsamplingEngine");
        this.f443217a = logger;
        this.f443218b = view;
        this.f443219c = zoomableEngine;
        this.f443220d = subsamplingEngine;
        this.f443221e = new Rect();
        this.f443222f = new Rect();
        this.f443223g = new Matrix();
        o0 o0Var = p1.f293214a;
        x0 x0VarA = y0.a(b0.f293133a);
        this.f443224h = new Paint();
        this.f443225i = h.a(new c(this));
        l.d(x0VarA, null, null, new b(this, null), 3, null);
    }

    public static final boolean a(f fVar, Canvas canvas, r rVar, boolean z16) {
        fVar.getClass();
        p pVar = rVar.f380731d;
        if (pVar == null) {
            return false;
        }
        if (!(!((va5.a) pVar).f380698a.isRecycled())) {
            pVar = null;
        }
        if (pVar == null) {
            return false;
        }
        Bitmap bitmap = ((va5.a) pVar).f380698a;
        Bitmap bitmap2 = bitmap.isRecycled() ^ true ? bitmap : null;
        if (bitmap2 == null) {
            return false;
        }
        int width = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        Rect rect = fVar.f443221e;
        rect.set(0, 0, width, height);
        wa5.e eVar = rVar.f380729b;
        int i16 = eVar.f390234a;
        int i17 = eVar.f390236c;
        int i18 = eVar.f390237d;
        Rect rect2 = fVar.f443222f;
        rect2.set(i16, eVar.f390235b, i17, i18);
        Paint paint = fVar.f443224h;
        paint.setAlpha(rVar.f380734g);
        canvas.drawBitmap(bitmap2, rect, rect2, paint);
        if (z16) {
            int i19 = rVar.f380732e;
            int i26 = i19 == 2 ? rVar.f380733f == 1 ? -16711936 : -16724737 : i19 == 1 ? -256 : -65536;
            oh5.g gVar = fVar.f443225i;
            ((Paint) ((n) gVar).getValue()).setColor(i26);
            canvas.drawRect(rect2, (Paint) ((n) gVar).getValue());
        }
        return true;
    }
}
