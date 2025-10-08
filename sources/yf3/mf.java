package yf3;

import android.content.DialogInterface;
import android.text.TextUtils;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;
import wq4.fl6;

/* loaded from: classes13.dex */
public class mf implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f435758d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI3 f435759e;

    public mf(SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3, com.tencent.mm.modelbase.n1 n1Var) {
        this.f435759e = sayHiWithSnsPermissionUI3;
        this.f435758d = n1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.modelbase.n1 n1Var = this.f435758d;
        fl6 fl6Var = n1Var.getType() == 30 ? (fl6) ((com.tencent.mm.pluginsdk.model.a3) n1Var).f178569e.f66621b.f66604a : null;
        SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3 = this.f435759e;
        if (fl6Var == null || !TextUtils.equals(sayHiWithSnsPermissionUI3.f145108w, fl6Var.f399155d) || TextUtils.isEmpty(fl6Var.f399159h)) {
            sayHiWithSnsPermissionUI3.U6(true, "");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI3", "gotoSelfPageWithoutDialog with antispamTicket: %s, username: %s", fl6Var.f399159h, fl6Var.f399155d);
            sayHiWithSnsPermissionUI3.U6(true, fl6Var.f399159h);
        }
    }
}
