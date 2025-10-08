package zl4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a0 f446260d;

    public z(a0 a0Var) {
        this.f446260d = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteSplitItemHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a0 a0Var = this.f446260d;
        a0Var.f446244h.x();
        a0Var.f446244h.requestFocus();
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteSplitItemHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
