package yo;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f437929a;

    /* renamed from: b, reason: collision with root package name */
    public final String f437930b;

    public a(String labelId, String cropImagePath) {
        kotlin.jvm.internal.o.g(labelId, "labelId");
        kotlin.jvm.internal.o.g(cropImagePath, "cropImagePath");
        this.f437929a = labelId;
        this.f437930b = cropImagePath;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f437929a, aVar.f437929a) && kotlin.jvm.internal.o.b(this.f437930b, aVar.f437930b);
    }

    public int hashCode() {
        return (this.f437929a.hashCode() * 31) + this.f437930b.hashCode();
    }

    public String toString() {
        return "CropImageItem(labelId=" + this.f437929a + ", cropImagePath=" + this.f437930b + ')';
    }
}
