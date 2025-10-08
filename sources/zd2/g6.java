package zd2;

/* loaded from: classes.dex */
public final class g6 {

    /* renamed from: a, reason: collision with root package name */
    public final h6 f443805a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.a f443806b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.a f443807c;

    /* renamed from: d, reason: collision with root package name */
    public kotlinx.coroutines.e1 f443808d;

    public g6(h6 state, di5.a showBlock, di5.a timeOutBlock, kotlinx.coroutines.e1 e1Var, int i16, kotlin.jvm.internal.i iVar) {
        e1Var = (i16 & 8) != 0 ? null : e1Var;
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(showBlock, "showBlock");
        kotlin.jvm.internal.o.g(timeOutBlock, "timeOutBlock");
        this.f443805a = state;
        this.f443806b = showBlock;
        this.f443807c = timeOutBlock;
        this.f443808d = e1Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g6)) {
            return false;
        }
        g6 g6Var = (g6) obj;
        return this.f443805a == g6Var.f443805a && kotlin.jvm.internal.o.b(this.f443806b, g6Var.f443806b) && kotlin.jvm.internal.o.b(this.f443807c, g6Var.f443807c) && kotlin.jvm.internal.o.b(this.f443808d, g6Var.f443808d);
    }

    public int hashCode() {
        int iHashCode = ((((this.f443805a.hashCode() * 31) + this.f443806b.hashCode()) * 31) + this.f443807c.hashCode()) * 31;
        kotlinx.coroutines.e1 e1Var = this.f443808d;
        return iHashCode + (e1Var == null ? 0 : e1Var.hashCode());
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("state: ");
        h6 h6Var = this.f443805a;
        sb6.append(h6Var.f443826d);
        sb6.append(" priority: ");
        sb6.append(h6Var.f443827e);
        sb6.append(" lockJob: ");
        kotlinx.coroutines.e1 e1Var = this.f443808d;
        sb6.append(e1Var != null ? Boolean.valueOf(e1Var.a()) : null);
        return sb6.toString();
    }
}
