package z03;

import com.tencent.mm.autogen.events.ResumeOrPauseTrackRoomEvent;
import com.tencent.mm.sdk.event.IEvent;
import x03.v0;

/* loaded from: classes13.dex */
public class o0 extends com.tencent.mm.sdk.event.n {
    public o0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (((ResumeOrPauseTrackRoomEvent) iEvent).f52056g.f214777a) {
            if (!x03.j0.sa().b() || !x03.j0.sa().f419292w) {
                return false;
            }
            x03.j0.sa().e();
            return false;
        }
        if (!x03.j0.sa().b()) {
            return false;
        }
        v0 v0VarSa = x03.j0.sa();
        v0VarSa.f419292w = true;
        ru0.e eVar = v0VarSa.f419278f;
        if (eVar != null) {
            ((ru0.p) eVar).k(v0VarSa.G);
        }
        x03.f0 f0Var = v0VarSa.f419279g;
        if (f0Var == null) {
            return false;
        }
        f0Var.c(v0VarSa.H);
        return false;
    }
}
