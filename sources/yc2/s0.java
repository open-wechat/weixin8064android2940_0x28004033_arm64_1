package yc2;

/* loaded from: classes3.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public long f434491a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f434492b;

    public s0(long j16, boolean z16) {
        this.f434491a = j16;
        this.f434492b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.f434491a == s0Var.f434491a && this.f434492b == s0Var.f434492b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f434491a) * 31) + Boolean.hashCode(this.f434492b);
    }

    public String toString() {
        return "HellPair(time=" + this.f434491a + ", state=" + this.f434492b + ')';
    }
}
