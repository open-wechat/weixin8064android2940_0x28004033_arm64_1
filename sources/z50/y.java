package z50;

import com.tencent.mm.autogen.events.ActivateEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes9.dex */
public class y extends com.tencent.mm.sdk.event.n {
    public y() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ActivateEvent activateEvent = (ActivateEvent) iEvent;
        if (!j1.a() || activateEvent.f51310g.f212526a) {
            return false;
        }
        ea3.b bVar = new ea3.b();
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_MUSIO_LAST_SCAN_MUSIC_FILE_TIME_LONG;
        long jLongValue = ((Long) r2VarD.m(y2Var, 0L)).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - jLongValue < y93.b.f433240c.longValue()) {
            m2.e("MicroMsg.PieceCacheCleanController", "don't scanMusic because the time is in one day", null);
            return false;
        }
        j1.u().d().x(y2Var, Long.valueOf(jCurrentTimeMillis));
        ot4.d.c(new ea3.a(bVar), "ScanMusicThread", 1);
        return false;
    }
}
