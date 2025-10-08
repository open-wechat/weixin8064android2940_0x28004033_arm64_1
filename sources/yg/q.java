package yg;

import android.app.ActivityManager;
import android.content.Context;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.List;

/* loaded from: classes11.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f436485d;

    public q(w wVar) {
        this.f436485d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        w wVar = this.f436485d;
        Context contextD = wVar.f436284a.d();
        String packageName = contextD.getPackageName();
        if (packageName.contains(":")) {
            packageName = packageName.substring(0, packageName.indexOf(":"));
        }
        ActivityManager activityManager = (ActivityManager) contextD.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.processName.startsWith(packageName)) {
                if (wVar.f436516c > runningAppProcessInfo.importance) {
                    vi.j.c("Matrix.battery.AppStatMonitorFeature", "update global importance: " + wVar.f436516c + " > " + runningAppProcessInfo.importance + ", reason = " + runningAppProcessInfo.importanceReasonComponent, new Object[0]);
                    wVar.f436516c = runningAppProcessInfo.importance;
                }
                if (runningAppProcessInfo.processName.equals(contextD.getPackageName()) && wVar.f436515b > runningAppProcessInfo.importance) {
                    vi.j.c("Matrix.battery.AppStatMonitorFeature", "update app importance: " + wVar.f436515b + " > " + runningAppProcessInfo.importance + ", reason = " + runningAppProcessInfo.importanceReasonComponent, new Object[0]);
                    wVar.f436515b = runningAppProcessInfo.importance;
                }
            }
        }
    }
}
