package z2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class g extends ReplacementSpan {

    /* renamed from: d, reason: collision with root package name */
    public final float f441143d;

    /* renamed from: e, reason: collision with root package name */
    public final int f441144e;

    /* renamed from: f, reason: collision with root package name */
    public final float f441145f;

    /* renamed from: g, reason: collision with root package name */
    public final int f441146g;

    /* renamed from: h, reason: collision with root package name */
    public final float f441147h;

    /* renamed from: i, reason: collision with root package name */
    public final int f441148i;

    /* renamed from: m, reason: collision with root package name */
    public Paint.FontMetricsInt f441149m;

    /* renamed from: n, reason: collision with root package name */
    public int f441150n;

    /* renamed from: o, reason: collision with root package name */
    public int f441151o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f441152p;

    public g(float f16, int i16, float f17, int i17, float f18, int i18) {
        this.f441143d = f16;
        this.f441144e = i16;
        this.f441145f = f17;
        this.f441146g = i17;
        this.f441147h = f18;
        this.f441148i = i18;
    }

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.f441149m;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        o.o("fontMetrics");
        throw null;
    }

    public final int b() {
        if (this.f441152p) {
            return this.f441151o;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.".toString());
    }

    public final int c() {
        if (this.f441152p) {
            return this.f441150n;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.".toString());
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i16, int i17, float f16, int i18, int i19, int i26, Paint paint) {
        o.g(canvas, "canvas");
        o.g(paint, "paint");
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i16, int i17, Paint.FontMetricsInt fontMetricsInt) {
        float f16;
        double dCeil;
        o.g(paint, "paint");
        this.f441152p = true;
        float textSize = paint.getTextSize();
        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
        o.f(fontMetricsInt2, "paint.fontMetricsInt");
        this.f441149m = fontMetricsInt2;
        if (!(a().descent > a().ascent)) {
            throw new IllegalArgumentException("Invalid fontMetrics: line height can not be negative.".toString());
        }
        float f17 = this.f441147h;
        float f18 = this.f441143d;
        int i18 = this.f441144e;
        if (i18 == 0) {
            f16 = f18 * f17;
        } else {
            if (i18 != 1) {
                throw new IllegalArgumentException("Unsupported unit.");
            }
            f16 = f18 * textSize;
        }
        this.f441150n = (int) Math.ceil(f16);
        float f19 = this.f441145f;
        int i19 = this.f441146g;
        if (i19 == 0) {
            dCeil = Math.ceil(f19 * f17);
        } else {
            if (i19 != 1) {
                throw new IllegalArgumentException("Unsupported unit.");
            }
            dCeil = Math.ceil(f19 * textSize);
        }
        this.f441151o = (int) dCeil;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = a().ascent;
            fontMetricsInt.descent = a().descent;
            fontMetricsInt.leading = a().leading;
            switch (this.f441148i) {
                case 0:
                    if (fontMetricsInt.ascent > (-b())) {
                        fontMetricsInt.ascent = -b();
                        break;
                    }
                    break;
                case 1:
                case 4:
                    if (fontMetricsInt.ascent + b() > fontMetricsInt.descent) {
                        fontMetricsInt.descent = fontMetricsInt.ascent + b();
                        break;
                    }
                    break;
                case 2:
                case 5:
                    if (fontMetricsInt.ascent > fontMetricsInt.descent - b()) {
                        fontMetricsInt.ascent = fontMetricsInt.descent - b();
                        break;
                    }
                    break;
                case 3:
                case 6:
                    if (fontMetricsInt.descent - fontMetricsInt.ascent < b()) {
                        int iB = fontMetricsInt.ascent - ((b() - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
                        fontMetricsInt.ascent = iB;
                        fontMetricsInt.descent = iB + b();
                        break;
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unknown verticalAlign.");
            }
            fontMetricsInt.top = Math.min(a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(a().bottom, fontMetricsInt.descent);
        }
        return c();
    }
}
