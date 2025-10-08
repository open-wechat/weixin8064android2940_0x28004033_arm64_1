package z94;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import com.tencent.mm.plugin.topstory.ui.video.list.TopStoryListVideoUI;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.api.ITPPlayer;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ma6;
import wq4.oa6;
import x94.c1;
import x94.l1;
import x94.z0;

/* loaded from: classes14.dex */
public class x implements h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f442959d;

    public x(z zVar) {
        this.f442959d = zVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) throws InterruptedException {
        z zVar = this.f442959d;
        m2.j("MicroMsg.TopStory.TopStoryListVideoContainer", "onVideoEnded, pos:%s, listpos:%s", Integer.valueOf(zVar.f421667z.u()), Integer.valueOf(zVar.f421667z.u()));
        ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).K.g(str);
        ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).I.f421616d = 1;
        if (!((TopStoryListVideoUI) zVar.getListVideoUIComponent()).v1(zVar.f421667z.u() + 1) && (zVar.f421667z instanceof x94.m)) {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
            }
            ((x94.m) zVar.f421667z).r(true);
        }
        zVar.G.z();
        zVar.f442962J = false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        m2.j("MicroMsg.TopStory.TopStoryListVideoContainer", "onVideoWaiting", null);
        this.f442959d.f442962J = true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        m2.j("MicroMsg.TopStory.TopStoryListVideoContainer", "onGetVideoSize width=%d height=%d", Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        ma6 ma6VarD;
        oa6 oa6Var;
        m2.e("MicroMsg.TopStory.TopStoryListVideoContainer", "onError errorMsg=%s what=%d extra=%d", str3, Integer.valueOf(i16), Integer.valueOf(i17));
        int iCurrentTimeMillis = 0;
        z zVar = this.f442959d;
        if (i16 != 0 && (ma6VarD = zVar.A.s4().d(zVar.A.S2())) != null && ma6VarD.K != null) {
            m2.j("MicroMsg.TopStory.TopStoryListVideoContainer", "onError, change url, errno:%s, urlListSize:%s, curUrl:%s, curVt:%s", Integer.valueOf(i16), Integer.valueOf(ma6VarD.K.size()), ma6VarD.f404803e, Integer.valueOf(ma6VarD.U));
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
                        m2.j("MicroMsg.TopStory.TopStoryListVideoContainer", "onError, change url succ, nextIndex:%s, nextUrl:%s, nextVt:%s", Integer.valueOf(i19), oa6Var.f406399d, Integer.valueOf(oa6Var.f406400e));
                        oh4.b.a(17);
                        zVar.postDelayed(new w(this), 100L);
                        return;
                    }
                } else {
                    i18++;
                }
            }
        }
        z0 z0VarS4 = zVar.A.s4();
        x94.b bVar = zVar.A;
        z0VarS4.q(bVar.v0(), bVar.S2());
        zVar.m(zVar.getContext().getString(R.string.f49180k73, i16 + ":" + i17), zVar.getContext().getString(R.string.f49184k80));
        l1 l1Var = ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).K;
        c1 c1Var = l1Var.f421712b;
        if (c1Var != null && c1Var.getSessionId().equals(str)) {
            l1Var.m();
        }
        h94.d0.b(i16);
        j94.d dVar = ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).I.f421618f;
        if (dVar != null && dVar.f278700a > 0) {
            iCurrentTimeMillis = ((int) (System.currentTimeMillis() - dVar.f278700a)) / 1000;
        }
        h94.d0.d(zVar.E, i16, str3, iCurrentTimeMillis);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        m2.j("MicroMsg.TopStory.TopStoryListVideoContainer", "onVideoWaitingEnd", null);
        z zVar = this.f442959d;
        zVar.f442962J = false;
        zVar.G.z();
        if (zVar.E.V != null) {
            m2.j("MicroMsg.TopStory.TopStoryListVideoContainer", "longVideoInfo onVideoWaitingEnd", null);
            View view = zVar.K;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$9", "onVideoWaitingEnd", "(Ljava/lang/String;Ljava/lang/String;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$9", "onVideoWaitingEnd", "(Ljava/lang/String;Ljava/lang/String;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        zVar.k();
        j94.d dVar = ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).I.f421618f;
        if (dVar == null || dVar.f278711l != 0) {
            return;
        }
        dVar.f278711l = System.currentTimeMillis() - dVar.f278700a;
        m2.j("MicroMsg.TopStory.TopStoryListVideoContainer", "FirstLoadTime %d %d", Long.valueOf(dVar.f278708i), Long.valueOf(dVar.f278711l));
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
        m2.j("MicroMsg.TopStory.TopStoryListVideoContainer", "onPrepared", null);
        z zVar = this.f442959d;
        x94.h0 h0Var = zVar.H;
        h0Var.f421685i = -1;
        h0Var.f421686j = 0;
        h0Var.f421684h = 0.0f;
        if (zVar.f442962J) {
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
