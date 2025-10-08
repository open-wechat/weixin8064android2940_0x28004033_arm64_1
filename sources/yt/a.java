package yt;

import android.graphics.drawable.Drawable;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f439224a;

    /* renamed from: b, reason: collision with root package name */
    public final int f439225b;

    /* renamed from: c, reason: collision with root package name */
    public final String f439226c;

    /* renamed from: d, reason: collision with root package name */
    public final int f439227d;

    /* renamed from: e, reason: collision with root package name */
    public final Drawable f439228e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f439229f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f439230g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f439231h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f439232i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f439233j;

    public a(String actionID, int i16, String actionName, int i17, Drawable drawable, Integer num, boolean z16, boolean z17, boolean z18, boolean z19, int i18, kotlin.jvm.internal.i iVar) {
        drawable = (i18 & 16) != 0 ? null : drawable;
        num = (i18 & 32) != 0 ? null : num;
        z16 = (i18 & 64) != 0 ? false : z16;
        z17 = (i18 & 128) != 0 ? false : z17;
        z18 = (i18 & 256) != 0 ? false : z18;
        z19 = (i18 & 512) != 0 ? false : z19;
        kotlin.jvm.internal.o.g(actionID, "actionID");
        kotlin.jvm.internal.o.g(actionName, "actionName");
        this.f439224a = actionID;
        this.f439225b = i16;
        this.f439226c = actionName;
        this.f439227d = i17;
        this.f439228e = drawable;
        this.f439229f = num;
        this.f439230g = z16;
        this.f439231h = z17;
        this.f439232i = z18;
        this.f439233j = z19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f439224a, aVar.f439224a) && this.f439225b == aVar.f439225b && kotlin.jvm.internal.o.b(this.f439226c, aVar.f439226c) && this.f439227d == aVar.f439227d && kotlin.jvm.internal.o.b(this.f439228e, aVar.f439228e) && kotlin.jvm.internal.o.b(this.f439229f, aVar.f439229f) && this.f439230g == aVar.f439230g && this.f439231h == aVar.f439231h && this.f439232i == aVar.f439232i && this.f439233j == aVar.f439233j;
    }

    public int hashCode() {
        int iHashCode = ((((((this.f439224a.hashCode() * 31) + Integer.hashCode(this.f439225b)) * 31) + this.f439226c.hashCode()) * 31) + Integer.hashCode(this.f439227d)) * 31;
        Drawable drawable = this.f439228e;
        int iHashCode2 = (iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Integer num = this.f439229f;
        return ((((((((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + Boolean.hashCode(this.f439230g)) * 31) + Boolean.hashCode(this.f439231h)) * 31) + Boolean.hashCode(this.f439232i)) * 31) + Boolean.hashCode(this.f439233j);
    }

    public String toString() {
        return "BrandCustomSharePanelAction(actionID=" + this.f439224a + ", menuId=" + this.f439225b + ", actionName=" + this.f439226c + ", iconKey=" + this.f439227d + ", iconImage=" + this.f439228e + ", iconTintColor=" + this.f439229f + ", isDisabled=" + this.f439230g + ", isClient=" + this.f439231h + ", refreshBeforeShow=" + this.f439232i + ", canShowNewFlag=" + this.f439233j + ')';
    }
}
