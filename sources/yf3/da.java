package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.PermissionSettingUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class da implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PermissionSettingUI f435489d;

    public da(PermissionSettingUI permissionSettingUI) {
        this.f435489d = permissionSettingUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/PermissionSettingUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        PermissionSettingUI permissionSettingUI = this.f435489d;
        if (permissionSettingUI.f144989p.B2()) {
            com.tencent.mm.storage.d3 d3Var = permissionSettingUI.f144989p;
            d3Var.setType(d3Var.getType() & (-8388609));
            nt0.b2.h0(permissionSettingUI.f144989p);
            permissionSettingUI.L6();
            com.tencent.mm.plugin.profile.l1.fa(permissionSettingUI.getIntent(), 20, 2, permissionSettingUI.f144988o);
        }
        a.h(this, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
