package yx0;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import nx0.g0;

/* loaded from: classes4.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f440222d;

    /* renamed from: e */
    public final /* synthetic */ g0 f440223e;

    /* renamed from: f */
    public final /* synthetic */ v1 f440224f;

    public s(ViewGroup viewGroup, g0 g0Var, v1 v1Var) {
        this.f440222d = viewGroup;
        this.f440223e = g0Var;
        this.f440224f = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/openim/ui/dialog/OpenIMKefuLocReqDialog$initDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ViewGroup viewGroup = this.f440222d;
        Context context = viewGroup.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            pp4.u.j(activity, 0, new r(viewGroup, this.f440223e, this.f440224f), new String[]{"android.permission.ACCESS_FINE_LOCATION"}, null, null);
        }
        ie0.a.h(this, "com/tencent/mm/openim/ui/dialog/OpenIMKefuLocReqDialog$initDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
