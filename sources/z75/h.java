package z75;

/* loaded from: classes13.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f442599a;

    /* renamed from: b, reason: collision with root package name */
    public final int f442600b;

    /* renamed from: c, reason: collision with root package name */
    public final int f442601c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f442602d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f442603e;

    public h(int i16, int i17, int i18, boolean z16, boolean z17, int i19, kotlin.jvm.internal.i iVar) {
        i18 = (i19 & 4) != 0 ? i17 : i18;
        z16 = (i19 & 8) != 0 ? false : z16;
        z17 = (i19 & 16) != 0 ? false : z17;
        this.f442599a = i16;
        this.f442600b = i17;
        this.f442601c = i18;
        this.f442602d = z16;
        this.f442603e = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f442599a == hVar.f442599a && this.f442600b == hVar.f442600b && this.f442601c == hVar.f442601c && this.f442602d == hVar.f442602d && this.f442603e == hVar.f442603e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f442599a) * 31) + Integer.hashCode(this.f442600b)) * 31) + Integer.hashCode(this.f442601c)) * 31) + Boolean.hashCode(this.f442602d)) * 31) + Boolean.hashCode(this.f442603e);
    }

    public String toString() {
        return "MsgContentInfo(type=" + this.f442599a + ", contentResId=" + this.f442600b + ", contentResIdWithoutTime=" + this.f442601c + ", redDot=" + this.f442602d + ", needTime=" + this.f442603e + ')';
    }
}
