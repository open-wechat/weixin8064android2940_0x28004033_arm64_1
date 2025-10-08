package yg;

/* loaded from: classes11.dex */
public class o implements com.tencent.matrix.lifecycle.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f436468d;

    public o(w wVar) {
        this.f436468d = wVar;
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        vi.j.c("Matrix.battery.AppStatMonitorFeature", "fgSrv >> off", new Object[0]);
        w wVar = this.f436468d;
        xg.f0 f0Var = wVar.f436284a;
        boolean z16 = f0Var.f423272o;
        int iE = dh.m.e(f0Var.d(), z16);
        if (iE != 1 && iE != 3 && iE != 4) {
            vi.j.c("Matrix.battery.AppStatMonitorFeature", "statAppStat: 2", new Object[0]);
            wVar.m(2);
            return;
        }
        vi.j.c("Matrix.battery.AppStatMonitorFeature", "skip statAppStat, fg = " + z16 + ", currAppStat = " + iE, new Object[0]);
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        vi.j.c("Matrix.battery.AppStatMonitorFeature", "fgSrv >> on", new Object[0]);
        w wVar = this.f436468d;
        xg.f0 f0Var = wVar.f436284a;
        boolean z16 = f0Var.f423272o;
        int iE = dh.m.e(f0Var.d(), z16);
        if (iE != 1) {
            vi.j.c("Matrix.battery.AppStatMonitorFeature", "statAppStat: 3", new Object[0]);
            wVar.m(3);
            return;
        }
        vi.j.c("Matrix.battery.AppStatMonitorFeature", "skip statAppStat, fg = " + z16 + ", currAppStat = " + iE, new Object[0]);
    }
}
