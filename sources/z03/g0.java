package z03;

import com.tencent.mm.autogen.events.FetchStreetViewUrlEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes5.dex */
public class g0 extends com.tencent.mm.sdk.event.n {
    public g0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        FetchStreetViewUrlEvent fetchStreetViewUrlEvent = (FetchStreetViewUrlEvent) iEvent;
        if (!(fetchStreetViewUrlEvent instanceof FetchStreetViewUrlEvent)) {
            return false;
        }
        fetchStreetViewUrlEvent.f51602g.getClass();
        return true;
    }
}
