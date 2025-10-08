package zr;

import android.app.Activity;
import android.os.Bundle;

/* loaded from: classes8.dex */
public class k3 implements com.tencent.mm.app.h6 {
    @Override // com.tencent.mm.app.h6
    public void onActivityCreated(Activity activity, Bundle bundle) {
        com.tencent.mm.plugin.appbrand.ui.a5.INSTANCE.onActivityCreated(activity, bundle);
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityPaused(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityResumed(Activity activity) {
        com.tencent.mm.plugin.appbrand.ui.a5.INSTANCE.onActivityResumed(activity);
    }

    @Override // com.tencent.mm.app.h6
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityStarted(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityStopped(Activity activity) {
    }
}
