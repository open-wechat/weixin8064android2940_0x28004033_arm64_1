package zr;

import com.tencent.mm.autogen.events.AppActiveEvent;
import com.tencent.mm.plugin.appbrand.appcache.q7;
import com.tencent.mm.sdk.event.IEvent;
import nt0.kc;

/* loaded from: classes8.dex */
public class t3 extends com.tencent.mm.sdk.event.n {
    public t3() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        dl.q qVar;
        AppActiveEvent appActiveEvent = (AppActiveEvent) iEvent;
        if (rg0.j1.a() && appActiveEvent != null && (qVar = appActiveEvent.f51323g) != null) {
            if (qVar.f213887a) {
                if (com.tencent.mm.sdk.platformtools.w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                    long jA = kc.a();
                    if (jA - com.tencent.mm.plugin.appbrand.backgroundfetch.h.f72419a < 900000) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "periodFetchDataWhenAppEnterForeground, too frequent", null);
                    } else {
                        com.tencent.mm.plugin.appbrand.backgroundfetch.h.f72419a = jA;
                        ((rd5.t0) rd5.t0.f344539d).p(new com.tencent.mm.plugin.appbrand.utils.m(new com.tencent.mm.plugin.appbrand.backgroundfetch.b()));
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "periodFetchDataWhenAppEnterForeground, not wifi network", null);
                }
            }
            if (!appActiveEvent.f51323g.f213887a) {
                q7.a(false, null);
                com.tencent.mm.plugin.appbrand.appusage.c1 c1VarG0 = com.tencent.mm.plugin.appbrand.appusage.c1.G0();
                c1VarG0.getClass();
                zc1.k0.a().postToWorker(new com.tencent.mm.plugin.appbrand.appusage.u0(c1VarG0));
                com.tencent.mm.plugin.appbrand.appcache.predownload.i.q();
                n11.z.i().j();
            }
        }
        return false;
    }
}
