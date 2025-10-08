package y9;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import w3.p;
import w3.q;

/* loaded from: classes12.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final float f432938a;

    /* renamed from: b, reason: collision with root package name */
    public final ColorStateList f432939b;

    /* renamed from: c, reason: collision with root package name */
    public final int f432940c;

    /* renamed from: d, reason: collision with root package name */
    public final int f432941d;

    /* renamed from: e, reason: collision with root package name */
    public final String f432942e;

    /* renamed from: f, reason: collision with root package name */
    public final ColorStateList f432943f;

    /* renamed from: g, reason: collision with root package name */
    public final float f432944g;

    /* renamed from: h, reason: collision with root package name */
    public final float f432945h;

    /* renamed from: i, reason: collision with root package name */
    public final float f432946i;

    /* renamed from: j, reason: collision with root package name */
    public final int f432947j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f432948k = false;

    /* renamed from: l, reason: collision with root package name */
    public Typeface f432949l;

    public c(Context context, int i16) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i16, l9.a.f296772v);
        this.f432938a = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f432939b = a.a(context, typedArrayObtainStyledAttributes, 3);
        a.a(context, typedArrayObtainStyledAttributes, 4);
        a.a(context, typedArrayObtainStyledAttributes, 5);
        this.f432940c = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f432941d = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i17 = typedArrayObtainStyledAttributes.hasValue(11) ? 11 : 10;
        this.f432947j = typedArrayObtainStyledAttributes.getResourceId(i17, 0);
        this.f432942e = typedArrayObtainStyledAttributes.getString(i17);
        typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.f432943f = a.a(context, typedArrayObtainStyledAttributes, 6);
        this.f432944g = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f432945h = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f432946i = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a() {
        Typeface typeface = this.f432949l;
        int i16 = this.f432940c;
        if (typeface == null) {
            this.f432949l = Typeface.create(this.f432942e, i16);
        }
        if (this.f432949l == null) {
            int i17 = this.f432941d;
            if (i17 == 1) {
                this.f432949l = Typeface.SANS_SERIF;
            } else if (i17 == 2) {
                this.f432949l = Typeface.SERIF;
            } else if (i17 != 3) {
                this.f432949l = Typeface.DEFAULT;
            } else {
                this.f432949l = Typeface.MONOSPACE;
            }
            Typeface typeface2 = this.f432949l;
            if (typeface2 != null) {
                this.f432949l = Typeface.create(typeface2, i16);
            }
        }
    }

    public void b(Context context, TextPaint textPaint, p pVar) {
        c(context, textPaint, pVar);
        ColorStateList colorStateList = this.f432939b;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f432943f;
        textPaint.setShadowLayer(this.f432946i, this.f432944g, this.f432945h, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void c(Context context, TextPaint textPaint, p pVar) {
        if (this.f432948k) {
            d(textPaint, this.f432949l);
        } else {
            a();
            if (context.isRestricted()) {
                this.f432948k = true;
                d(textPaint, this.f432949l);
            } else {
                try {
                    q.a(context, this.f432947j, new b(this, textPaint, pVar), null);
                } catch (Resources.NotFoundException | UnsupportedOperationException | Exception unused) {
                }
            }
        }
        if (this.f432948k) {
            return;
        }
        d(textPaint, this.f432949l);
    }

    public void d(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i16 = (~typeface.getStyle()) & this.f432940c;
        textPaint.setFakeBoldText((i16 & 1) != 0);
        textPaint.setTextSkewX((i16 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f432938a);
    }
}
