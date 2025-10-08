package yr1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class w implements View.OnLongClickListener {
    public w(y yVar) {
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/datareport/sample/ScrollSampleUI$SampleRecyclerViewAdapter$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        ie0.a.i(false, this, "com/tencent/mm/plugin/datareport/sample/ScrollSampleUI$SampleRecyclerViewAdapter$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
