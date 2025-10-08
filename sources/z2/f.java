package z2;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class f implements LineHeightSpan {

    /* renamed from: d, reason: collision with root package name */
    public final float f441134d;

    /* renamed from: e, reason: collision with root package name */
    public final int f441135e;

    /* renamed from: f, reason: collision with root package name */
    public final int f441136f;

    /* renamed from: g, reason: collision with root package name */
    public int f441137g;

    /* renamed from: h, reason: collision with root package name */
    public int f441138h;

    /* renamed from: i, reason: collision with root package name */
    public int f441139i;

    /* renamed from: m, reason: collision with root package name */
    public int f441140m;

    /* renamed from: n, reason: collision with root package name */
    public int f441141n;

    /* renamed from: o, reason: collision with root package name */
    public int f441142o;

    public f(float f16, int i16, int i17, boolean z16, boolean z17, int i18) {
        this.f441134d = f16;
        this.f441135e = i17;
        this.f441136f = i18;
        boolean z18 = true;
        if (!(i18 >= 0 && i18 < 101) && i18 != -1) {
            z18 = false;
        }
        if (!z18) {
            throw new IllegalStateException("topRatio should be in [0..100] range or -1".toString());
        }
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence text, int i16, int i17, int i18, int i19, Paint.FontMetricsInt fontMetricsInt) {
        o.g(text, "text");
        o.g(fontMetricsInt, "fontMetricsInt");
        if (fontMetricsInt.descent - fontMetricsInt.ascent <= 0) {
            return;
        }
        boolean z16 = i16 == 0;
        boolean z17 = i17 == this.f441135e;
        if (z16 && z17) {
            return;
        }
        if (z16) {
            int iCeil = (int) Math.ceil(this.f441134d);
            int i26 = iCeil - (fontMetricsInt.descent - fontMetricsInt.ascent);
            int iAbs = this.f441136f;
            if (iAbs == -1) {
                iAbs = (int) ((Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent)) * 100.0f);
            }
            double dCeil = i26 <= 0 ? Math.ceil((i26 * iAbs) / 100.0f) : Math.ceil((i26 * (100 - iAbs)) / 100.0f);
            int i27 = fontMetricsInt.descent;
            int i28 = ((int) dCeil) + i27;
            this.f441139i = i28;
            this.f441138h = i28 - iCeil;
            int i29 = fontMetricsInt.ascent;
            this.f441137g = i29;
            this.f441140m = i27;
            this.f441141n = i29 - i29;
            this.f441142o = i27 - i27;
        }
        fontMetricsInt.ascent = z16 ? this.f441137g : this.f441138h;
        fontMetricsInt.descent = z17 ? this.f441140m : this.f441139i;
    }
}
