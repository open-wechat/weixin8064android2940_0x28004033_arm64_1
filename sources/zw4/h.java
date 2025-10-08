package zw4;

/* loaded from: classes5.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f447802a;

    /* renamed from: b, reason: collision with root package name */
    public final int f447803b;

    /* renamed from: c, reason: collision with root package name */
    public final int f447804c;

    /* renamed from: d, reason: collision with root package name */
    public final int f447805d;

    public h(int i16, int i17, int i18, int i19) {
        this.f447802a = i16;
        this.f447803b = i17;
        this.f447804c = i18;
        this.f447805d = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f447802a == hVar.f447802a && this.f447803b == hVar.f447803b && this.f447804c == hVar.f447804c && this.f447805d == hVar.f447805d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f447802a) * 31) + Integer.hashCode(this.f447803b)) * 31) + Integer.hashCode(this.f447804c)) * 31) + Integer.hashCode(this.f447805d);
    }

    public String toString() {
        return "ViewPosition(x=" + this.f447802a + ", y=" + this.f447803b + ", width=" + this.f447804c + ", height=" + this.f447805d + ')';
    }
}
