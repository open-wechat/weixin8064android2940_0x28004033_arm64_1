package zr;

import com.tencent.mm.autogen.events.AppBrandGetServiceUnreadCountEvent;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class w3 extends com.tencent.mm.sdk.event.n {
    public w3() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        AppBrandGetServiceUnreadCountEvent appBrandGetServiceUnreadCountEvent = (AppBrandGetServiceUnreadCountEvent) iEvent;
        if (rg0.j1.a() && !x8.K0(appBrandGetServiceUnreadCountEvent.f51324g.f213964a)) {
            String str = appBrandGetServiceUnreadCountEvent.f51324g.f213964a;
            appBrandGetServiceUnreadCountEvent.f51325h.f214032a = x8.O(h9.ya().G0(str + "_unreadCount", "0"), 0);
        }
        return false;
    }
}
