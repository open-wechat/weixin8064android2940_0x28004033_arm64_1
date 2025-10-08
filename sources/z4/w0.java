package z4;

/* loaded from: classes12.dex */
public final class w0 extends y0 {

    /* renamed from: b, reason: collision with root package name */
    public static final w0 f441797b = new w0();

    public w0() {
        super(false, null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof w0) {
            if (this.f441829a == ((w0) obj).f441829a) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f441829a);
    }

    public String toString() {
        return "Loading(endOfPaginationReached=" + this.f441829a + ')';
    }
}
