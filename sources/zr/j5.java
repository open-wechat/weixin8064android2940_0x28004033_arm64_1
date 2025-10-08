package zr;

import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandNetworkChangeMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class j5 implements sg0.w {
    @Override // sg0.w
    public void onNetworkChange(int i16) {
        if (rg0.j1.a()) {
            if (com.tencent.mm.sdk.platformtools.a3.q()) {
                List listK = com.tencent.mm.plugin.appbrand.task.s0.B().k();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listK) {
                    if (!((com.tencent.mm.plugin.appbrand.task.j) obj).k()) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    com.tencent.mm.plugin.appbrand.task.j jVar = (com.tencent.mm.plugin.appbrand.task.j) it.next();
                    Iterator it5 = ((ArrayList) jVar.g()).iterator();
                    while (it5.hasNext()) {
                        com.tencent.luggage.sdk.processes.h.q(jVar, new AppBrandNetworkChangeMessage((String) it5.next()), null, 2, null);
                    }
                }
            }
            n11.z.i().j();
        }
    }
}
