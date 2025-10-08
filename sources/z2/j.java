package z2;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class j extends CharacterStyle {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f441158a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f441159b;

    public j(boolean z16, boolean z17) {
        this.f441158a = z16;
        this.f441159b = z17;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        o.g(textPaint, "textPaint");
        textPaint.setUnderlineText(this.f441158a);
        textPaint.setStrikeThruText(this.f441159b);
    }
}
