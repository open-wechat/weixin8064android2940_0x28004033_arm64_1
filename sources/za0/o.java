package za0;

import bv4.n0;
import com.tencent.mm.autogen.events.JSApiOpenSpecificViewEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.th;
import l44.a0;
import mh4.l2;
import o94.u;
import org.json.JSONException;
import wq4.x96;

/* loaded from: classes7.dex */
public class o extends com.tencent.mm.sdk.event.n {
    public o() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws JSONException {
        JSApiOpenSpecificViewEvent jSApiOpenSpecificViewEvent = (JSApiOpenSpecificViewEvent) iEvent;
        if (!"TopStories/userCenter".equalsIgnoreCase(jSApiOpenSpecificViewEvent.f51790g.f214161b)) {
            return false;
        }
        boolean zIsTeenMode = ((a0) n0.c(a0.class)).isTeenMode();
        th thVar = jSApiOpenSpecificViewEvent.f51790g;
        if (zIsTeenMode) {
            ((a0) n0.c(a0.class)).b8(thVar.f214160a);
        } else {
            x96 x96Var = new x96();
            String strF = l2.f(0);
            x96Var.f414130e = strF;
            x96Var.f414131f = strF;
            x96Var.f414141s = 10802;
            u.v(thVar.f214160a, x96Var);
            jSApiOpenSpecificViewEvent.f51791h.f214251c = true;
        }
        return true;
    }
}
