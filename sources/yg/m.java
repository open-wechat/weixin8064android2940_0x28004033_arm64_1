package yg;

import android.os.Handler;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class m extends a {

    /* renamed from: b */
    public Handler f436440b;

    /* renamed from: c */
    public final l f436441c = new l();

    /* renamed from: d */
    public dh.c f436442d;

    @Override // yg.e3
    public int b() {
        return Integer.MIN_VALUE;
    }

    @Override // yg.a, yg.e3
    public void c() {
        super.c();
        if (this.f436284a.f423264d.f423227q) {
            h hVar = new h(this);
            this.f436442d = hVar;
            boolean z16 = dh.e.f211336a;
            synchronized (dh.e.class) {
                List list = dh.e.f211338c;
                if (((ArrayList) list).contains(hVar)) {
                    return;
                }
                ((ArrayList) list).add(hVar);
                if (!dh.e.f211336a && !((ArrayList) list).isEmpty()) {
                    vi.j.c("Matrix.battery.AlarmHooker", "checkHook hookRet:%b", Boolean.valueOf(dh.e.f211337b.a()));
                    dh.e.f211336a = true;
                }
            }
        }
    }

    @Override // yg.a, yg.e3
    public void e() {
        super.e();
        dh.c cVar = this.f436442d;
        boolean z16 = dh.e.f211336a;
        synchronized (dh.e.class) {
            if (cVar != null) {
                List list = dh.e.f211338c;
                ((ArrayList) list).remove(cVar);
                if (dh.e.f211336a && ((ArrayList) list).isEmpty()) {
                    vi.j.c("Matrix.battery.AlarmHooker", "checkUnHook unHookRet:%b", Boolean.valueOf(dh.e.f211337b.b()));
                    dh.e.f211336a = false;
                }
            }
        }
        this.f436440b.removeCallbacksAndMessages(null);
        l lVar = this.f436441c;
        lVar.f436429b = 0;
        lVar.f436430c = 0;
    }

    @Override // yg.a, yg.e3
    public void h(xg.f0 f0Var) {
        super.h(f0Var);
        this.f436440b = f0Var.f423266f;
    }

    @Override // yg.a
    public String i() {
        return "Matrix.battery.AlarmMonitorFeature";
    }
}
