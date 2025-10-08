package yg;

import android.os.Build;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class b0 extends a {

    /* renamed from: b, reason: collision with root package name */
    public final a0 f436297b = new a0();

    /* renamed from: c, reason: collision with root package name */
    public dh.q f436298c;

    @Override // yg.e3
    public int b() {
        return Integer.MIN_VALUE;
    }

    @Override // yg.a, yg.e3
    public void c() {
        super.c();
        if (Build.VERSION.SDK_INT < 26) {
            vi.j.f("Matrix.battery.BlueToothMonitorFeature", "only support >= android 8.0 for the moment", new Object[0]);
            return;
        }
        xg.a0 a0Var = this.f436284a.f423264d;
        if (a0Var.f423227q || (a0Var.f423228r & 1) == 1) {
            x xVar = new x(this);
            this.f436298c = xVar;
            List list = dh.r.f211431a;
            synchronized (dh.r.class) {
                List list2 = dh.r.f211431a;
                if (((ArrayList) list2).contains(xVar)) {
                    return;
                }
                ((ArrayList) list2).add(xVar);
                if (!dh.r.f211432b && !((ArrayList) list2).isEmpty()) {
                    vi.j.c("Matrix.battery.BluetoothHooker", "checkHook hookRet:%b", Boolean.valueOf(dh.r.f211433c.a()));
                    dh.r.f211432b = true;
                }
            }
        }
    }

    @Override // yg.a, yg.e3
    public void e() {
        super.e();
        dh.q qVar = this.f436298c;
        List list = dh.r.f211431a;
        synchronized (dh.r.class) {
            if (qVar != null) {
                List list2 = dh.r.f211431a;
                ((ArrayList) list2).remove(qVar);
                if (dh.r.f211432b && ((ArrayList) list2).isEmpty()) {
                    vi.j.c("Matrix.battery.BluetoothHooker", "checkUnHook unHookRet:%b", Boolean.valueOf(dh.r.f211433c.b()));
                    dh.r.f211432b = false;
                }
            }
        }
        a0 a0Var = this.f436297b;
        a0Var.f436285a = 0;
        a0Var.f436286b = 0;
        a0Var.f436287c = 0;
    }

    @Override // yg.a
    public String i() {
        return "Matrix.battery.BlueToothMonitorFeature";
    }
}
