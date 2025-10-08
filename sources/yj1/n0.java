package yj1;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import pp2.f5;

/* loaded from: classes9.dex */
public final class n0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z0 f437230d;

    public n0(z0 z0Var) {
        this.f437230d = z0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/conversation/ui/BizFansHalfScreenProfileView$bindUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z0 z0Var = this.f437230d;
        z0Var.f437269d.z();
        Intent intent = new Intent();
        xj1.a aVar = z0Var.f437268J;
        kotlin.jvm.internal.o.d(aVar);
        intent.putExtra("finder_username", aVar.field_identityName);
        ((f5) bv4.n0.c(f5.class)).getClass();
        b32.a1 a1Var = b32.a1.f11528a;
        Context context = z0Var.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        a1Var.t(context, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansHalfScreenProfileView$bindUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
