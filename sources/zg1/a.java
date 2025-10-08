package zg1;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f444634a;

    /* renamed from: b, reason: collision with root package name */
    public final long f444635b;

    /* renamed from: c, reason: collision with root package name */
    public final long f444636c;

    /* renamed from: d, reason: collision with root package name */
    public final long f444637d;

    /* renamed from: e, reason: collision with root package name */
    public final long f444638e;

    public a(String talker, long j16, long j17, long j18, long j19) {
        o.g(talker, "talker");
        this.f444634a = talker;
        this.f444635b = j16;
        this.f444636c = j17;
        this.f444637d = j18;
        this.f444638e = j19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f444634a, aVar.f444634a) && this.f444635b == aVar.f444635b && this.f444636c == aVar.f444636c && this.f444637d == aVar.f444637d && this.f444638e == aVar.f444638e;
    }

    public int hashCode() {
        return (((((((this.f444634a.hashCode() * 31) + Long.hashCode(this.f444635b)) * 31) + Long.hashCode(this.f444636c)) * 31) + Long.hashCode(this.f444637d)) * 31) + Long.hashCode(this.f444638e);
    }

    public String toString() {
        return "ConvInfo(talker=" + this.f444634a + ", startTime=" + this.f444635b + ", endTime=" + this.f444636c + ", estimatedSize=" + this.f444637d + ", fullDiffOff=" + this.f444638e + ')';
    }
}
