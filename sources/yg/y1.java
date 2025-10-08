package yg;

/* loaded from: classes11.dex */
public class y1 extends wg.f {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x1 f436549b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(x1 x1Var, boolean z16) {
        super(z16);
        this.f436549b = x1Var;
    }

    @Override // wg.f, wg.h
    public boolean a(String str) {
        str.getClass();
        boolean zEquals = str.equals("android.intent.action.SCREEN_OFF");
        x1 x1Var = this.f436549b;
        if (zEquals) {
            if (x1Var.f436538a) {
                return false;
            }
            x1Var.f436541d.accept(3);
            return false;
        }
        if (!str.equals("android.intent.action.SCREEN_ON") || x1Var.f436538a) {
            return false;
        }
        x1Var.f436541d.accept(5);
        return false;
    }

    @Override // wg.f, wg.g
    public boolean d(wg.c cVar, boolean z16) {
        x1 x1Var = this.f436549b;
        if (z16 != x1Var.f436538a) {
            x1Var.f436538a = z16;
            x1Var.f436541d.accept(Integer.valueOf(z16 ? 1 : 2));
        } else {
            vi.j.f("Matrix.battery.DeviceStatusMonitorFeature", "redundant charging state: " + z16, new Object[0]);
        }
        return false;
    }
}
