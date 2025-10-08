package yg;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.eclipsesource.mmv8.Platform;
import com.tencent.matrix.lifecycle.owners.ForegroundServiceLifecycleOwner;
import com.tencent.matrix.lifecycle.owners.OverlayWindowLifecycleOwner;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class w extends a {

    /* renamed from: b */
    public int f436515b = 1024;

    /* renamed from: c */
    public int f436516c = 1024;

    /* renamed from: d */
    public int f436517d = 100;

    /* renamed from: e */
    public List f436518e = Collections.emptyList();

    /* renamed from: f */
    public List f436519f = Collections.emptyList();

    /* renamed from: g */
    public final Runnable f436520g = new n(this);

    /* renamed from: h */
    public final com.tencent.matrix.lifecycle.k f436521h = new o(this);

    /* renamed from: i */
    public final com.tencent.matrix.lifecycle.k f436522i = new p(this);

    @Override // yg.a, yg.e3
    public void a(boolean z16) {
        super.a(z16);
        int iE = dh.m.e(this.f436284a.d(), z16);
        dh.k kVar = (dh.k) dh.m.t();
        synchronized (kVar) {
            kVar.f211391c = new dh.h(Integer.valueOf(iE), 5000);
        }
        m(iE);
        vi.j.c("Matrix.battery.AppStatMonitorFeature", "updateAppImportance when app ".concat(z16 ? "foreground" : "background"), new Object[0]);
        n();
    }

    @Override // yg.e3
    public int b() {
        return Integer.MAX_VALUE;
    }

    @Override // yg.a, yg.e3
    public void c() {
        String str;
        super.c();
        dh.f2 f2Var = new dh.f2(String.valueOf(1));
        xg.f0 f0Var = this.f436284a;
        f0Var.getClass();
        try {
            str = (String) f0Var.f423269i.call();
        } catch (Exception unused) {
            str = Platform.UNKNOWN;
        }
        dh.f2 f2Var2 = new dh.f2(str);
        synchronized ("Matrix.battery.AppStatMonitorFeature") {
            ArrayList arrayList = new ArrayList();
            this.f436518e = arrayList;
            arrayList.add(0, f2Var);
            ArrayList arrayList2 = new ArrayList();
            this.f436519f = arrayList2;
            arrayList2.add(0, f2Var2);
        }
        ForegroundServiceLifecycleOwner.INSTANCE.observeForever(this.f436521h);
        OverlayWindowLifecycleOwner.INSTANCE.observeForever(this.f436522i);
    }

    @Override // yg.a, yg.e3
    public void e() {
        super.e();
        ForegroundServiceLifecycleOwner.INSTANCE.removeObserver(this.f436521h);
        OverlayWindowLifecycleOwner.INSTANCE.removeObserver(this.f436522i);
        synchronized ("Matrix.battery.AppStatMonitorFeature") {
            this.f436518e.clear();
            this.f436519f.clear();
        }
    }

    @Override // yg.a, yg.e3
    public void g(long j16) {
        List<ActivityManager.RunningServiceInfo> runningServices;
        super.g(j16);
        vi.j.c("Matrix.battery.AppStatMonitorFeature", "#onBackgroundCheck, during = " + j16, new Object[0]);
        int i16 = this.f436516c;
        int i17 = this.f436517d;
        if (i16 > i17 || this.f436515b > i17) {
            Context contextD = this.f436284a.d();
            ActivityManager activityManager = (ActivityManager) contextD.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            if (activityManager == null || (runningServices = activityManager.getRunningServices(Integer.MAX_VALUE)) == null) {
                return;
            }
            for (ActivityManager.RunningServiceInfo runningServiceInfo : runningServices) {
                if (!TextUtils.isEmpty(runningServiceInfo.process) && runningServiceInfo.process.startsWith(contextD.getPackageName()) && runningServiceInfo.foreground) {
                    vi.j.c("Matrix.battery.AppStatMonitorFeature", "checkForegroundService whether app importance is low, during = " + j16, new Object[0]);
                    if (this.f436516c > this.f436517d) {
                        vi.j.f("Matrix.battery.AppStatMonitorFeature", "foreground service detected with low global importance: " + this.f436515b + ", " + this.f436516c + ", " + runningServiceInfo.service, new Object[0]);
                        this.f436284a.h(false, this.f436515b, this.f436516c, runningServiceInfo.service, j16);
                    }
                    if (this.f436515b > this.f436517d && runningServiceInfo.process.equals(contextD.getPackageName())) {
                        vi.j.f("Matrix.battery.AppStatMonitorFeature", "foreground service detected with low app importance: " + this.f436515b + ", " + this.f436516c + ", " + runningServiceInfo.service, new Object[0]);
                        this.f436284a.h(true, this.f436515b, this.f436516c, runningServiceInfo.service, j16);
                    }
                }
            }
        }
    }

    @Override // yg.a, yg.e3
    public void h(xg.f0 f0Var) {
        super.h(f0Var);
        this.f436517d = Math.max(f0Var.f423264d.f423219i, 100);
    }

    @Override // yg.a
    public String i() {
        return "Matrix.battery.AppStatMonitorFeature";
    }

    public v k(long j16) {
        try {
            dh.i2 i2VarA = dh.j2.a(this.f436518e, j16, 10L, new r(this));
            v vVar = new v();
            vVar.f436355c = i2VarA.f211377c;
            vVar.f436508d = x2.b(Long.valueOf(i2VarA.f211375a));
            vVar.f436509e = x2.b(Long.valueOf(i2VarA.a(String.valueOf(1))));
            vVar.f436510f = x2.b(Long.valueOf(i2VarA.a(String.valueOf(2))));
            vVar.f436511g = x2.b(Long.valueOf(i2VarA.a(String.valueOf(3))));
            vVar.f436512h = x2.b(Long.valueOf(i2VarA.a(String.valueOf(4))));
            return vVar;
        } catch (Throwable th6) {
            vi.j.f("Matrix.battery.AppStatMonitorFeature", "configureSnapshot fail: " + th6.getMessage(), new Object[0]);
            v vVar2 = new v();
            vVar2.f436355c = false;
            return vVar2;
        }
    }

    public dh.i2 l(long j16) {
        try {
            return dh.j2.a(this.f436519f, j16, 10L, new s(this));
        } catch (Throwable th6) {
            vi.j.f("Matrix.battery.AppStatMonitorFeature", "currentSceneSnapshot fail: " + th6.getMessage(), new Object[0]);
            dh.i2 i2Var = new dh.i2();
            i2Var.f211377c = false;
            return i2Var;
        }
    }

    public void m(int i16) {
        synchronized ("Matrix.battery.AppStatMonitorFeature") {
            if (this.f436518e != Collections.EMPTY_LIST) {
                Integer num = dh.m.f211403a;
                vi.j.c("Matrix.battery.LifeCycle", "onStat >> ".concat(i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? Platform.UNKNOWN : "float" : "fgSrv" : "bg" : "fg"), new Object[0]);
                this.f436518e.add(0, new dh.f2(String.valueOf(i16)));
                Handler handler = this.f436284a.f423266f;
                Runnable runnable = this.f436520g;
                handler.removeCallbacks(runnable);
                this.f436284a.f423266f.postDelayed(runnable, 1000L);
            }
        }
    }

    public final void n() {
        int i16 = this.f436515b;
        int i17 = this.f436517d;
        if (i16 > i17 || this.f436516c > i17) {
            q qVar = new q(this);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                this.f436284a.f423266f.post(qVar);
            } else {
                qVar.run();
            }
        }
    }
}
