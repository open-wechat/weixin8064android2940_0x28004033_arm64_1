package yd4;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class b implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f434985d;

    public b(n nVar) {
        this.f434985d = nVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        m2.j("MicroMsg.voipcs.VoipCSViewManager", "voipcs invite time out!opposite not responese", null);
        com.tencent.mm.plugin.voip_cs.model.g.aa().f167168a = 1;
        this.f434985d.e(6);
        return true;
    }
}
