package yg;

import android.content.res.Resources;
import android.os.SystemClock;
import android.text.TextUtils;
import com.eclipsesource.mmv8.Platform;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class j3 extends a {

    /* renamed from: b */
    public dh.b1 f436416b;

    /* renamed from: c */
    public String f436417c;

    /* renamed from: d */
    public long f436418d = -1;

    @Override // yg.a, yg.e3
    public void a(boolean z16) {
        super.a(z16);
        this.f436418d = z16 ? -1L : SystemClock.uptimeMillis();
    }

    @Override // yg.e3
    public int b() {
        return Integer.MIN_VALUE;
    }

    @Override // yg.a, yg.e3
    public void c() {
        int identifier;
        super.c();
        Resources system = Resources.getSystem();
        String string = (system == null || (identifier = system.getIdentifier("app_running_notification_text", "string", Platform.ANDROID)) <= 0) ? null : system.getString(identifier);
        this.f436417c = string;
        if (TextUtils.isEmpty(string)) {
            vi.j.f("Matrix.battery.NotificationMonitorFeature", "can not get app_running_notification_text, abort notification monitor", new Object[0]);
            return;
        }
        vi.j.c("Matrix.battery.NotificationMonitorFeature", "get app_running_notification_text: " + this.f436417c, new Object[0]);
        f3 f3Var = new f3(this);
        this.f436416b = f3Var;
        List list = dh.c1.f211322a;
        synchronized (dh.c1.class) {
            List list2 = dh.c1.f211322a;
            if (((ArrayList) list2).contains(f3Var)) {
                return;
            }
            ((ArrayList) list2).add(f3Var);
            if (!dh.c1.f211323b && !((ArrayList) list2).isEmpty()) {
                vi.j.c("Matrix.battery.NotificationHooker", "checkHook hookRet:%b", Boolean.valueOf(dh.c1.f211324c.a()));
                dh.c1.f211323b = true;
            }
        }
    }

    @Override // yg.a, yg.e3
    public void e() {
        super.e();
        dh.b1 b1Var = this.f436416b;
        List list = dh.c1.f211322a;
        synchronized (dh.c1.class) {
            if (b1Var == null) {
                return;
            }
            List list2 = dh.c1.f211322a;
            ((ArrayList) list2).remove(b1Var);
            if (dh.c1.f211323b && ((ArrayList) list2).isEmpty()) {
                vi.j.c("Matrix.battery.NotificationHooker", "checkUnHook unHookRet:%b", Boolean.valueOf(dh.c1.f211324c.b()));
                dh.c1.f211323b = false;
            }
        }
    }

    @Override // yg.a
    public String i() {
        return "Matrix.battery.NotificationMonitorFeature";
    }

    public void k(String str, String str2) {
        long jUptimeMillis = this.f436418d > 0 ? SystemClock.uptimeMillis() - this.f436418d : 0L;
        xg.a0 a0Var = this.f436284a.f423264d;
        this.f436284a.f423266f.post(new g3(this, str, str2, a0Var.f423229s ? a0Var.A.b() : "", jUptimeMillis));
    }
}
