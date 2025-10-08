package yc2;

/* loaded from: classes3.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f433877a;

    /* renamed from: b, reason: collision with root package name */
    public final int f433878b;

    /* renamed from: c, reason: collision with root package name */
    public final String f433879c;

    public g0(int i16, int i17, String str) {
        this.f433877a = i16;
        this.f433878b = i17;
        this.f433879c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f433877a == g0Var.f433877a && this.f433878b == g0Var.f433878b && kotlin.jvm.internal.o.b(this.f433879c, g0Var.f433879c);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f433877a) * 31) + Integer.hashCode(this.f433878b)) * 31;
        String str = this.f433879c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "CgiErrorInfo(errType=" + this.f433877a + ", errCode=" + this.f433878b + ", errMsg=" + this.f433879c + ')';
    }
}
