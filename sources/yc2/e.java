package yc2;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f433835a;

    public e(int i16) {
        this.f433835a = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f433835a == ((e) obj).f433835a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f433835a);
    }

    public String toString() {
        return "DeviceMonitorResult(cpuLoad=" + this.f433835a + ')';
    }
}
