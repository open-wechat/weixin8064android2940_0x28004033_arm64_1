package yg;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class d2 extends a {

    /* renamed from: b */
    public x1 f436350b;

    /* renamed from: c */
    public List f436351c = Collections.emptyList();

    /* renamed from: d */
    public final Runnable f436352d = new o1(this);

    @Override // yg.a, yg.e3
    public void a(boolean z16) {
        super.a(z16);
    }

    @Override // yg.e3
    public int b() {
        return Integer.MAX_VALUE;
    }

    @Override // yg.a, yg.e3
    public void c() {
        super.c();
        dh.f2 f2Var = new dh.f2(String.valueOf(dh.m.r(this.f436284a.d())));
        synchronized ("Matrix.battery.DeviceStatusMonitorFeature") {
            ArrayList arrayList = new ArrayList();
            this.f436351c = arrayList;
            arrayList.add(0, f2Var);
        }
        x1 x1Var = this.f436350b;
        x1Var.f436541d = new p1(this);
        if (x1Var.f436539b) {
            return;
        }
        this.f436284a.d();
        if (x1Var.f436539b) {
            return;
        }
        if (!wg.t.o()) {
            throw new IllegalStateException("BatteryEventDelegate is not yet init!");
        }
        x1Var.f436540c = new y1(x1Var, true);
        boolean zD = wg.t.k().c().d();
        x1Var.f436541d.accept(Integer.valueOf(zD ? 1 : 2));
        x1Var.f436538a = zD;
        wg.t.k().b(x1Var.f436540c);
        x1Var.f436539b = true;
    }

    @Override // yg.a, yg.e3
    public void e() {
        super.e();
        x1 x1Var = this.f436350b;
        if (x1Var.f436539b) {
            try {
                if (x1Var.f436540c != null && wg.t.o()) {
                    wg.t.k().p(x1Var.f436540c);
                }
            } catch (Throwable unused) {
            }
            x1Var.f436539b = false;
        }
    }

    @Override // yg.a, yg.e3
    public void h(xg.f0 f0Var) {
        super.h(f0Var);
        this.f436350b = new x1();
    }

    @Override // yg.a
    public String i() {
        return "Matrix.battery.DeviceStatusMonitorFeature";
    }

    public t1 k(Context context) {
        int iL;
        t1 t1Var = new t1();
        this.f436284a.getClass();
        try {
            iL = dh.m.l(context);
            vi.j.c("Matrix.battery.BatteryMonitorCore", "onGetTemperature, battery = " + iL, new Object[0]);
        } catch (Throwable th6) {
            vi.j.d("Matrix.battery.BatteryMonitorCore", th6, "#currentBatteryTemperature error", new Object[0]);
            iL = -1;
        }
        t1Var.f436498d = x2.b(Integer.valueOf(iL));
        return t1Var;
    }

    public w1 l(int[] iArr) {
        w1 w1Var = new w1();
        ArrayList arrayList = new ArrayList();
        for (int i16 : iArr) {
            arrayList.add(x2.b(Integer.valueOf(i16)));
        }
        y2 y2Var = new y2();
        y2Var.f436550a = arrayList;
        w1Var.f436528d = y2Var;
        return w1Var;
    }

    public a2 m(long j16) {
        try {
            dh.i2 i2VarA = dh.j2.a(this.f436351c, j16, 10L, new q1(this));
            a2 a2Var = new a2();
            a2Var.f436355c = i2VarA.f211377c;
            a2Var.f436289d = x2.b(Long.valueOf(i2VarA.f211375a));
            a2Var.f436290e = x2.b(Long.valueOf(i2VarA.a("1")));
            a2Var.f436291f = x2.b(Long.valueOf(i2VarA.a("2")));
            a2Var.f436292g = x2.b(Long.valueOf(i2VarA.a("3")));
            a2Var.f436293h = x2.b(Long.valueOf(i2VarA.a("4")));
            return a2Var;
        } catch (Throwable th6) {
            vi.j.f("Matrix.battery.DeviceStatusMonitorFeature", "configureSnapshot fail: " + th6.getMessage(), new Object[0]);
            a2 a2Var2 = new a2();
            a2Var2.f436355c = false;
            return a2Var2;
        }
    }
}
