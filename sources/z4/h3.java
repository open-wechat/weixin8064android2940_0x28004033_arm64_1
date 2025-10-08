package z4;

/* loaded from: classes12.dex */
public final class h3 {

    /* renamed from: a, reason: collision with root package name */
    public final int f441554a;

    /* renamed from: b, reason: collision with root package name */
    public final int f441555b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f441556c;

    /* renamed from: d, reason: collision with root package name */
    public final int f441557d;

    /* renamed from: e, reason: collision with root package name */
    public final int f441558e;

    /* renamed from: f, reason: collision with root package name */
    public final int f441559f;

    public h3(int i16, int i17, boolean z16, int i18, int i19, int i26, int i27, kotlin.jvm.internal.i iVar) {
        i17 = (i27 & 2) != 0 ? i16 : i17;
        boolean z17 = true;
        z16 = (i27 & 4) != 0 ? true : z16;
        i18 = (i27 & 8) != 0 ? i16 * 3 : i18;
        i19 = (i27 & 16) != 0 ? Integer.MAX_VALUE : i19;
        i26 = (i27 & 32) != 0 ? Integer.MIN_VALUE : i26;
        this.f441554a = i16;
        this.f441555b = i17;
        this.f441556c = z16;
        this.f441557d = i18;
        this.f441558e = i19;
        this.f441559f = i26;
        if (!z16 && i17 == 0) {
            throw new IllegalArgumentException("Placeholders and prefetch are the only ways to trigger loading of more data in PagingData, so either placeholders must be enabled, or prefetch distance must be > 0.");
        }
        if (i19 == Integer.MAX_VALUE || i19 >= (i17 * 2) + i16) {
            if (i26 != Integer.MIN_VALUE && i26 <= 0) {
                z17 = false;
            }
            if (!z17) {
                throw new IllegalArgumentException("jumpThreshold must be positive to enable jumps or COUNT_UNDEFINED to disable jumping.".toString());
            }
            return;
        }
        throw new IllegalArgumentException("Maximum size must be at least pageSize + 2*prefetchDist, pageSize=" + i16 + ", prefetchDist=" + i17 + ", maxSize=" + i19);
    }
}
