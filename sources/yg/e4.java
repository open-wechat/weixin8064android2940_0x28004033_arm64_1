package yg;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class e4 extends a {

    /* renamed from: b, reason: collision with root package name */
    public final d4 f436362b = new d4();

    /* renamed from: c, reason: collision with root package name */
    public dh.l2 f436363c;

    @Override // yg.e3
    public int b() {
        return Integer.MIN_VALUE;
    }

    @Override // yg.a, yg.e3
    public void c() {
        super.c();
        if (this.f436284a.f423264d.f423227q) {
            a4 a4Var = new a4(this);
            this.f436363c = a4Var;
            List list = dh.m2.f211406a;
            synchronized (dh.m2.class) {
                List list2 = dh.m2.f211406a;
                if (((ArrayList) list2).contains(a4Var)) {
                    return;
                }
                ((ArrayList) list2).add(a4Var);
                if (!dh.m2.f211407b && !((ArrayList) list2).isEmpty()) {
                    vi.j.c("Matrix.battery.WifiHooker", "checkHook hookRet:%b", Boolean.valueOf(dh.m2.f211408c.a()));
                    dh.m2.f211407b = true;
                }
            }
        }
    }

    @Override // yg.a, yg.e3
    public void e() {
        super.e();
        dh.l2 l2Var = this.f436363c;
        List list = dh.m2.f211406a;
        synchronized (dh.m2.class) {
            if (l2Var != null) {
                List list2 = dh.m2.f211406a;
                ((ArrayList) list2).remove(l2Var);
                if (dh.m2.f211407b && ((ArrayList) list2).isEmpty()) {
                    vi.j.c("Matrix.battery.WifiHooker", "checkUnHook unHookRet:%b", Boolean.valueOf(dh.m2.f211408c.b()));
                    dh.m2.f211407b = false;
                }
            }
        }
        d4 d4Var = this.f436362b;
        d4Var.f436356a = 0;
        d4Var.f436357b = 0;
    }

    @Override // yg.a
    public String i() {
        return "Matrix.battery.WifiMonitorFeature";
    }
}
