package z4;

/* loaded from: classes12.dex */
public final class x0 extends y0 {

    /* renamed from: b, reason: collision with root package name */
    public static final x0 f441806b = new x0(true);

    /* renamed from: c, reason: collision with root package name */
    public static final x0 f441807c = new x0(false);

    public x0(boolean z16) {
        super(z16, null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof x0) {
            if (this.f441829a == ((x0) obj).f441829a) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f441829a);
    }

    public String toString() {
        return "NotLoading(endOfPaginationReached=" + this.f441829a + ')';
    }
}
