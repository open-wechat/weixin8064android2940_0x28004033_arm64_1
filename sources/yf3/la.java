package yf3;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.PostSnsTagMemberOptionEvent;
import com.tencent.mm.autogen.events.SnsPermissionNotifyEvent;
import com.tencent.mm.plugin.profile.ui.PermissionSettingUI2;
import dl.hw;
import dl.qo;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class la implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ PermissionSettingUI2 f435724a;

    public la(PermissionSettingUI2 permissionSettingUI2) {
        this.f435724a = permissionSettingUI2;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        SnsPermissionNotifyEvent snsPermissionNotifyEvent = new SnsPermissionNotifyEvent();
        hw hwVar = snsPermissionNotifyEvent.f52167g;
        hwVar.getClass();
        hwVar.f213091a = true;
        PermissionSettingUI2 permissionSettingUI2 = this.f435724a;
        String str = permissionSettingUI2.f145004p;
        hwVar.f213092b = str;
        boolean zD1 = ((com.tencent.mm.plugin.sns.storage.m2) cw3.q0.f()).d1(str, 5L);
        hwVar.f213093c = zD1;
        String str2 = permissionSettingUI2.f145004p;
        int i16 = zD1 ? 2 : 1;
        if (i16 == 1) {
            permissionSettingUI2.f145006r = true;
            permissionSettingUI2.f145007s = false;
        } else {
            permissionSettingUI2.f145006r = false;
            permissionSettingUI2.f145007s = false;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(str2);
        PostSnsTagMemberOptionEvent postSnsTagMemberOptionEvent = new PostSnsTagMemberOptionEvent();
        qo qoVar = postSnsTagMemberOptionEvent.f51969g;
        qoVar.f213939e = linkedList;
        qoVar.f213935a = i16;
        qoVar.f213936b = 5L;
        qoVar.f213937c = permissionSettingUI2.f145009u;
        postSnsTagMemberOptionEvent.e();
        permissionSettingUI2.f145003o = tw4.e1.P(permissionSettingUI2, permissionSettingUI2.getString(R.string.yv), permissionSettingUI2.getString(R.string.bd4), true, true, null);
        snsPermissionNotifyEvent.e();
        com.tencent.mm.plugin.profile.l1.fa(permissionSettingUI2.getIntent(), 22, zD1 ? 2 : 3, permissionSettingUI2.f145004p);
    }
}
