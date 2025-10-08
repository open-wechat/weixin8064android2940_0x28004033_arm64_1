package yg;

import java.util.HashMap;

/* loaded from: classes11.dex */
public class e0 implements dh.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ bh.h f436359a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f436360b;

    public e0(c1 c1Var, bh.h hVar) {
        this.f436360b = c1Var;
        this.f436359a = hVar;
    }

    @Override // dh.u0
    public Object apply(Object obj) {
        c3 c3Var = (c3) obj;
        d3 d3Var = (d3) ((HashMap) this.f436360b.f436310b).get(bh.g.class);
        if (d3Var instanceof bh.g) {
            vi.j.c("Matrix.battery.CompositeMonitors", "onAcc " + c3Var.f436336g + " " + c3Var.f436330a, new Object[0]);
            ((bh.g) d3Var).b(this.f436359a.k());
        }
        return c3.f436329o;
    }
}
