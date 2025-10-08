package yg0;

import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public int f436568a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f436569b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f436570c = -1;

    /* renamed from: d, reason: collision with root package name */
    public TextPaint f436571d = null;

    /* renamed from: e, reason: collision with root package name */
    public Layout.Alignment f436572e = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: f, reason: collision with root package name */
    public TextUtils.TruncateAt f436573f = null;

    /* renamed from: g, reason: collision with root package name */
    public int f436574g = 51;

    /* renamed from: h, reason: collision with root package name */
    public int f436575h = -1;

    /* renamed from: i, reason: collision with root package name */
    public float f436576i = 0.0f;

    /* renamed from: j, reason: collision with root package name */
    public float f436577j = 1.1f;

    /* renamed from: k, reason: collision with root package name */
    public final int f436578k = -1;

    /* renamed from: l, reason: collision with root package name */
    public float f436579l = -1.0f;

    /* renamed from: m, reason: collision with root package name */
    public int f436580m = -1;

    /* renamed from: n, reason: collision with root package name */
    public final int f436581n = -1;

    /* renamed from: o, reason: collision with root package name */
    public int f436582o = -1;

    public int hashCode() {
        int iHashCode = (this.f436568a * 31) + 0 + (this.f436570c * 31);
        TextPaint textPaint = this.f436571d;
        if (textPaint != null) {
            iHashCode += textPaint.hashCode() * 31;
        }
        int iHashCode2 = iHashCode + (this.f436572e.hashCode() * 31);
        TextUtils.TruncateAt truncateAt = this.f436573f;
        if (truncateAt != null) {
            iHashCode2 += truncateAt.hashCode() * 31;
        }
        return ((int) (((int) (((int) (iHashCode2 + (this.f436574g * 31) + (this.f436575h * 31) + (this.f436576i * 31.0f))) + (this.f436577j * 31.0f))) + 0 + (this.f436578k * 31) + (this.f436579l * 31.0f))) + (this.f436580m * 31) + (this.f436581n * 31) + (this.f436582o * 31);
    }

    public String toString() {
        return "" + String.format("maxLines: %d ", Integer.valueOf(this.f436568a)) + String.format("maxLength: %d ", Integer.valueOf(this.f436570c)) + String.format("textPaint: %s ", this.f436571d) + String.format("alignment: %s ", this.f436572e) + String.format("ellipsize: %s ", this.f436573f) + String.format("gravity: %s ", Integer.valueOf(this.f436574g)) + String.format("ellipsizeWidth: %s ", Integer.valueOf(this.f436575h)) + String.format("textDirection: %s ", null) + String.format("spacingAdd: %s spacingMult: %s ", Float.valueOf(this.f436576i), Float.valueOf(this.f436577j)) + String.format("includedPad: %b ", Boolean.FALSE) + String.format("typeface: %s ", null) + String.format("fontStyle: %d ", Integer.valueOf(this.f436578k)) + String.format("textSize: %s ", Float.valueOf(this.f436579l)) + String.format("textColor: %d", Integer.valueOf(this.f436580m)) + String.format("linkColor: %d", Integer.valueOf(this.f436581n)) + String.format("breakStrategy: %d", Integer.valueOf(this.f436582o));
    }
}
