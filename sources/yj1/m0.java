package yj1;

import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z0 f437226d;

    public m0(z0 z0Var) {
        this.f437226d = z0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/conversation/ui/BizFansHalfScreenProfileView$bindUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z0 z0Var = this.f437226d;
        z0Var.f437269d.z();
        Intent intent = new Intent();
        xj1.a aVar = z0Var.f437268J;
        kotlin.jvm.internal.o.d(aVar);
        intent.putExtra("Contact_User", aVar.field_identityName);
        intent.putExtra("force_get_contact", true);
        intent.putExtra("key_use_new_contact_profile", true);
        oq4.l.j(z0Var.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansHalfScreenProfileView$bindUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
