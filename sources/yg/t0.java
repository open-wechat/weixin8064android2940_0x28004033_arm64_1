package yg;

import android.content.Context;

/* loaded from: classes11.dex */
public class t0 implements dh.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f436497a;

    public t0(c1 c1Var) {
        this.f436497a = c1Var;
    }

    @Override // dh.u0
    public Object apply(Object obj) {
        c3 c3Var = (c3) obj;
        Context context = this.f436497a.f436319k.d();
        Integer num = dh.m.f211403a;
        kotlin.jvm.internal.o.g(context, "context");
        int iN = dh.m.n(context);
        vi.j.c("Matrix.battery.CompositeMonitors", "onSampling " + c3Var.f436336g + " " + c3Var.f436330a + ", val = " + iN, new Object[0]);
        return iN == -1 ? c3.f436329o : Integer.valueOf(iN);
    }
}
