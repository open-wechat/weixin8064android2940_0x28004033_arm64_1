package zd2;

/* loaded from: classes3.dex */
public final class u1 {

    /* renamed from: a, reason: collision with root package name */
    public int f444110a;

    /* renamed from: b, reason: collision with root package name */
    public int f444111b;

    public u1(int i16, int i17) {
        this.f444110a = i16;
        this.f444111b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u1)) {
            return false;
        }
        u1 u1Var = (u1) obj;
        return this.f444110a == u1Var.f444110a && this.f444111b == u1Var.f444111b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f444110a) * 31) + Integer.hashCode(this.f444111b);
    }

    public String toString() {
        return "DanmakuSpeed(landscapeDuration=" + this.f444110a + ", landscapeInterval=" + this.f444111b + ')';
    }
}
