package yf3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.PermissionSettingUI2;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class ma implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PermissionSettingUI2 f435752d;

    public ma(PermissionSettingUI2 permissionSettingUI2) {
        this.f435752d = permissionSettingUI2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/PermissionSettingUI2$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        PermissionSettingUI2 permissionSettingUI2 = this.f435752d;
        View viewFindViewById = permissionSettingUI2.findViewById(R.id.kdq);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2$6", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2$6", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = permissionSettingUI2.findViewById(R.id.n6q);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2$6", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2$6", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById3 = permissionSettingUI2.findViewById(R.id.d2n);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        a.d(viewFindViewById3, arrayList4.toArray(), "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2$6", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList4.get(0)).intValue());
        a.f(viewFindViewById3, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2$6", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.plugin.profile.l1.fa(permissionSettingUI2.getIntent(), 23, 1, permissionSettingUI2.f145004p);
        a.h(this, "com/tencent/mm/plugin/profile/ui/PermissionSettingUI2$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
