package z2;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class h extends CharacterStyle {

    /* renamed from: a, reason: collision with root package name */
    public final int f441153a;

    /* renamed from: b, reason: collision with root package name */
    public final float f441154b;

    /* renamed from: c, reason: collision with root package name */
    public final float f441155c;

    /* renamed from: d, reason: collision with root package name */
    public final float f441156d;

    public h(int i16, float f16, float f17, float f18) {
        this.f441153a = i16;
        this.f441154b = f16;
        this.f441155c = f17;
        this.f441156d = f18;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint tp5) {
        o.g(tp5, "tp");
        tp5.setShadowLayer(this.f441156d, this.f441154b, this.f441155c, this.f441153a);
    }
}
