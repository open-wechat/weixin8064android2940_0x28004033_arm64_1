package z0;

import java.util.List;

/* loaded from: classes12.dex */
public final class g3 implements o2.s0 {

    /* renamed from: a, reason: collision with root package name */
    public static final g3 f440786a = new g3();

    @Override // o2.s0
    public int a(o2.u uVar, List list, int i16) {
        return o2.r0.d(this, uVar, list, i16);
    }

    @Override // o2.s0
    public o2.t0 b(o2.w0 measure, List measurables, long j16) {
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        return o2.u0.b(measure, i3.c.f(j16) ? i3.c.h(j16) : 0, i3.c.e(j16) ? i3.c.g(j16) : 0, null, f3.f440780d, 4, null);
    }

    @Override // o2.s0
    public int c(o2.u uVar, List list, int i16) {
        return o2.r0.a(this, uVar, list, i16);
    }

    @Override // o2.s0
    public int d(o2.u uVar, List list, int i16) {
        return o2.r0.c(this, uVar, list, i16);
    }

    @Override // o2.s0
    public int e(o2.u uVar, List list, int i16) {
        return o2.r0.b(this, uVar, list, i16);
    }
}
