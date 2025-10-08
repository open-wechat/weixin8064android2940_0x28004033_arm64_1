package yf3;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.PostSnsTagMemberOptionEvent;
import com.tencent.mm.autogen.events.SnsPermissionNotifyEvent;
import com.tencent.mm.plugin.profile.ui.PermissionSettingUI;
import dl.hw;
import dl.qo;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class fa implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ boolean f435544a;

    /* renamed from: b */
    public final /* synthetic */ PermissionSettingUI f435545b;

    public fa(PermissionSettingUI permissionSettingUI, boolean z16) {
        this.f435545b = permissionSettingUI;
        this.f435544a = z16;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        Resources resources;
        int i16;
        SnsPermissionNotifyEvent snsPermissionNotifyEvent = new SnsPermissionNotifyEvent();
        hw hwVar = snsPermissionNotifyEvent.f52167g;
        hwVar.getClass();
        hwVar.f213091a = true;
        PermissionSettingUI permissionSettingUI = this.f435545b;
        String str = permissionSettingUI.f144988o;
        hwVar.f213092b = str;
        boolean zD1 = ((com.tencent.mm.plugin.sns.storage.m2) cw3.q0.f()).d1(str, 5L);
        hwVar.f213093c = zD1;
        String str2 = permissionSettingUI.f144988o;
        int i17 = zD1 ? 2 : 1;
        if (i17 == 1) {
            permissionSettingUI.f144990q = true;
            permissionSettingUI.f144991r = false;
        } else {
            permissionSettingUI.f144990q = false;
            permissionSettingUI.f144991r = false;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(str2);
        PostSnsTagMemberOptionEvent postSnsTagMemberOptionEvent = new PostSnsTagMemberOptionEvent();
        qo qoVar = postSnsTagMemberOptionEvent.f51969g;
        qoVar.f213939e = linkedList;
        qoVar.f213935a = i17;
        qoVar.f213936b = 5L;
        qoVar.f213937c = permissionSettingUI.f144993t;
        postSnsTagMemberOptionEvent.e();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = permissionSettingUI.f144987n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        permissionSettingUI.f144987n = tw4.e1.P(permissionSettingUI, permissionSettingUI.getString(R.string.yv), permissionSettingUI.getString(R.string.bd4), true, true, null);
        snsPermissionNotifyEvent.e();
        com.tencent.mm.plugin.profile.l1.fa(permissionSettingUI.getIntent(), this.f435544a ? 13 : 22, zD1 ? 2 : 3, permissionSettingUI.f144988o);
        zf3.e eVar = (zf3.e) d05.z.f207384a.a(permissionSettingUI).a(zf3.e.class);
        if (z16) {
            resources = permissionSettingUI.getResources();
            i16 = R.string.i8l;
        } else {
            resources = permissionSettingUI.getResources();
            i16 = R.string.i8m;
        }
        eVar.setValue("not_see_sns_permission_tv_key", resources.getString(i16));
    }
}
