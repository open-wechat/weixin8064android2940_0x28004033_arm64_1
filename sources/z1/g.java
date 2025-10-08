package z1;

import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class g {

    /* renamed from: e */
    public static final g f441012e = new g(0.0f, 0.0f, 0.0f, 0.0f);

    /* renamed from: a */
    public final float f441013a;

    /* renamed from: b */
    public final float f441014b;

    /* renamed from: c */
    public final float f441015c;

    /* renamed from: d */
    public final float f441016d;

    public g(float f16, float f17, float f18, float f19) {
        this.f441013a = f16;
        this.f441014b = f17;
        this.f441015c = f18;
        this.f441016d = f19;
    }

    public final long a() {
        float f16 = this.f441015c;
        float f17 = this.f441013a;
        float f18 = f17 + ((f16 - f17) / 2.0f);
        float f19 = this.f441016d;
        float f26 = this.f441014b;
        return f.a(f18, f26 + ((f19 - f26) / 2.0f));
    }

    public final boolean b(g other) {
        o.g(other, "other");
        return this.f441015c > other.f441013a && other.f441015c > this.f441013a && this.f441016d > other.f441014b && other.f441016d > this.f441014b;
    }

    public final g c(float f16, float f17) {
        return new g(this.f441013a + f16, this.f441014b + f17, this.f441015c + f16, this.f441016d + f17);
    }

    public final g d(long j16) {
        return new g(this.f441013a + e.c(j16), this.f441014b + e.d(j16), this.f441015c + e.c(j16), this.f441016d + e.d(j16));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return o.b(Float.valueOf(this.f441013a), Float.valueOf(gVar.f441013a)) && o.b(Float.valueOf(this.f441014b), Float.valueOf(gVar.f441014b)) && o.b(Float.valueOf(this.f441015c), Float.valueOf(gVar.f441015c)) && o.b(Float.valueOf(this.f441016d), Float.valueOf(gVar.f441016d));
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f441013a) * 31) + Float.hashCode(this.f441014b)) * 31) + Float.hashCode(this.f441015c)) * 31) + Float.hashCode(this.f441016d);
    }

    public String toString() {
        return "Rect.fromLTRB(" + c.a(this.f441013a, 1) + ", " + c.a(this.f441014b, 1) + ", " + c.a(this.f441015c, 1) + ", " + c.a(this.f441016d, 1) + ')';
    }
}
