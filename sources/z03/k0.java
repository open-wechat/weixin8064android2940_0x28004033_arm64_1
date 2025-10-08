package z03;

import com.tencent.mm.autogen.events.LocServForNoteEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes5.dex */
public class k0 extends com.tencent.mm.sdk.event.n {
    public k0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        LocServForNoteEvent locServForNoteEvent = (LocServForNoteEvent) iEvent;
        if (!(locServForNoteEvent instanceof LocServForNoteEvent)) {
            return false;
        }
        locServForNoteEvent.f51826g.getClass();
        locServForNoteEvent.f51826g.getClass();
        throw null;
    }
}
