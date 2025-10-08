package yh4;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final float f436984a;

    /* renamed from: b, reason: collision with root package name */
    public final float f436985b;

    /* renamed from: c, reason: collision with root package name */
    public final float f436986c;

    /* renamed from: d, reason: collision with root package name */
    public final float f436987d;

    public o(float f16, float f17, float f18, float f19) {
        this.f436984a = f16;
        this.f436985b = f17;
        this.f436986c = f18;
        this.f436987d = f19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Float.compare(this.f436984a, oVar.f436984a) == 0 && Float.compare(this.f436985b, oVar.f436985b) == 0 && Float.compare(this.f436986c, oVar.f436986c) == 0 && Float.compare(this.f436987d, oVar.f436987d) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f436984a) * 31) + Float.hashCode(this.f436985b)) * 31) + Float.hashCode(this.f436986c)) * 31) + Float.hashCode(this.f436987d);
    }

    public String toString() {
        return "SliceBox(x1=" + this.f436984a + ", y1=" + this.f436985b + ", x2=" + this.f436986c + ", y2=" + this.f436987d + ')';
    }
}
