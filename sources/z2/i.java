package z2;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public class i extends MetricAffectingSpan {

    /* renamed from: d, reason: collision with root package name */
    public final float f441157d;

    public i(float f16) {
        this.f441157d = f16;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        o.g(textPaint, "textPaint");
        textPaint.setTextSkewX(this.f441157d + textPaint.getTextSkewX());
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        o.g(textPaint, "textPaint");
        textPaint.setTextSkewX(this.f441157d + textPaint.getTextSkewX());
    }
}
