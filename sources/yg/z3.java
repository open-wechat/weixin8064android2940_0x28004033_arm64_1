package yg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public final class z3 extends a {

    /* renamed from: b */
    public long f436564b;

    /* renamed from: c */
    public final Map f436565c = new ConcurrentHashMap(2);

    /* renamed from: d */
    public final y3 f436566d = new y3();

    /* renamed from: e */
    public dh.h1 f436567e;

    public static void k(z3 z3Var, String str) {
        if (z3Var.f436284a.f423264d.f423232v.contains(str)) {
            vi.j.f("Matrix.battery.WakeLockMonitorFeature", "dump wakelocks tracing for tag '" + str + "':", new Object[0]);
            for (x3 x3Var : ((ConcurrentHashMap) z3Var.f436565c).values()) {
                if (x3Var.f436544b.f436530b.equalsIgnoreCase(str)) {
                    vi.j.f("Matrix.battery.WakeLockMonitorFeature", " - " + x3Var.f436544b, new Object[0]);
                }
            }
        }
    }

    @Override // yg.e3
    public int b() {
        return Integer.MIN_VALUE;
    }

    @Override // yg.a, yg.e3
    public void c() {
        super.c();
        if (this.f436284a.f423264d.f423227q) {
            q3 q3Var = new q3(this);
            this.f436567e = q3Var;
            List list = dh.j1.f211386a;
            synchronized (dh.j1.class) {
                List list2 = dh.j1.f211386a;
                if (((ArrayList) list2).contains(q3Var)) {
                    return;
                }
                ((ArrayList) list2).add(q3Var);
                if (!dh.j1.f211387b && !((ArrayList) list2).isEmpty()) {
                    vi.j.c("Matrix.battery.PowerHooker", "checkHook hookRet:%b", Boolean.valueOf(dh.j1.f211388c.a()));
                    dh.j1.f211387b = true;
                }
            }
        }
    }

    @Override // yg.a, yg.e3
    public void e() {
        super.e();
        dh.h1 h1Var = this.f436567e;
        List list = dh.j1.f211386a;
        synchronized (dh.j1.class) {
            if (h1Var != null) {
                List list2 = dh.j1.f211386a;
                ((ArrayList) list2).remove(h1Var);
                if (dh.j1.f211387b && ((ArrayList) list2).isEmpty()) {
                    vi.j.c("Matrix.battery.PowerHooker", "checkUnHook unHookRet:%b", Boolean.valueOf(dh.j1.f211388c.b()));
                    dh.j1.f211387b = false;
                }
            }
        }
        this.f436284a.f423266f.removeCallbacksAndMessages(null);
        ((ConcurrentHashMap) this.f436565c).clear();
        y3 y3Var = this.f436566d;
        y3Var.f436552b = 0;
        y3Var.f436553c = 0L;
        y3Var.f436554d = 0;
        y3Var.f436555e = 0;
    }

    @Override // yg.a, yg.e3
    public void g(long j16) {
        super.g(j16);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f436565c;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        Iterator it = concurrentHashMap.values().iterator();
        while (it.hasNext()) {
            w3 w3Var = ((x3) it.next()).f436544b;
            if (!(w3Var.f436534f >= w3Var.f436533e) && l(w3Var.f436530b)) {
                this.f436284a.c(w3Var, j16);
            }
        }
    }

    @Override // yg.a, yg.e3
    public void h(xg.f0 f0Var) {
        super.h(f0Var);
        this.f436564b = f0Var.f423264d.f423214d;
    }

    @Override // yg.a
    public String i() {
        return "Matrix.battery.WakeLockMonitorFeature";
    }

    public final boolean l(String str) {
        return j() || !this.f436284a.f423264d.f423231u.contains(str) || this.f436284a.f423264d.f423232v.contains(str);
    }
}
