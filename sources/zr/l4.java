package zr;

import com.tencent.mm.autogen.events.CollectAppBrandDesktopShortcutInfoEvent;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class l4 extends com.tencent.mm.sdk.event.n {
    public l4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        h21.b5 b5VarG1;
        CollectAppBrandDesktopShortcutInfoEvent collectAppBrandDesktopShortcutInfoEvent = (CollectAppBrandDesktopShortcutInfoEvent) iEvent;
        if (!rg0.j1.a()) {
            return false;
        }
        if (!x8.K0(collectAppBrandDesktopShortcutInfoEvent.f51415g.f212991a) && rg0.j1.b().f345558p && (b5VarG1 = h9.Pa().G1(collectAppBrandDesktopShortcutInfoEvent.f51415g.f212991a, "roundedSquareIconURL", "brandIconURL", "bigHeadURL", "appId", "nickname")) != null) {
            dl.i3 i3Var = collectAppBrandDesktopShortcutInfoEvent.f51416h;
            i3Var.f213125b = new String[]{b5VarG1.field_roundedSquareIconURL, b5VarG1.field_brandIconURL, b5VarG1.field_bigHeadURL};
            i3Var.f213124a = b5VarG1.field_nickname;
        }
        return true;
    }
}
