package yf3;

import com.tencent.mm.autogen.events.SnsPermissionNotifyEvent;
import com.tencent.mm.plugin.profile.ui.PermissionSettingUI2;
import dl.hw;

/* loaded from: classes7.dex */
public class ka implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ PermissionSettingUI2 f435700a;

    public ka(PermissionSettingUI2 permissionSettingUI2) {
        this.f435700a = permissionSettingUI2;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        SnsPermissionNotifyEvent snsPermissionNotifyEvent = new SnsPermissionNotifyEvent();
        hw hwVar = snsPermissionNotifyEvent.f52167g;
        hwVar.getClass();
        hwVar.f213091a = false;
        PermissionSettingUI2 permissionSettingUI2 = this.f435700a;
        hwVar.f213092b = permissionSettingUI2.f145004p;
        snsPermissionNotifyEvent.e();
        if (permissionSettingUI2.f145005q.A2()) {
            nt0.b2.w0(permissionSettingUI2.f145005q);
            com.tencent.mm.plugin.profile.l1.fa(permissionSettingUI2.getIntent(), 21, 2, permissionSettingUI2.f145004p);
        } else {
            com.tencent.mm.plugin.profile.l1.fa(permissionSettingUI2.getIntent(), 21, 3, permissionSettingUI2.f145004p);
            nt0.b2.o0(permissionSettingUI2.f145005q);
        }
        permissionSettingUI2.L6();
    }
}
