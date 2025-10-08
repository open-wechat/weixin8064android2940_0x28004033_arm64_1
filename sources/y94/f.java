package y94;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import wq4.ma6;
import x94.l1;

/* loaded from: classes14.dex */
public class f extends x94.e {

    /* renamed from: h, reason: collision with root package name */
    public final x94.b f433285h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f433286i;

    public f(x94.b bVar) {
        super(bVar);
        this.f433286i = false;
        this.f433285h = bVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        x94.m mVar = (x94.m) h3Var;
        if ((i16 < x()) || C(i16)) {
            return;
        }
        d0 d0Var = (d0) mVar;
        ma6 ma6VarD = this.f421631g.s4().d(i16 - x());
        d0Var.p(ma6VarD);
        ((HashMap) this.f421630f).put(ma6VarD.f404806h, new WeakReference(d0Var));
        if (this.f433286i) {
            x94.b bVar = this.f433285h;
            if (bVar.v0().f402234v == i16) {
                boolean zD = bVar.B2().d();
                m2.j("MicroMsg.TopStory.TopStoryFSVideoAdapter", "fs play %d %b", Integer.valueOf(bVar.v0().f402234v), Boolean.valueOf(zD));
                this.f433286i = false;
                x94.g gVar = bVar.B2().f421713c;
                z zVar = d0Var.f433280h;
                l1 l1VarB2 = bVar.B2();
                z zVar2 = d0Var.f433280h;
                l1VarB2.b(zVar2, zVar2.b(ma6VarD));
                if (gVar != null && gVar != zVar) {
                    if (gVar.e()) {
                        zVar.o();
                    }
                    x94.f pauseReason = gVar.getPauseReason();
                    if (pauseReason == x94.f.MOBILE_NET) {
                        zVar.i();
                    } else if (pauseReason == x94.f.NO_NET) {
                        zVar.c();
                        zVar.m(zVar.getNoNetTip(), a3.f181960a.getString(R.string.f49184k80));
                    }
                }
                zVar.getControlBar().setIsPlay(zD);
                zVar.getControlBar().z();
                zVar.getControlBar().setCurrentPlaySecond(bVar.v0().f402235w);
                zVar.k();
                bVar.u4(d0Var.f421723e);
                d0Var.t();
                d0Var.m();
                zVar.f421664w.setVisibility(0);
                if (bVar.q4().f421618f != null) {
                    bVar.q4().f421618f.f278706g = 1L;
                }
            }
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
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.d1q, (ViewGroup) null);
        viewInflate.setTag("video");
        return new d0(viewInflate, this.f433285h);
    }

    @Override // x94.e
    public void v(List list, boolean z16) {
        super.v(list, z16);
        x3.h(new e(this, list));
    }

    @Override // x94.e
    public int y(int i16) {
        return 0;
    }
}
