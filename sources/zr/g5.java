package zr;

import com.tencent.mm.autogen.events.MsgInsertWithNewContactEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes7.dex */
public class g5 extends com.tencent.mm.sdk.event.n {
    public g5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        MsgInsertWithNewContactEvent msgInsertWithNewContactEvent = (MsgInsertWithNewContactEvent) iEvent;
        if (rg0.j1.a()) {
            com.tencent.mm.storage.d3 d3Var = msgInsertWithNewContactEvent.f51845g.f214470a;
            if (com.tencent.mm.storage.d3.z3(d3Var.h1())) {
                d3Var.l3(0);
                com.tencent.mm.plugin.appbrand.config.p.o(d3Var.h1());
            }
        }
        return false;
    }
}
