package yf3;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import di5.a;

/* loaded from: classes.dex */
public final class o7 {

    /* renamed from: a, reason: collision with root package name */
    public final int f435791a;

    /* renamed from: b, reason: collision with root package name */
    public final View f435792b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f435793c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f435794d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f435795e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f435796f;

    /* renamed from: g, reason: collision with root package name */
    public final Drawable f435797g;

    /* renamed from: h, reason: collision with root package name */
    public final di5.l f435798h;

    /* renamed from: i, reason: collision with root package name */
    public CharSequence f435799i;

    /* renamed from: j, reason: collision with root package name */
    public int f435800j;

    /* renamed from: k, reason: collision with root package name */
    public final a f435801k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f435802l;

    public o7(int i16, View section, TextView title, TextView summary, TextView summaryMore, ImageView image, Drawable drawable, di5.l imageOnClick, CharSequence charSequence, int i17, a aVar, boolean z16) {
        kotlin.jvm.internal.o.g(section, "section");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(summary, "summary");
        kotlin.jvm.internal.o.g(summaryMore, "summaryMore");
        kotlin.jvm.internal.o.g(image, "image");
        kotlin.jvm.internal.o.g(imageOnClick, "imageOnClick");
        this.f435791a = i16;
        this.f435792b = section;
        this.f435793c = title;
        this.f435794d = summary;
        this.f435795e = summaryMore;
        this.f435796f = image;
        this.f435797g = drawable;
        this.f435798h = imageOnClick;
        this.f435799i = charSequence;
        this.f435800j = i17;
        this.f435801k = aVar;
        this.f435802l = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o7)) {
            return false;
        }
        o7 o7Var = (o7) obj;
        return this.f435791a == o7Var.f435791a && kotlin.jvm.internal.o.b(this.f435792b, o7Var.f435792b) && kotlin.jvm.internal.o.b(this.f435793c, o7Var.f435793c) && kotlin.jvm.internal.o.b(this.f435794d, o7Var.f435794d) && kotlin.jvm.internal.o.b(this.f435795e, o7Var.f435795e) && kotlin.jvm.internal.o.b(this.f435796f, o7Var.f435796f) && kotlin.jvm.internal.o.b(this.f435797g, o7Var.f435797g) && kotlin.jvm.internal.o.b(this.f435798h, o7Var.f435798h) && kotlin.jvm.internal.o.b(this.f435799i, o7Var.f435799i) && this.f435800j == o7Var.f435800j && kotlin.jvm.internal.o.b(this.f435801k, o7Var.f435801k) && this.f435802l == o7Var.f435802l;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Integer.hashCode(this.f435791a) * 31) + this.f435792b.hashCode()) * 31) + this.f435793c.hashCode()) * 31) + this.f435794d.hashCode()) * 31) + this.f435795e.hashCode()) * 31) + this.f435796f.hashCode()) * 31;
        Drawable drawable = this.f435797g;
        int iHashCode2 = (((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.f435798h.hashCode()) * 31;
        CharSequence charSequence = this.f435799i;
        int iHashCode3 = (((iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + Integer.hashCode(this.f435800j)) * 31;
        a aVar = this.f435801k;
        return ((iHashCode3 + (aVar != null ? aVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.f435802l);
    }

    public String toString() {
        return "ItemView(titleStringResId=" + this.f435791a + ", section=" + this.f435792b + ", title=" + this.f435793c + ", summary=" + this.f435794d + ", summaryMore=" + this.f435795e + ", image=" + this.f435796f + ", imagePrepend=" + this.f435797g + ", imageOnClick=" + this.f435798h + ", text=" + ((Object) this.f435799i) + ", maxLines=" + this.f435800j + ", onClickMore=" + this.f435801k + ", forceShowMoreBtn=" + this.f435802l + ')';
    }
}
