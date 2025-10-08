package z4;

/* loaded from: classes12.dex */
public final class k1 extends l1 {

    /* renamed from: d, reason: collision with root package name */
    public static final j1 f441603d = new j1(null);

    /* renamed from: a, reason: collision with root package name */
    public final a1 f441604a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f441605b;

    /* renamed from: c, reason: collision with root package name */
    public final y0 f441606c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(a1 loadType, boolean z16, y0 loadState) {
        super(null);
        kotlin.jvm.internal.o.g(loadType, "loadType");
        kotlin.jvm.internal.o.g(loadState, "loadState");
        this.f441604a = loadType;
        this.f441605b = z16;
        this.f441606c = loadState;
        if (!((loadType == a1.REFRESH && !z16 && (loadState instanceof x0) && loadState.f441829a) ? false : true)) {
            throw new IllegalArgumentException("LoadStateUpdate for local REFRESH may not set endOfPaginationReached = true".toString());
        }
        if (!f441603d.a(loadState, z16)) {
            throw new IllegalArgumentException("LoadStateUpdates cannot be used to dispatch NotLoading unless it is from remote mediator and remote mediator reached end of pagination.".toString());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        return kotlin.jvm.internal.o.b(this.f441604a, k1Var.f441604a) && this.f441605b == k1Var.f441605b && kotlin.jvm.internal.o.b(this.f441606c, k1Var.f441606c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        a1 a1Var = this.f441604a;
        int iHashCode = (a1Var != null ? a1Var.hashCode() : 0) * 31;
        boolean z16 = this.f441605b;
        int i16 = z16;
        if (z16 != 0) {
            i16 = 1;
        }
        int i17 = (iHashCode + i16) * 31;
        y0 y0Var = this.f441606c;
        return i17 + (y0Var != null ? y0Var.hashCode() : 0);
    }

    public String toString() {
        return "LoadStateUpdate(loadType=" + this.f441604a + ", fromMediator=" + this.f441605b + ", loadState=" + this.f441606c + ")";
    }
}
