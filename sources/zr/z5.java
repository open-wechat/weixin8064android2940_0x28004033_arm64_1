package zr;

import com.tencent.mm.autogen.events.AppBrandNotifyMessageStatusChangedEvent;
import com.tencent.mm.autogen.events.UpdateAppBrandNotifyMessageEvent;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.event.IEvent;
import dl.oz;

/* loaded from: classes7.dex */
public class z5 extends com.tencent.mm.sdk.event.n {
    public z5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        UpdateAppBrandNotifyMessageEvent updateAppBrandNotifyMessageEvent = (UpdateAppBrandNotifyMessageEvent) iEvent;
        if (!rg0.j1.a()) {
            return false;
        }
        boolean zBooleanValue = Boolean.valueOf(h9.ya().G0(h21.d1.a(updateAppBrandNotifyMessageEvent.f52251g.f213797a), "true")).booleanValue();
        oz ozVar = updateAppBrandNotifyMessageEvent.f52251g;
        if (zBooleanValue == ozVar.f213798b) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreAppBrand", "update with same value, appId:%s", ozVar.f213797a);
        } else {
            h9.ya().x2(h21.d1.a(ozVar.f213797a), Boolean.toString(ozVar.f213798b));
            AppBrandNotifyMessageStatusChangedEvent appBrandNotifyMessageStatusChangedEvent = new AppBrandNotifyMessageStatusChangedEvent();
            String str = ozVar.f213797a;
            dl.v vVar = appBrandNotifyMessageStatusChangedEvent.f51328g;
            vVar.f214307a = str;
            vVar.f214308b = ozVar.f213798b;
            appBrandNotifyMessageStatusChangedEvent.e();
        }
        return true;
    }
}
