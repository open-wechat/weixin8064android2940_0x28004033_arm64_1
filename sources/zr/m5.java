package zr;

import com.tencent.mm.autogen.events.ReceiveMsgEvent;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public class m5 extends com.tencent.mm.sdk.event.n {
    public m5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        i8 i8Var;
        ReceiveMsgEvent receiveMsgEvent = (ReceiveMsgEvent) iEvent;
        if (rg0.j1.a() && (i8Var = receiveMsgEvent.f52002g.f214593a) != null) {
            String strV0 = i8Var.V0();
            if (com.tencent.mm.storage.d3.z3(strV0)) {
                int iO = x8.O(h9.ya().G0(strV0 + "_unreadCount", "0"), 0) + 1;
                h9.ya().x2(strV0 + "_unreadCount", iO + "");
                com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p(strV0);
                com.tencent.mm.plugin.appbrand.ipc.j0.a(h21.q3.d(strV0), p3VarP != null ? p3VarP.g1() : 0);
            }
        }
        return false;
    }
}
