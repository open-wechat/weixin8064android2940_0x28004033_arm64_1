package yy0;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;

/* loaded from: classes10.dex */
public class m implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r1 f440437d;

    /* renamed from: e */
    public final /* synthetic */ Activity f440438e;

    public m(o oVar, r1 r1Var, Activity activity) {
        this.f440437d = r1Var;
        this.f440438e = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f440437d.f440483d);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.z(intent, this.f440438e);
    }
}
