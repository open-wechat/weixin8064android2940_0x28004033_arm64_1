package yk4;

import android.content.Intent;
import com.tencent.mm.autogen.events.ScanQrcodeKidsWatchLoginEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.a3;
import dl.zs;

/* loaded from: classes9.dex */
public class l extends n {
    public l() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ScanQrcodeKidsWatchLoginEvent scanQrcodeKidsWatchLoginEvent = (ScanQrcodeKidsWatchLoginEvent) iEvent;
        if (scanQrcodeKidsWatchLoginEvent == null) {
            return false;
        }
        Intent intent = new Intent();
        zs zsVar = scanQrcodeKidsWatchLoginEvent.f52082g;
        intent.putExtra("intent.key.login.url", zsVar.f214778a);
        intent.putExtra("intent.key.device.name", zsVar.f214779b);
        intent.setFlags(268435456);
        oq4.l.j(a3.f181960a, "kidswatch", ".ui.login.KidsWatchEntranceUI", intent, null);
        return false;
    }
}
