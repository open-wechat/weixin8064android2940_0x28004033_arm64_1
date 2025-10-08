package zr;

import com.tencent.mm.autogen.events.SaveLocationForAppBrandReportEvent;
import dl.ns;

/* loaded from: classes8.dex */
public class p5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SaveLocationForAppBrandReportEvent f447128d;

    public p5(q5 q5Var, SaveLocationForAppBrandReportEvent saveLocationForAppBrandReportEvent) {
        this.f447128d = saveLocationForAppBrandReportEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        SaveLocationForAppBrandReportEvent saveLocationForAppBrandReportEvent = this.f447128d;
        ns nsVar = saveLocationForAppBrandReportEvent.f52070g;
        nsVar.f213701a = h21.q3.d(nsVar.f213702b);
        com.tencent.mm.plugin.appbrand.location.a.f80601a.a(saveLocationForAppBrandReportEvent);
        com.tencent.mm.plugin.appbrand.location.b.b(saveLocationForAppBrandReportEvent.f52070g.f213701a);
    }
}
