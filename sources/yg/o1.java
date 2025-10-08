package yg;

/* loaded from: classes11.dex */
public class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f436473d;

    public o1(d2 d2Var) {
        this.f436473d = d2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f436473d.f436351c.size() >= this.f436473d.f436284a.f423264d.f423218h) {
            synchronized ("Matrix.battery.DeviceStatusMonitorFeature") {
                dh.j2.b(this.f436473d.f436351c);
            }
        }
    }
}
