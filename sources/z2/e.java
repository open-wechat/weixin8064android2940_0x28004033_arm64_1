package z2;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class e implements LineHeightSpan {

    /* renamed from: d, reason: collision with root package name */
    public final float f441133d;

    public e(float f16) {
        this.f441133d = f16;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence text, int i16, int i17, int i18, int i19, Paint.FontMetricsInt fontMetricsInt) {
        o.g(text, "text");
        o.g(fontMetricsInt, "fontMetricsInt");
        if (fontMetricsInt.descent - fontMetricsInt.ascent <= 0) {
            return;
        }
        int iCeil = (int) Math.ceil(fontMetricsInt.descent * ((r4 * 1.0f) / r3));
        fontMetricsInt.descent = iCeil;
        fontMetricsInt.ascent = iCeil - ((int) Math.ceil(this.f441133d));
    }
}
