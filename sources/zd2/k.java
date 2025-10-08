package zd2;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final long f443860a;

    /* renamed from: b, reason: collision with root package name */
    public final long f443861b;

    public k(long j16, long j17) {
        this.f443860a = j16;
        this.f443861b = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f443860a == kVar.f443860a && this.f443861b == kVar.f443861b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f443860a) * 31) + Long.hashCode(this.f443861b);
    }

    public String toString() {
        return "LivingAdVideoProgress(progressMs=" + this.f443860a + ", durationMs=" + this.f443861b + ')';
    }
}
