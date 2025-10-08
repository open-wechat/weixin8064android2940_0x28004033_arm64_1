package z0;

/* loaded from: classes12.dex */
public final class k2 {

    /* renamed from: a, reason: collision with root package name */
    public float f440819a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f440820b;

    /* renamed from: c, reason: collision with root package name */
    public p0 f440821c;

    public k2(float f16, boolean z16, p0 p0Var, int i16, kotlin.jvm.internal.i iVar) {
        f16 = (i16 & 1) != 0 ? 0.0f : f16;
        z16 = (i16 & 2) != 0 ? true : z16;
        p0Var = (i16 & 4) != 0 ? null : p0Var;
        this.f440819a = f16;
        this.f440820b = z16;
        this.f440821c = p0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k2)) {
            return false;
        }
        k2 k2Var = (k2) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f440819a), Float.valueOf(k2Var.f440819a)) && this.f440820b == k2Var.f440820b && kotlin.jvm.internal.o.b(this.f440821c, k2Var.f440821c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = Float.hashCode(this.f440819a) * 31;
        boolean z16 = this.f440820b;
        int i16 = z16;
        if (z16 != 0) {
            i16 = 1;
        }
        int i17 = (iHashCode + i16) * 31;
        p0 p0Var = this.f440821c;
        return i17 + (p0Var == null ? 0 : p0Var.hashCode());
    }

    public String toString() {
        return "RowColumnParentData(weight=" + this.f440819a + ", fill=" + this.f440820b + ", crossAxisAlignment=" + this.f440821c + ')';
    }
}
