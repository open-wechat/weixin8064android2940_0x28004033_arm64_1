package yg;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f436296d;

    public b(g gVar) {
        this.f436296d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f436296d;
        synchronized (gVar.f436383e) {
            for (int i16 = 0; i16 < gVar.f436383e.size(); i16++) {
                List list = (List) gVar.f436383e.valueAt(i16);
                if (list != null && list.size() > gVar.f436387i) {
                    dh.j2.b(list);
                }
            }
        }
        if (((ArrayList) gVar.f436380b).size() > gVar.f436387i) {
            vi.j.f("Matrix.battery.AbsTaskMonitorFeature", "cooling task jiffies list, before = " + ((ArrayList) gVar.f436380b).size(), new Object[0]);
            List listN = gVar.n(0L);
            gVar.l();
            vi.j.f("Matrix.battery.AbsTaskMonitorFeature", "cooling task jiffies list, after = " + ((ArrayList) gVar.f436380b).size(), new Object[0]);
            vi.j.f("Matrix.battery.AbsTaskMonitorFeature", "report task jiffies list overheat", new Object[0]);
            gVar.s(listN);
        }
    }
}
