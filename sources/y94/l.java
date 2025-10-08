package y94;

import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.api.ITPPlayer;
import wq4.ma6;
import wq4.oa6;
import x94.l1;

/* loaded from: classes14.dex */
public class l implements h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f433313d;

    public l(z zVar) {
        this.f433313d = zVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) throws InterruptedException {
        boolean zV1;
        m2.j("MicroMsg.TopStory.TopStoryFSVideoContainer", "onVideoEnded", null);
        z zVar = this.f433313d;
        zVar.getFSVideoUIComponent().B2().g(str);
        zVar.getFSVideoUIComponent().q4().f421616d = 1;
        int iE1 = zVar.getFSVideoUIComponent().e1();
        m2.j("MicroMsg.TopStory.TopStoryFSVideoContainer", "clicfg_topstory_v_video_play  %s", Integer.valueOf(iE1));
        if (iE1 == 1 && zVar.getFSVideoUIComponent().j6() && (zVar.f421667z instanceof d1)) {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
            }
            ((d1) zVar.f421667z).r(true);
            m2.j("MicroMsg.TopStory.TopStoryFSVideoContainer", "VVideoAutoPlay replay succ", null);
            zV1 = true;
        } else {
            zV1 = zVar.getFSVideoUIComponent().v1(zVar.f421667z.u() + 1);
        }
        if (!zV1 && (zVar.f421667z instanceof x94.m)) {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused2) {
            }
            ((x94.m) zVar.f421667z).r(true);
        }
        zVar.N = false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        m2.j("MicroMsg.TopStory.TopStoryFSVideoContainer", "onVideoWaiting", null);
        this.f433313d.N = true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        m2.j("MicroMsg.TopStory.TopStoryFSVideoContainer", "onGetVideoSize width=%d height=%d", Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        oa6 oa6Var;
        m2.e("MicroMsg.TopStory.TopStoryFSVideoContainer", "onError errorMsg=%s what=%d extra=%d", str3, Integer.valueOf(i16), Integer.valueOf(i17));
        z zVar = this.f433313d;
        x94.z0 z0VarS4 = zVar.A.s4();
        x94.b bVar = zVar.A;
        ma6 ma6VarD = z0VarS4.d(bVar.S2());
        int iCurrentTimeMillis = 0;
        if (ma6VarD != null && ma6VarD.K != null) {
            m2.j("MicroMsg.TopStory.TopStoryFSVideoContainer", "onError, change url, errno:%s, urlListSize:%s, curUrl:%s, curVt:%s", Integer.valueOf(i16), Integer.valueOf(ma6VarD.K.size()), ma6VarD.f404803e, Integer.valueOf(ma6VarD.U));
            int i18 = 0;
            while (true) {
                if (i18 >= ma6VarD.K.size()) {
                    break;
                }
                if (ma6VarD.f404803e.equals(((oa6) ma6VarD.K.get(i18)).f406399d)) {
                    int i19 = i18 + 1;
                    if (i19 < ma6VarD.K.size() && (oa6Var = (oa6) ma6VarD.K.get(i19)) != null && !x8.K0(oa6Var.f406399d)) {
                        ma6VarD.U = oa6Var.f406400e;
                        ma6VarD.f404803e = oa6Var.f406399d;
                        m2.j("MicroMsg.TopStory.TopStoryFSVideoContainer", "onError, change url succ, nextIndex:%s, nextUrl:%s, nextVt:%s", Integer.valueOf(i19), oa6Var.f406399d, Integer.valueOf(oa6Var.f406400e));
                        oh4.b.a(17);
                        zVar.postDelayed(new k(this), 100L);
                        return;
                    }
                } else {
                    i18++;
                }
            }
        }
        bVar.s4().q(bVar.v0(), bVar.S2());
        zVar.m(zVar.getContext().getString(R.string.f49180k73, i16 + ":" + i17), zVar.getContext().getString(R.string.f49184k80));
        l1 l1VarB2 = zVar.getFSVideoUIComponent().B2();
        x94.c1 c1Var = l1VarB2.f421712b;
        if (c1Var != null && c1Var.getSessionId().equals(str)) {
            l1VarB2.m();
        }
        h94.d0.b(i16);
        j94.d dVar = zVar.getFSVideoUIComponent().q4().f421618f;
        if (dVar != null && dVar.f278700a > 0) {
            iCurrentTimeMillis = ((int) (System.currentTimeMillis() - dVar.f278700a)) / 1000;
        }
        h94.d0.d(ma6VarD, i16, str3, iCurrentTimeMillis);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        m2.j("MicroMsg.TopStory.TopStoryFSVideoContainer", "onVideoWaitingEnd", null);
        z zVar = this.f433313d;
        zVar.N = false;
        zVar.k();
        j94.d dVar = zVar.getFSVideoUIComponent().q4().f421618f;
        if (dVar == null || dVar.f278711l != 0) {
            return;
        }
        dVar.f278711l = System.currentTimeMillis() - dVar.f278700a;
        m2.j("MicroMsg.TopStory.TopStoryFSVideoContainer", "FirstLoadTime %d %d", Long.valueOf(dVar.f278708i), Long.valueOf(dVar.f278711l));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        m2.j("MicroMsg.TopStory.TopStoryFSVideoContainer", "onPrepared", null);
        z zVar = this.f433313d;
        x94.h0 h0Var = zVar.H;
        h0Var.f421685i = -1;
        h0Var.f421686j = 0;
        h0Var.f421684h = 0.0f;
        if (zVar.N) {
            return;
        }
        zVar.k();
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
    }
}
