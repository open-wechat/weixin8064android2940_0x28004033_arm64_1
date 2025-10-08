package zr;

import com.tencent.mm.autogen.events.LogoutEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes8.dex */
public class d5 extends com.tencent.mm.sdk.event.n {
    public d5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        LogoutEvent logoutEvent = (LogoutEvent) iEvent;
        if (!rg0.j1.a()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreAppBrand", "logoutListener.callback(event.data.reason=%d)", Integer.valueOf(logoutEvent.f51831g.f213154a));
        int i16 = logoutEvent.f51831g.f213154a;
        if (i16 == 1 || i16 == 3) {
            com.tencent.mm.plugin.appbrand.task.s0.B().q(com.tencent.luggage.sdk.processes.c.f29147e);
        } else {
            com.tencent.mm.plugin.appbrand.task.s0.B().q(com.tencent.luggage.sdk.processes.c.f29149g);
        }
        com.tencent.mm.plugin.appbrand.app.a2.f70660d.ma("WxLogout");
        return true;
    }
}
