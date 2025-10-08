package yo;

/* loaded from: classes3.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f438063a;

    /* renamed from: b, reason: collision with root package name */
    public final int f438064b;

    public s0(boolean z16, int i16) {
        this.f438063a = z16;
        this.f438064b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.f438063a == s0Var.f438063a && this.f438064b == s0Var.f438064b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f438063a) * 31) + Integer.hashCode(this.f438064b);
    }

    public String toString() {
        return "rsp: " + this.f438063a + "errCode: " + this.f438064b;
    }
}
