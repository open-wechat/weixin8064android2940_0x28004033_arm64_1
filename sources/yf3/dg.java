package yf3;

import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;

/* loaded from: classes13.dex */
public class dg implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI3 f435500d;

    public dg(SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3) {
        this.f435500d = sayHiWithSnsPermissionUI3;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3 = this.f435500d;
        if (sayHiWithSnsPermissionUI3.D) {
            sayHiWithSnsPermissionUI3.E[1] = 1;
        }
        sayHiWithSnsPermissionUI3.finish();
        ((rd5.t0) rd5.t0.f344539d).p(new of(sayHiWithSnsPermissionUI3, false));
        sayHiWithSnsPermissionUI3.Q6(2L);
        return true;
    }
}
