package yx0;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f440183a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f440184b;

    /* renamed from: c, reason: collision with root package name */
    public final String f440185c;

    /* renamed from: d, reason: collision with root package name */
    public final String f440186d;

    public a(CharSequence charSequence, CharSequence charSequence2, String str, String str2) {
        this.f440183a = charSequence;
        this.f440184b = charSequence2;
        this.f440185c = str;
        this.f440186d = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f440183a, aVar.f440183a) && kotlin.jvm.internal.o.b(this.f440184b, aVar.f440184b) && kotlin.jvm.internal.o.b(this.f440185c, aVar.f440185c) && kotlin.jvm.internal.o.b(this.f440186d, aVar.f440186d);
    }

    public int hashCode() {
        CharSequence charSequence = this.f440183a;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        CharSequence charSequence2 = this.f440184b;
        int iHashCode2 = (iHashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        String str = this.f440185c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f440186d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "OpenIMConfirmDialogData(name=" + ((Object) this.f440183a) + ", companyName=" + ((Object) this.f440184b) + ", userName=" + this.f440185c + ", spamWording=" + this.f440186d + ')';
    }
}
