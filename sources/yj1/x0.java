package yj1;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z0 f437263d;

    public x0(z0 z0Var) {
        this.f437263d = z0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/conversation/ui/BizFansHalfScreenProfileView$bindUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z0 z0Var = this.f437263d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(z0Var.getContext(), 1, true);
        i1Var.q(z0Var.getResources().getString(R.string.n40), 17, 0);
        i1Var.f198461i = new s0(z0Var);
        i1Var.f198469q = new w0(z0Var);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansHalfScreenProfileView$bindUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
