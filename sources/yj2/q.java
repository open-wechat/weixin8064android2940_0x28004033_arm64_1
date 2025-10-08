package yj2;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f437351a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f437352b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f437353c;

    public q(boolean z16, boolean z17, Object obj) {
        this.f437351a = z16;
        this.f437352b = z17;
        this.f437353c = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f437351a == qVar.f437351a && this.f437352b == qVar.f437352b && kotlin.jvm.internal.o.b(this.f437353c, qVar.f437353c);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.f437351a) * 31) + Boolean.hashCode(this.f437352b)) * 31;
        Object obj = this.f437353c;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "DanmakuBackgroundConfig(set=" + this.f437351a + ", enablePrivilegeDanmaku=" + this.f437352b + ", extraInfo=" + this.f437353c + ')';
    }
}
