package yd4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f434991d;

    public h(n nVar) {
        this.f434991d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.voipcs.VoipCSViewManager", "dismiss button", null);
        n nVar = this.f434991d;
        if (nVar.f434999d.isFinishing()) {
            return;
        }
        nVar.f435001f.setVisibility(8);
        nVar.f435002g.setVisibility(8);
        nVar.f435003h.setVisibility(8);
        nVar.j(8);
        nVar.k(false);
    }
}
