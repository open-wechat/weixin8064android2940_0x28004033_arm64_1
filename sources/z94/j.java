package z94;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import wq4.ma6;
import x94.l1;

/* loaded from: classes14.dex */
public class j extends x94.e {

    /* renamed from: h */
    public boolean f442931h;

    /* renamed from: i */
    public boolean f442932i;

    /* renamed from: m */
    public boolean f442933m;

    /* renamed from: n */
    public d0 f442934n;

    public j(b bVar) {
        super(bVar);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        x94.m mVar = (x94.m) h3Var;
        if ((i16 < x()) || C(i16)) {
            return;
        }
        int iX = i16 - x();
        d0 d0Var = (d0) mVar;
        TopStoryBaseVideoUI topStoryBaseVideoUI = (TopStoryBaseVideoUI) ((b) this.f421631g);
        ma6 ma6VarD = topStoryBaseVideoUI.L.d(iX);
        d0Var.p(ma6VarD);
        ((HashMap) this.f421630f).put(ma6VarD.f404806h, new WeakReference(d0Var));
        if (iX == 0) {
            this.f442934n = d0Var;
        }
        if (!this.f442931h || iX != 0) {
            topStoryBaseVideoUI.I.e(ma6VarD);
        } else if (x8.K0(ma6VarD.f404803e)) {
            this.f442933m = true;
        } else {
            d0Var.r(true ^ topStoryBaseVideoUI.H.f421706a);
            this.f442931h = false;
            topStoryBaseVideoUI.I.e(ma6VarD);
            this.f442933m = false;
        }
        if (this.f442932i && iX == topStoryBaseVideoUI.f165154p.f402234v) {
            boolean zD = topStoryBaseVideoUI.K.d();
            m2.j("MicroMsg.TopStory.TopStoryListVideoAdapter", "full screen play %d %b", Integer.valueOf(topStoryBaseVideoUI.f165154p.f402234v), Boolean.valueOf(zD));
            this.f442932i = false;
            x94.g gVar = topStoryBaseVideoUI.K.f421713c;
            x94.g gVar2 = d0Var.f442904h;
            if (gVar.e()) {
                gVar2.o();
            }
            l1 l1Var = topStoryBaseVideoUI.K;
            x94.g gVar3 = d0Var.f442904h;
            ((z) gVar3).getClass();
            l1Var.b(gVar3, k1.CONTAIN);
            if (gVar != gVar2) {
                x94.f pauseReason = gVar.getPauseReason();
                if (pauseReason == x94.f.MOBILE_NET) {
                    gVar2.i();
                } else if (pauseReason == x94.f.NO_NET) {
                    gVar2.c();
                    gVar2.m(gVar2.getNoNetTip(), a3.f181960a.getString(R.string.k80));
                }
            }
            gVar2.getControlBar().setIsPlay(zD);
            gVar2.getControlBar().setCurrentPlaySecond(topStoryBaseVideoUI.f165154p.f402235w);
            topStoryBaseVideoUI.u4(d0Var.f421723e);
            gVar2.k();
            gVar2.f421664w.setVisibility(0);
            d0Var.s();
            d0Var.t();
            d0Var.m();
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        t0.o oVar = this.f421628d;
        Object objE = oVar.e(i16, null);
        x94.b bVar = this.f421631g;
        if (objE != null) {
            return new x94.d0((View) oVar.e(i16, null), bVar);
        }
        t0.o oVar2 = this.f421629e;
        if (oVar2.e(i16, null) != null) {
            return new x94.d0((View) oVar2.e(i16, null), bVar);
        }
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.d23, (ViewGroup) null);
        viewInflate.setTag("video");
        return i16 == 0 ? new d0(viewInflate, (b) bVar, false) : new d0(viewInflate, (b) bVar, true);
    }

    @Override // x94.e
    public void v(List list, boolean z16) {
        super.v(list, z16);
        x3.h(new i(this, list, z16));
    }

    @Override // x94.e
    public int y(int i16) {
        return x8.L0(((TopStoryBaseVideoUI) ((b) this.f421631g)).L.d(i16 - x()).D) ? 0 : 1;
    }
}
