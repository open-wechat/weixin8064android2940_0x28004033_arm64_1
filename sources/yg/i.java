package yg;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f436404a;

    /* renamed from: b, reason: collision with root package name */
    public final long f436405b;

    /* renamed from: c, reason: collision with root package name */
    public final long f436406c;

    /* renamed from: d, reason: collision with root package name */
    public final long f436407d;

    /* renamed from: e, reason: collision with root package name */
    public final int f436408e;

    /* renamed from: f, reason: collision with root package name */
    public final long f436409f = System.currentTimeMillis();

    /* renamed from: g, reason: collision with root package name */
    public final String f436410g;

    public i(int i16, long j16, long j17, long j18, int i17, String str) {
        this.f436404a = i16;
        this.f436405b = j16;
        this.f436406c = j17;
        this.f436407d = j18;
        this.f436408e = i17;
        this.f436410g = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && i.class == obj.getClass() && hashCode() == ((i) obj).hashCode();
    }

    public String toString() {
        return "AlarmRecord{type=" + this.f436404a + ", triggerAtMillis=" + this.f436405b + ", windowMillis=" + this.f436406c + ", intervalMillis=" + this.f436407d + ", flag=" + this.f436408e + ", timeBgn=" + this.f436409f + ", stack='" + this.f436410g + "'}";
    }
}
