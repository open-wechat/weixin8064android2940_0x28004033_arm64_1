package z94;

import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import oi4.i1;
import x94.c1;

/* loaded from: classes14.dex */
public class y implements x94.c {

    /* renamed from: a, reason: collision with root package name */
    public final float f442960a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f442961b;

    public y(z zVar) {
        this.f442961b = zVar;
        this.f442960a = is4.a.k(zVar.getContext());
    }

    @Override // x94.c
    public void a() {
        z zVar = this.f442961b;
        if (!(zVar.f421660s.getVisibility() == 0)) {
            if (zVar.G.getVisibility() == 0) {
                zVar.G.z();
                return;
            }
            zVar.G.A();
            if (zVar.getListItemUIComponent() != null) {
                ((d0) zVar.getListItemUIComponent()).t();
                ((d0) zVar.getListItemUIComponent()).m();
            }
        }
    }

    @Override // x94.c
    public void b(float f16) {
    }

    @Override // x94.c
    public void c() {
    }

    @Override // x94.c
    public int d(int i16, float f16) {
        float f17 = f16 / this.f442960a;
        z zVar = this.f442961b;
        c1 c1Var = ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).K.f421712b;
        int videoDurationSec = c1Var != null ? c1Var.getVideoDurationSec() : 0;
        int currentPosition = getCurrentPosition() + ((int) (videoDurationSec * f17));
        int i17 = currentPosition >= 0 ? currentPosition > videoDurationSec ? videoDurationSec : currentPosition : 0;
        String strA = i1.a(videoDurationSec * 1000);
        zVar.f421649e.setText(i1.a(i17 * 1000) + "/" + strA);
        return i17;
    }

    @Override // x94.c
    public void e(float f16) {
    }

    @Override // x94.c
    public void f(int i16, float f16) {
        z zVar = this.f442961b;
        zVar.G.f152724i.setVisibility(0);
        zVar.f421649e.setVisibility(8);
        zVar.f(i16);
    }

    @Override // x94.c
    public boolean g() {
        return !(this.f442961b.f421660s.getVisibility() == 0);
    }

    @Override // x94.c
    public int getCurrentPosition() {
        c1 c1Var = ((TopStoryBaseVideoUI) this.f442961b.getListVideoUIComponent()).K.f421712b;
        if (c1Var != null) {
            return c1Var.getCurrPosSec();
        }
        return 0;
    }

    @Override // x94.c
    public void h() {
        z zVar = this.f442961b;
        zVar.f421649e.setVisibility(0);
        zVar.G.f152724i.setVisibility(8);
    }
}
