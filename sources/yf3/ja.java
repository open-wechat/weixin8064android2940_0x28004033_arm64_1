package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.PermissionSettingUI2;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ja implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PermissionSettingUI2 f435665d;

    public ja(PermissionSettingUI2 permissionSettingUI2) {
        this.f435665d = permissionSettingUI2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/PermissionSettingUI2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        PermissionSettingUI2 permissionSettingUI2 = this.f435665d;
        if (permissionSettingUI2.f145005q.B2()) {
            com.tencent.mm.storage.d3 d3Var = permissionSettingUI2.f145005q;
            d3Var.setType(d3Var.getType() & (-8388609));
            nt0.b2.h0(permissionSettingUI2.f145005q);
            permissionSettingUI2.L6();
            com.tencent.mm.plugin.profile.l1.fa(permissionSettingUI2.getIntent(), 20, 2, permissionSettingUI2.f145004p);
        }
        a.h(this, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
