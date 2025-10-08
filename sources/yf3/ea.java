package yf3;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsPermissionNotifyEvent;
import com.tencent.mm.plugin.profile.ui.PermissionSettingUI;
import dl.hw;

/* loaded from: classes7.dex */
public class ea implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ boolean f435519a;

    /* renamed from: b */
    public final /* synthetic */ PermissionSettingUI f435520b;

    public ea(PermissionSettingUI permissionSettingUI, boolean z16) {
        this.f435520b = permissionSettingUI;
        this.f435519a = z16;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        Resources resources;
        int i16;
        SnsPermissionNotifyEvent snsPermissionNotifyEvent = new SnsPermissionNotifyEvent();
        hw hwVar = snsPermissionNotifyEvent.f52167g;
        hwVar.getClass();
        hwVar.f213091a = false;
        PermissionSettingUI activity = this.f435520b;
        hwVar.f213092b = activity.f144988o;
        snsPermissionNotifyEvent.e();
        boolean zA2 = activity.f144989p.A2();
        boolean z17 = this.f435519a;
        if (zA2) {
            nt0.b2.w0(activity.f144989p);
            com.tencent.mm.plugin.profile.l1.fa(activity.getIntent(), z17 ? 12 : 21, 2, activity.f144988o);
        } else {
            com.tencent.mm.plugin.profile.l1.fa(activity.getIntent(), z17 ? 12 : 21, 3, activity.f144988o);
            nt0.b2.o0(activity.f144989p);
        }
        activity.L6();
        kotlin.jvm.internal.o.g(activity, "activity");
        zf3.e eVar = (zf3.e) d05.z.f207384a.a(activity).a(zf3.e.class);
        if (z16) {
            resources = activity.getResources();
            i16 = R.string.i8l;
        } else {
            resources = activity.getResources();
            i16 = R.string.i8m;
        }
        eVar.setValue("not_allow_see_sns_permission_cb_key", resources.getString(i16));
    }
}
