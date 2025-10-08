package zv0;

import com.tencent.mm.autogen.events.FMessageConversationStateOpEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import dl.j9;
import yv0.w;

/* loaded from: classes7.dex */
public class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        FMessageConversationStateOpEvent fMessageConversationStateOpEvent = (FMessageConversationStateOpEvent) iEvent;
        fMessageConversationStateOpEvent.f51573g.getClass();
        j9 j9Var = fMessageConversationStateOpEvent.f51573g;
        String str = j9Var.f213264b;
        int i16 = j9Var.f213263a;
        if (i16 == 2) {
            w.aa().m1(str, 2);
        } else if (i16 == 1) {
            w.aa().m1(str, 1);
        } else {
            w.aa().m1(str, 0);
        }
        fMessageConversationStateOpEvent.f51574h.getClass();
        return false;
    }
}
