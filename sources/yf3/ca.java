package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.PermissionSettingUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ca implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PermissionSettingUI f435454d;

    public ca(PermissionSettingUI permissionSettingUI) {
        this.f435454d = permissionSettingUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/PermissionSettingUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        PermissionSettingUI permissionSettingUI = this.f435454d;
        if (!permissionSettingUI.f144989p.B2()) {
            permissionSettingUI.f144989p.i3();
            nt0.b2.h0(permissionSettingUI.f144989p);
            permissionSettingUI.L6();
            com.tencent.mm.plugin.profile.l1.fa(permissionSettingUI.getIntent(), 20, 3, permissionSettingUI.f144988o);
        }
        a.h(this, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
