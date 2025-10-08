package zr;

import com.tencent.mm.autogen.events.FetchAppBrandInfoForMusicEvent;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.event.IEvent;
import dl.la;

/* loaded from: classes8.dex */
public class x4 extends com.tencent.mm.sdk.event.n {
    public x4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        FetchAppBrandInfoForMusicEvent fetchAppBrandInfoForMusicEvent = (FetchAppBrandInfoForMusicEvent) iEvent;
        if (!rg0.j1.a()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreAppBrand", "FetchAppBrandInfoForMusicEvent callback", null);
        la laVar = fetchAppBrandInfoForMusicEvent.f51601g;
        com.tencent.mm.plugin.appbrand.media.music.h hVar = com.tencent.mm.plugin.appbrand.media.music.f.f80824a;
        laVar.f213492a = hVar.f80825a;
        laVar.f213493b = hVar.f80832h;
        laVar.f213494c = hVar.f80831g;
        laVar.f213495d = hVar.f80830f;
        h9.Pa().G1(fetchAppBrandInfoForMusicEvent.f51601g.f213493b, "roundedSquareIconURL", "brandIconURL", "bigHeadURL");
        return true;
    }
}
