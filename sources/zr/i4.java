package zr;

import com.tencent.mm.autogen.events.AppBrandVoipCheckIsDeviceUsingEvent;
import com.tencent.mm.plugin.appbrand.backgroundrunning.AppBrandBackgroundRunningApp;
import com.tencent.mm.sdk.event.IEvent;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class i4 extends com.tencent.mm.sdk.event.n {
    public i4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        AppBrandVoipCheckIsDeviceUsingEvent appBrandVoipCheckIsDeviceUsingEvent = (AppBrandVoipCheckIsDeviceUsingEvent) iEvent;
        if (rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreAppBrand", "callback AppBrandVoipCheckIsDeviceUsingEvent true", null);
            if (bv4.n0.h(com.tencent.mm.plugin.appbrand.backgroundrunning.x0.class)) {
                Iterator it = ((ArrayList) ((com.tencent.mm.plugin.appbrand.backgroundrunning.b1) ((com.tencent.mm.plugin.appbrand.backgroundrunning.x0) bv4.n0.c(com.tencent.mm.plugin.appbrand.backgroundrunning.x0.class))).fa()).iterator();
                while (it.hasNext()) {
                    AppBrandBackgroundRunningApp appBrandBackgroundRunningApp = (AppBrandBackgroundRunningApp) it.next();
                    if (com.tencent.mm.plugin.appbrand.backgroundrunning.w.b(appBrandBackgroundRunningApp.f72506f, 16)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreAppBrand", "checkVoIPDeviceOccupy, already exist wxa using VOIP 1v1, appId:%s", appBrandBackgroundRunningApp.f72504d);
                        appBrandVoipCheckIsDeviceUsingEvent.f51332g.f214690b = true;
                        if (com.tencent.mm.sdk.platformtools.r4.H("" + appBrandBackgroundRunningApp.f72504d + "_wxa_voip").getBoolean("isCameraStart", false)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreAppBrand", "isCameraStart true", null);
                            appBrandVoipCheckIsDeviceUsingEvent.f51332g.f214689a = true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
