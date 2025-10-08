package zr;

import android.os.Looper;
import com.tencent.mm.autogen.events.SaveLocationForAppBrandReportEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ns;

/* loaded from: classes8.dex */
public class q5 extends com.tencent.mm.sdk.event.n {
    public q5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SaveLocationForAppBrandReportEvent saveLocationForAppBrandReportEvent = (SaveLocationForAppBrandReportEvent) iEvent;
        ns nsVar = saveLocationForAppBrandReportEvent.f52070g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StaticOnSaveLocationForAppBrandReportEvent", "event.data.appId:%s, event.data.username:%s", nsVar.f213701a, nsVar.f213702b);
        ns nsVar2 = saveLocationForAppBrandReportEvent.f52070g;
        if (x8.K0(nsVar2.f213701a) && !x8.K0(nsVar2.f213702b)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StaticOnSaveLocationForAppBrandReportEvent", "getAppIdByUsername get appId again", null);
            nsVar2.f213701a = h21.q3.d(nsVar2.f213702b);
        }
        if (x8.K0(nsVar2.f213701a)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StaticOnSaveLocationForAppBrandReportEvent", "appId is null, delay to report location", null);
            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).postDelayed(new p5(this, saveLocationForAppBrandReportEvent), 5000L);
            return true;
        }
        com.tencent.mm.plugin.appbrand.location.a.f80601a.a(saveLocationForAppBrandReportEvent);
        com.tencent.mm.plugin.appbrand.location.b.b(nsVar2.f213701a);
        return true;
    }
}
