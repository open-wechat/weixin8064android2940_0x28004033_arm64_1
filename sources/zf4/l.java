package zf4;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.autogen.events.OpenECardEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes10.dex */
public class l extends com.tencent.mm.sdk.event.n {
    public l() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        OpenECardEvent openECardEvent = (OpenECardEvent) iEvent;
        ((yf4.g) n0.c(yf4.g.class)).getClass();
        openECardEvent.f51941g.getClass();
        Context context = (Context) openECardEvent.f51941g.f213779a.get();
        if (context == null) {
            return false;
        }
        ag4.f.d(1, null, "WEB_DEBIT", null, context, null);
        return false;
    }
}
