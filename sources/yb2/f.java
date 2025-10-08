package yb2;

import com.tencent.mm.sdk.platformtools.m2;
import qb2.de;
import qb2.nc;

/* loaded from: classes3.dex */
public abstract class f implements Runnable {

    /* renamed from: d */
    public final de f433613d = new de("activeMicHeartBeat", null, this, 2, null);

    public final void a(long j16) {
        m2.j("LoopTask", "startTaskLoop delay: " + j16 + " task: activeMicHeartBeat", null);
        this.f433613d.c(Long.valueOf(j16));
    }

    @Override // java.lang.Runnable
    public void run() {
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        if (eVar != null) {
            e.f433609g.a(eVar, e.f433610h ? 1 : 0, (e) this);
            e.f433610h = false;
        }
    }
}
