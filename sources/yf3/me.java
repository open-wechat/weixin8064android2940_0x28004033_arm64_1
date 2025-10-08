package yf3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;

/* loaded from: classes13.dex */
public class me implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SayHiWithSnsPermissionUI f435757d;

    public me(SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI) {
        this.f435757d = sayHiWithSnsPermissionUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = this.f435757d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = sayHiWithSnsPermissionUI.C1;
        if (g0Var != null) {
            g0Var.dismiss();
            sayHiWithSnsPermissionUI.C1 = null;
        }
        new com.tencent.mm.sdk.platformtools.e4(new le(this), false).c(500L, 500L);
    }
}
