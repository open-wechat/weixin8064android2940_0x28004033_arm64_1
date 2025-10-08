package yj1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class r0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z0 f437244d;

    public r0(z0 z0Var) {
        this.f437244d = z0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/conversation/ui/BizFansHalfScreenProfileView$bindUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        zj1.k kVar = zj1.k.f445220a;
        z0 z0Var = this.f437244d;
        xj1.a aVar = z0Var.f437268J;
        kotlin.jvm.internal.o.d(aVar);
        String field_openid = aVar.field_openid;
        kotlin.jvm.internal.o.f(field_openid, "field_openid");
        xj1.a aVar2 = z0Var.f437268J;
        kotlin.jvm.internal.o.d(aVar2);
        kVar.a(field_openid, aVar2.field_identityType, true, new q0(z0Var));
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansHalfScreenProfileView$bindUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
