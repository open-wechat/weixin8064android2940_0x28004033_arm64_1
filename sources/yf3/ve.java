package yf3;

import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;

/* loaded from: classes13.dex */
public class ve implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI f436030d;

    public ve(SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI) {
        this.f436030d = sayHiWithSnsPermissionUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = this.f436030d;
        if (sayHiWithSnsPermissionUI.f145078y) {
            sayHiWithSnsPermissionUI.f145081z[1] = 1;
        }
        sayHiWithSnsPermissionUI.finish();
        sayHiWithSnsPermissionUI.Y6(false);
        sayHiWithSnsPermissionUI.R6(2L);
        return true;
    }
}
