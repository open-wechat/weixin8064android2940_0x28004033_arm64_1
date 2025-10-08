package z50;

import com.tencent.mm.autogen.events.BannerOnInitEvent;
import com.tencent.mm.autogen.events.BannerToAddEvent;
import com.tencent.mm.sdk.event.IEvent;
import rg0.j1;

/* loaded from: classes7.dex */
public class b0 extends com.tencent.mm.sdk.event.n {
    public b0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        BannerOnInitEvent bannerOnInitEvent = (BannerOnInitEvent) iEvent;
        if (!j1.a()) {
            return false;
        }
        BannerToAddEvent bannerToAddEvent = new BannerToAddEvent();
        bannerToAddEvent.f51345g.f213802c = new com.tencent.mm.plugin.music.ui.j(bannerOnInitEvent.f51344g.f213729a);
        bannerToAddEvent.e();
        return false;
    }
}
