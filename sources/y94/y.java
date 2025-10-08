package y94;

import oi4.i1;

/* loaded from: classes14.dex */
public class y implements x94.c {

    /* renamed from: a, reason: collision with root package name */
    public final float f433338a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f433339b;

    public y(z zVar) {
        this.f433339b = zVar;
        this.f433338a = is4.a.k(zVar.getContext());
    }

    @Override // x94.c
    public void a() {
        z zVar = this.f433339b;
        if (!(zVar.f421660s.getVisibility() == 0)) {
            if (zVar.G.getVisibility() == 0) {
                zVar.G.z();
                return;
            }
            zVar.G.A();
            if (zVar.getFSItemUIComponent() != null) {
                ((x94.m) zVar.getFSItemUIComponent()).t();
                ((x94.m) zVar.getFSItemUIComponent()).m();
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
        float f17 = f16 / this.f433338a;
        z zVar = this.f433339b;
        x94.c1 c1Var = zVar.getFSVideoUIComponent().B2().f421712b;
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
        z zVar = this.f433339b;
        zVar.G.f152724i.setVisibility(0);
        zVar.f421649e.setVisibility(8);
        zVar.f(i16);
    }

    @Override // x94.c
    public boolean g() {
        return !(this.f433339b.f421660s.getVisibility() == 0);
    }

    @Override // x94.c
    public int getCurrentPosition() {
        x94.c1 c1Var = this.f433339b.getFSVideoUIComponent().B2().f421712b;
        if (c1Var != null) {
            return c1Var.getCurrPosSec();
        }
        return 0;
    }

    @Override // x94.c
    public void h() {
        z zVar = this.f433339b;
        zVar.f421649e.setVisibility(0);
        zVar.G.f152724i.setVisibility(8);
    }
}
