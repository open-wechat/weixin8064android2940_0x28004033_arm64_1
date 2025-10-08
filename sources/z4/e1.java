package z4;

/* loaded from: classes12.dex */
public final class e1 {

    /* renamed from: a, reason: collision with root package name */
    public y0 f441463a;

    /* renamed from: b, reason: collision with root package name */
    public y0 f441464b;

    /* renamed from: c, reason: collision with root package name */
    public y0 f441465c;

    /* renamed from: d, reason: collision with root package name */
    public z0 f441466d;

    /* renamed from: e, reason: collision with root package name */
    public z0 f441467e;

    public e1() {
        x0 x0Var = x0.f441807c;
        this.f441463a = x0Var;
        this.f441464b = x0Var;
        this.f441465c = x0Var;
        z0 z0Var = z0.f441846d;
        this.f441466d = z0.f441846d;
    }

    public final y0 a(y0 y0Var, y0 y0Var2, y0 y0Var3, y0 y0Var4) {
        return y0Var4 == null ? y0Var3 : (!(y0Var instanceof w0) || ((y0Var2 instanceof x0) && (y0Var4 instanceof x0)) || (y0Var4 instanceof v0)) ? y0Var4 : y0Var;
    }

    public final boolean b(a1 type, boolean z16, y0 state) {
        boolean zB;
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(state, "state");
        if (z16) {
            z0 z0Var = this.f441467e;
            z0 z0VarC = (z0Var != null ? z0Var : z0.f441846d).c(type, state);
            this.f441467e = z0VarC;
            zB = kotlin.jvm.internal.o.b(z0VarC, z0Var);
        } else {
            z0 z0Var2 = this.f441466d;
            z0 z0VarC2 = z0Var2.c(type, state);
            this.f441466d = z0VarC2;
            zB = kotlin.jvm.internal.o.b(z0VarC2, z0Var2);
        }
        boolean z17 = !zB;
        y0 y0Var = this.f441463a;
        y0 y0Var2 = this.f441466d.f441847a;
        z0 z0Var3 = this.f441467e;
        this.f441463a = a(y0Var, y0Var2, y0Var2, z0Var3 != null ? z0Var3.f441847a : null);
        y0 y0Var3 = this.f441464b;
        z0 z0Var4 = this.f441466d;
        y0 y0Var4 = z0Var4.f441847a;
        z0 z0Var5 = this.f441467e;
        this.f441464b = a(y0Var3, y0Var4, z0Var4.f441848b, z0Var5 != null ? z0Var5.f441848b : null);
        y0 y0Var5 = this.f441465c;
        z0 z0Var6 = this.f441466d;
        y0 y0Var6 = z0Var6.f441847a;
        z0 z0Var7 = this.f441467e;
        this.f441465c = a(y0Var5, y0Var6, z0Var6.f441849c, z0Var7 != null ? z0Var7.f441849c : null);
        return z17;
    }

    public final a0 c() {
        return new a0(this.f441463a, this.f441464b, this.f441465c, this.f441466d, this.f441467e);
    }
}
