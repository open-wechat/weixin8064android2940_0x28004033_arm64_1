package za0;

import android.app.ActivityManager;
import android.content.ComponentName;
import com.tencent.mm.autogen.events.FinderTeenModeChangeEvent;
import com.tencent.mm.autogen.events.TopStoryEvent;
import com.tencent.mm.plugin.topstory.ui.home.TopStoryHomeAffinityUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.List;
import o94.u;

/* loaded from: classes2.dex */
public class q extends com.tencent.mm.sdk.event.n {
    public q() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ComponentName componentName;
        boolean z16 = false;
        if (((FinderTeenModeChangeEvent) iEvent).f51677g == null) {
            return false;
        }
        ActivityManager activityManager = (ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (activityManager != null && (runningTasks = activityManager.getRunningTasks(1)) != null && !runningTasks.isEmpty() && (componentName = runningTasks.get(0).baseActivity) != null && TopStoryHomeAffinityUI.class.getName().equals(componentName.getClassName())) {
            z16 = true;
        }
        m2.j("MicroMsg.TopStoryTeenModeEvent", "FinderTeenModeChangeEvent: teen mode change\uff0c isTopStoryTaskForeground: %b", Boolean.valueOf(z16));
        if (!z16) {
            wu0.g gVar = u.f317452a;
            TopStoryEvent topStoryEvent = new TopStoryEvent();
            topStoryEvent.f52237g.f212353a = 4;
            topStoryEvent.e();
        }
        return true;
    }
}
