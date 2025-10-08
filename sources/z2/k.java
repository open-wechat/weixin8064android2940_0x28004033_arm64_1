package z2;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class k extends MetricAffectingSpan {

    /* renamed from: d, reason: collision with root package name */
    public final Typeface f441160d;

    public k(Typeface typeface) {
        o.g(typeface, "typeface");
        this.f441160d = typeface;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        o.g(ds5, "ds");
        ds5.setTypeface(this.f441160d);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint paint) {
        o.g(paint, "paint");
        paint.setTypeface(this.f441160d);
    }
}
