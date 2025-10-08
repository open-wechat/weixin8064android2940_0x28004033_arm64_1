package yn3;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f437915a;

    /* renamed from: b, reason: collision with root package name */
    public long f437916b;

    public a(long j16, long j17) {
        this.f437915a = j16;
        this.f437916b = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f437915a == aVar.f437915a && this.f437916b == aVar.f437916b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f437915a) * 31) + Long.hashCode(this.f437916b);
    }

    public String toString() {
        return "PerformanceRecord(startScanProduct=" + this.f437915a + ", endScanProduct=" + this.f437916b + ')';
    }
}
