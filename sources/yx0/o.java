package yx0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import nx0.g0;
import ox0.f1;
import ox0.q1;

/* loaded from: classes4.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f440212d;

    /* renamed from: e */
    public final /* synthetic */ g0 f440213e;

    /* renamed from: f */
    public final /* synthetic */ v1 f440214f;

    public o(ViewGroup viewGroup, g0 g0Var, v1 v1Var) {
        this.f440212d = viewGroup;
        this.f440213e = g0Var;
        this.f440214f = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/openim/ui/dialog/OpenIMKefuLocReqDialog$initDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ViewGroup viewGroup = this.f440212d;
        r3 r3VarG = r3.g(viewGroup.getContext(), viewGroup.getContext().getString(R.string.zq), false, 3, null);
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        n nVar = new n(r3VarG, this.f440214f);
        g0 contact = this.f440213e;
        kotlin.jvm.internal.o.g(contact, "contact");
        q1 q1Var = q1.f322949a;
        String str = contact.field_username;
        if (str == null) {
            str = "";
        }
        q1Var.a(context, str, false, new f1(nVar, contact, context));
        ie0.a.h(this, "com/tencent/mm/openim/ui/dialog/OpenIMKefuLocReqDialog$initDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
