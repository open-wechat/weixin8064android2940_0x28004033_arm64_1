package zi2;

/* loaded from: classes5.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f445013a;

    /* renamed from: b, reason: collision with root package name */
    public final String f445014b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f445015c;

    public f(String aesKey, String initialIv, boolean z16) {
        kotlin.jvm.internal.o.g(aesKey, "aesKey");
        kotlin.jvm.internal.o.g(initialIv, "initialIv");
        this.f445013a = aesKey;
        this.f445014b = initialIv;
        this.f445015c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.o.b(this.f445013a, fVar.f445013a) && kotlin.jvm.internal.o.b(this.f445014b, fVar.f445014b) && this.f445015c == fVar.f445015c;
    }

    public int hashCode() {
        return (((this.f445013a.hashCode() * 31) + this.f445014b.hashCode()) * 31) + Boolean.hashCode(this.f445015c);
    }

    public String toString() {
        return "HlsTaskInfo(aesKey=" + this.f445013a + ", initialIv=" + this.f445014b + ", isHLSVideo=" + this.f445015c + ')';
    }
}
