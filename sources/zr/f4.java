package zr;

import com.tencent.mm.autogen.events.AppBrandSetServiceUnreadCountEvent;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class f4 extends com.tencent.mm.sdk.event.n {
    public f4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        AppBrandSetServiceUnreadCountEvent appBrandSetServiceUnreadCountEvent = (AppBrandSetServiceUnreadCountEvent) iEvent;
        if (rg0.j1.a() && !x8.K0(appBrandSetServiceUnreadCountEvent.f51331g.f214613a)) {
            String str = appBrandSetServiceUnreadCountEvent.f51331g.f214613a;
            h9.ya().x2(str + "_unreadCount", "0");
            com.tencent.mm.plugin.appbrand.ipc.j0.a(h21.q3.d(str), 0);
        }
        return false;
    }
}
