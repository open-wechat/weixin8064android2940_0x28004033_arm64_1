package z03;

import com.tencent.mm.autogen.events.ExitTrackRoomEvent;
import com.tencent.mm.autogen.events.TalkRoomServerEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.x7;
import nt0.w1;
import x03.v0;
import x03.x0;

/* loaded from: classes7.dex */
public class c extends com.tencent.mm.sdk.event.n {
    public c() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        w03.a aVarC;
        ExitTrackRoomEvent exitTrackRoomEvent = (ExitTrackRoomEvent) iEvent;
        m2.j("ExitTrackRoomListener", "exit track trackMgr:%s event:%s", ((v0) xv0.d.b()).f419290u, exitTrackRoomEvent.f51535g.f214558a);
        x03.j0.sa().f();
        w03.b bVar = ((x0) xv0.d.a()).f419305b;
        if (!x8.K0(bVar != null ? bVar.f388253e : "")) {
            x03.j0.sa().a(1);
            TalkRoomServerEvent talkRoomServerEvent = new TalkRoomServerEvent();
            talkRoomServerEvent.f52222g.f213550b = true;
            talkRoomServerEvent.e();
        }
        x7 x7Var = exitTrackRoomEvent.f51535g;
        if (x8.K0(x7Var.f214558a) || (aVarC = x03.j0.ya().c(x7Var.f214558a)) == null) {
            return false;
        }
        aVarC.f388247e.remove(w1.s());
        x03.j0.ya().g(x7Var.f214558a, aVarC.f388247e, aVarC.f388249g, aVarC.f388248f, aVarC.f388250h, null, null);
        if (wv0.l.a() == null) {
            return false;
        }
        ((u34.t) wv0.l.a()).g(x7Var.f214558a, null, null, null, 1);
        return false;
    }
}
