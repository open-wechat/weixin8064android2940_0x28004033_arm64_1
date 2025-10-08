package zr;

import com.tencent.mm.plugin.scanner.EventScanCodeSheetPreloadWxaAttrs;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class o4 extends com.tencent.mm.sdk.event.n {
    public o4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        EventScanCodeSheetPreloadWxaAttrs event = (EventScanCodeSheetPreloadWxaAttrs) iEvent;
        if (!rg0.j1.a()) {
            return false;
        }
        com.tencent.mm.plugin.appbrand.appcache.predownload.u0 u0Var = (com.tencent.mm.plugin.appbrand.appcache.predownload.u0) bv4.n0.c(com.tencent.mm.plugin.appbrand.appcache.predownload.u0.class);
        u0Var.getClass();
        kotlin.jvm.internal.o.g(event, "event");
        String str = event.f149276g;
        if (str != null && u0Var.da(str)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1342, 3);
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PreDownloadServiceExportImpl", "triggerPrefetchWeAppQRCode username:" + str + ", timestamp:" + jCurrentTimeMillis, null);
            com.tencent.mm.plugin.appbrand.appcache.predownload.k1.f71462a.a(ph5.b0.c(str), h21.w0.QRCODE, new com.tencent.mm.plugin.appbrand.appcache.predownload.t0(str, jCurrentTimeMillis));
        }
        return true;
    }
}
