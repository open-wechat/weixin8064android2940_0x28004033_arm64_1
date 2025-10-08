package yg;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class m2 extends a {

    /* renamed from: b, reason: collision with root package name */
    public final l2 f436450b = new l2();

    /* renamed from: c, reason: collision with root package name */
    public dh.y0 f436451c;

    @Override // yg.e3
    public int b() {
        return Integer.MIN_VALUE;
    }

    @Override // yg.a, yg.e3
    public void c() {
        super.c();
        if (this.f436284a.f423264d.f423227q) {
            i2 i2Var = new i2(this);
            this.f436451c = i2Var;
            List list = dh.z0.f211479a;
            synchronized (dh.z0.class) {
                List list2 = dh.z0.f211479a;
                if (((ArrayList) list2).contains(i2Var)) {
                    return;
                }
                ((ArrayList) list2).add(i2Var);
                if (!dh.z0.f211480b && !((ArrayList) list2).isEmpty()) {
                    vi.j.c("Matrix.battery.LocationHooker", "checkHook hookRet:%b", Boolean.valueOf(dh.z0.f211481c.a()));
                    dh.z0.f211480b = true;
                }
            }
        }
    }

    @Override // yg.a, yg.e3
    public void e() {
        super.e();
        dh.y0 y0Var = this.f436451c;
        List list = dh.z0.f211479a;
        synchronized (dh.z0.class) {
            if (y0Var != null) {
                List list2 = dh.z0.f211479a;
                ((ArrayList) list2).remove(y0Var);
                if (dh.z0.f211480b && ((ArrayList) list2).isEmpty()) {
                    vi.j.c("Matrix.battery.LocationHooker", "checkUnHook unHookRet:%b", Boolean.valueOf(dh.z0.f211481c.b()));
                    dh.z0.f211480b = false;
                }
            }
        }
        this.f436450b.f436434a = 0;
    }

    @Override // yg.a
    public String i() {
        return "Matrix.battery.LocationMonitorFeature";
    }
}
