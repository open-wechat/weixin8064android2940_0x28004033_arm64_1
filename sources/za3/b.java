package za3;

import com.tencent.tav.coremedia.TimeUtil;
import qp4.m1;

/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f443121a;

    /* renamed from: b, reason: collision with root package name */
    public final long f443122b;

    /* renamed from: c, reason: collision with root package name */
    public final long f443123c;

    /* renamed from: d, reason: collision with root package name */
    public final long f443124d;

    public b(int i16, long j16, long j17, long j18) {
        this.f443121a = i16;
        this.f443122b = j16;
        this.f443123c = j17;
        this.f443124d = j18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f443121a == bVar.f443121a && this.f443122b == bVar.f443122b && this.f443123c == bVar.f443123c && this.f443124d == bVar.f443124d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f443121a) * 31) + Long.hashCode(this.f443122b)) * 31) + Long.hashCode(this.f443123c)) * 31) + Long.hashCode(this.f443124d);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f443121a);
        sb6.append(": cost:");
        long j16 = this.f443124d;
        long j17 = this.f443122b;
        sb6.append(j16 - j17);
        sb6.append(" dispatchCost:");
        sb6.append(j16 - this.f443123c);
        sb6.append(" time:");
        sb6.append(m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, j17 / 1000));
        return sb6.toString();
    }
}
