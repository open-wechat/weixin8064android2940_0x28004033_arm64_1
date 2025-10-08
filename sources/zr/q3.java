package zr;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.keylogger.KeyStepBaseActivity;

/* loaded from: classes8.dex */
public class q3 implements com.tencent.mm.app.h6 {
    @Override // com.tencent.mm.app.h6
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (!(activity instanceof KeyStepBaseActivity) || tb1.a.a()) {
            return;
        }
        activity.finish();
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityPaused(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityResumed(Activity activity) {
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
