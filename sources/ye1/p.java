package ye1;

/* loaded from: classes5.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final ff.s f435073a;

    /* renamed from: b, reason: collision with root package name */
    public final String f435074b;

    public p(ff.s type, String path) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(path, "path");
        this.f435073a = type;
        this.f435074b = path;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f435073a == pVar.f435073a && kotlin.jvm.internal.o.b(this.f435074b, pVar.f435074b);
    }

    public int hashCode() {
        return (this.f435073a.hashCode() * 31) + this.f435074b.hashCode();
    }

    public String toString() {
        return "StickerApplyParams(type=" + this.f435073a + ", path=" + this.f435074b + ')';
    }
}
