package yg;

/* loaded from: classes11.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f436452d;

    public n(w wVar) {
        this.f436452d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f436452d.f436518e.size() >= this.f436452d.f436284a.f423264d.f423218h) {
            synchronized ("Matrix.battery.AppStatMonitorFeature") {
                dh.j2.b(this.f436452d.f436518e);
            }
        }
        if (this.f436452d.f436519f.size() >= this.f436452d.f436284a.f423264d.f423218h) {
            synchronized ("Matrix.battery.AppStatMonitorFeature") {
                dh.j2.b(this.f436452d.f436519f);
            }
        }
    }
}
