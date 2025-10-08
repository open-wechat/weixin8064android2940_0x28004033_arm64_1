package z4;

/* loaded from: classes12.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final y0 f441395a;

    /* renamed from: b, reason: collision with root package name */
    public final y0 f441396b;

    /* renamed from: c, reason: collision with root package name */
    public final y0 f441397c;

    /* renamed from: d, reason: collision with root package name */
    public final z0 f441398d;

    /* renamed from: e, reason: collision with root package name */
    public final z0 f441399e;

    static {
        x0 x0Var = x0.f441807c;
        z0 z0Var = z0.f441846d;
        new a0(x0Var, x0Var, x0Var, z0.f441846d, null, 16, null);
    }

    public a0(y0 refresh, y0 prepend, y0 append, z0 source, z0 z0Var) {
        kotlin.jvm.internal.o.g(refresh, "refresh");
        kotlin.jvm.internal.o.g(prepend, "prepend");
        kotlin.jvm.internal.o.g(append, "append");
        kotlin.jvm.internal.o.g(source, "source");
        this.f441395a = refresh;
        this.f441396b = prepend;
        this.f441397c = append;
        this.f441398d = source;
        this.f441399e = z0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(a0.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.paging.CombinedLoadStates");
        }
        a0 a0Var = (a0) obj;
        return ((kotlin.jvm.internal.o.b(this.f441395a, a0Var.f441395a) ^ true) || (kotlin.jvm.internal.o.b(this.f441396b, a0Var.f441396b) ^ true) || (kotlin.jvm.internal.o.b(this.f441397c, a0Var.f441397c) ^ true) || (kotlin.jvm.internal.o.b(this.f441398d, a0Var.f441398d) ^ true) || (kotlin.jvm.internal.o.b(this.f441399e, a0Var.f441399e) ^ true)) ? false : true;
    }

    public int hashCode() {
        int iHashCode = ((((((this.f441395a.hashCode() * 31) + this.f441396b.hashCode()) * 31) + this.f441397c.hashCode()) * 31) + this.f441398d.hashCode()) * 31;
        z0 z0Var = this.f441399e;
        return iHashCode + (z0Var != null ? z0Var.hashCode() : 0);
    }

    public String toString() {
        return "CombinedLoadStates(refresh=" + this.f441395a + ", prepend=" + this.f441396b + ", append=" + this.f441397c + ", source=" + this.f441398d + ", mediator=" + this.f441399e + ')';
    }

    public /* synthetic */ a0(y0 y0Var, y0 y0Var2, y0 y0Var3, z0 z0Var, z0 z0Var2, int i16, kotlin.jvm.internal.i iVar) {
        this(y0Var, y0Var2, y0Var3, z0Var, (i16 & 16) != 0 ? null : z0Var2);
    }
}
