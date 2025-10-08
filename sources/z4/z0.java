package z4;

/* loaded from: classes12.dex */
public final class z0 {

    /* renamed from: d, reason: collision with root package name */
    public static final z0 f441846d;

    /* renamed from: a, reason: collision with root package name */
    public final y0 f441847a;

    /* renamed from: b, reason: collision with root package name */
    public final y0 f441848b;

    /* renamed from: c, reason: collision with root package name */
    public final y0 f441849c;

    static {
        x0 x0Var = x0.f441807c;
        f441846d = new z0(x0Var, x0Var, x0Var);
    }

    public z0(y0 refresh, y0 prepend, y0 append) {
        kotlin.jvm.internal.o.g(refresh, "refresh");
        kotlin.jvm.internal.o.g(prepend, "prepend");
        kotlin.jvm.internal.o.g(append, "append");
        this.f441847a = refresh;
        this.f441848b = prepend;
        this.f441849c = append;
    }

    public static z0 a(z0 z0Var, y0 refresh, y0 prepend, y0 append, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            refresh = z0Var.f441847a;
        }
        if ((i16 & 2) != 0) {
            prepend = z0Var.f441848b;
        }
        if ((i16 & 4) != 0) {
            append = z0Var.f441849c;
        }
        z0Var.getClass();
        kotlin.jvm.internal.o.g(refresh, "refresh");
        kotlin.jvm.internal.o.g(prepend, "prepend");
        kotlin.jvm.internal.o.g(append, "append");
        return new z0(refresh, prepend, append);
    }

    public final y0 b(a1 loadType) {
        kotlin.jvm.internal.o.g(loadType, "loadType");
        int iOrdinal = loadType.ordinal();
        if (iOrdinal == 0) {
            return this.f441847a;
        }
        if (iOrdinal == 1) {
            return this.f441848b;
        }
        if (iOrdinal == 2) {
            return this.f441849c;
        }
        throw new oh5.j();
    }

    public final z0 c(a1 loadType, y0 newState) {
        kotlin.jvm.internal.o.g(loadType, "loadType");
        kotlin.jvm.internal.o.g(newState, "newState");
        int iOrdinal = loadType.ordinal();
        if (iOrdinal == 0) {
            return a(this, newState, null, null, 6, null);
        }
        if (iOrdinal == 1) {
            return a(this, null, newState, null, 5, null);
        }
        if (iOrdinal == 2) {
            return a(this, null, null, newState, 3, null);
        }
        throw new oh5.j();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return kotlin.jvm.internal.o.b(this.f441847a, z0Var.f441847a) && kotlin.jvm.internal.o.b(this.f441848b, z0Var.f441848b) && kotlin.jvm.internal.o.b(this.f441849c, z0Var.f441849c);
    }

    public int hashCode() {
        y0 y0Var = this.f441847a;
        int iHashCode = (y0Var != null ? y0Var.hashCode() : 0) * 31;
        y0 y0Var2 = this.f441848b;
        int iHashCode2 = (iHashCode + (y0Var2 != null ? y0Var2.hashCode() : 0)) * 31;
        y0 y0Var3 = this.f441849c;
        return iHashCode2 + (y0Var3 != null ? y0Var3.hashCode() : 0);
    }

    public String toString() {
        return "LoadStates(refresh=" + this.f441847a + ", prepend=" + this.f441848b + ", append=" + this.f441849c + ")";
    }
}
