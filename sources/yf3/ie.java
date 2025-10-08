package yf3;

import android.content.DialogInterface;
import android.text.TextUtils;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;
import wq4.fl6;

/* loaded from: classes13.dex */
public class ie implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f435650d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI f435651e;

    public ie(SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI, com.tencent.mm.modelbase.n1 n1Var) {
        this.f435651e = sayHiWithSnsPermissionUI;
        this.f435650d = n1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.modelbase.n1 n1Var = this.f435650d;
        fl6 fl6Var = n1Var.getType() == 30 ? (fl6) ((com.tencent.mm.pluginsdk.model.a3) n1Var).f178569e.f66621b.f66604a : null;
        SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = this.f435651e;
        if (fl6Var == null || !TextUtils.equals(sayHiWithSnsPermissionUI.f145063r, fl6Var.f399155d) || TextUtils.isEmpty(fl6Var.f399159h)) {
            sayHiWithSnsPermissionUI.W6(true, "");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI", "gotoSelfPageWithoutDialog with antispamTicket: %s, username: %s", fl6Var.f399159h, fl6Var.f399155d);
            sayHiWithSnsPermissionUI.W6(true, fl6Var.f399159h);
        }
    }
}
