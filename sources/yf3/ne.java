package yf3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;

/* loaded from: classes13.dex */
public class ne implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SayHiWithSnsPermissionUI f435780d;

    public ne(SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI) {
        this.f435780d = sayHiWithSnsPermissionUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = this.f435780d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = sayHiWithSnsPermissionUI.C1;
        if (g0Var != null) {
            g0Var.dismiss();
            sayHiWithSnsPermissionUI.C1 = null;
        }
    }
}
