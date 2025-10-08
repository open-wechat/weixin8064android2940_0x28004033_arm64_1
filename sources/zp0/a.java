package zp0;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final dq0.f f446539a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f446540b;

    public a(dq0.f page, boolean z16) {
        kotlin.jvm.internal.o.g(page, "page");
        this.f446539a = page;
        this.f446540b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f446539a == aVar.f446539a && this.f446540b == aVar.f446540b;
    }

    public int hashCode() {
        return (this.f446539a.hashCode() * 31) + Boolean.hashCode(this.f446540b);
    }

    public String toString() {
        return "Args(page=" + this.f446539a + ", isAutoRecognitionSubtitle=" + this.f446540b + ')';
    }
}
