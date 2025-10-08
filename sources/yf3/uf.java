package yf3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;

/* loaded from: classes13.dex */
public class uf implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SayHiWithSnsPermissionUI3 f436008d;

    public uf(SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3) {
        this.f436008d = sayHiWithSnsPermissionUI3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3 = this.f436008d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = sayHiWithSnsPermissionUI3.F1;
        if (g0Var != null) {
            g0Var.dismiss();
            sayHiWithSnsPermissionUI3.F1 = null;
        }
    }
}
