package z75;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final String f442677a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f442678b;

    /* renamed from: c, reason: collision with root package name */
    public final long f442679c;

    public x(String username, boolean z16, long j16) {
        kotlin.jvm.internal.o.g(username, "username");
        this.f442677a = username;
        this.f442678b = z16;
        this.f442679c = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return kotlin.jvm.internal.o.b(this.f442677a, xVar.f442677a) && this.f442678b == xVar.f442678b && this.f442679c == xVar.f442679c;
    }

    public int hashCode() {
        return (((this.f442677a.hashCode() * 31) + Boolean.hashCode(this.f442678b)) * 31) + Long.hashCode(this.f442679c);
    }

    public String toString() {
        return "UserSdkInfo(username=" + this.f442677a + ", isILinkMode=" + this.f442678b + ", valuedTime=" + this.f442679c + ')';
    }
}
