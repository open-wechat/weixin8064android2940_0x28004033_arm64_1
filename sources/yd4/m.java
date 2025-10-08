package yd4;

import com.tencent.mm.plugin.voip.video.OpenGlRender;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class m extends de5.b {

    /* renamed from: e */
    public boolean f434995e = false;

    /* renamed from: f */
    public byte[] f434996f = null;

    /* renamed from: g */
    public final /* synthetic */ n f434997g;

    public m(n nVar) {
        this.f434997g = nVar;
    }

    @Override // de5.g
    public String getKey() {
        return "VOIPCS_VideoDecode";
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        while (!this.f434995e) {
            n nVar = this.f434997g;
            if (nVar.A) {
                return;
            }
            if (this.f434996f == null) {
                this.f434996f = new byte[((com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.f166796e * com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.f166799f) * 3) / 2];
            }
            if (com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.videoDecode(this.f434996f) == 1) {
                int i16 = com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.field_remoteImgWidth;
                int i17 = com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.field_remoteImgHeight;
                if (OpenGlRender.B == 1) {
                    if (nVar.f435014v) {
                        nVar.f435011s.d(com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.f166795d1, i16, i17, 4, false);
                    } else {
                        nVar.f435013u.d(com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.f166795d1, i16, i17, 4, false);
                    }
                } else if (nVar.f435014v) {
                    nVar.f435011s.c(this.f434996f, i16, i17, 5, false, 1);
                } else {
                    nVar.f435013u.c(this.f434996f, i16, i17, 5, false, 1);
                }
            }
            try {
                Thread.sleep(20L);
            } catch (InterruptedException e16) {
                m2.n("MicroMsg.voipcs.VoipCSViewManager", e16, "", new Object[0]);
            }
        }
    }
}
