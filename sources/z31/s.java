package z31;

import android.view.View;
import java.util.ArrayList;
import wd1.g2;

/* loaded from: classes8.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u f441347d;

    public s(u uVar) {
        this.f441347d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/autofill/realname_auth/RealnameAuthExplainDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u uVar = this.f441347d;
        g2 g2Var = uVar.f441349d;
        if (g2Var != null) {
            g2Var.c(uVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/autofill/realname_auth/RealnameAuthExplainDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
