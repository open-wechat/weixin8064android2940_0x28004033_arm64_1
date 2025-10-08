package ys1;

import android.view.View;
import com.tencent.mm.plugin.downloader_app.ui.DeleteTaskFooterView;
import com.tencent.mm.plugin.downloader_app.ui.TaskListView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ DeleteTaskFooterView f439158d;

    public e(DeleteTaskFooterView deleteTaskFooterView) {
        this.f439158d = deleteTaskFooterView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader_app/ui/DeleteTaskFooterView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        DeleteTaskFooterView deleteTaskFooterView = this.f439158d;
        if (deleteTaskFooterView.f91995m) {
            deleteTaskFooterView.f91995m = false;
            ss1.n.a(deleteTaskFooterView.f91990e, "checkbox_cell_off");
        } else {
            deleteTaskFooterView.f91995m = true;
            ss1.n.a(deleteTaskFooterView.f91990e, "checkbox_cell_on");
        }
        if (deleteTaskFooterView.f91994i) {
            boolean z16 = deleteTaskFooterView.f91995m;
            Iterator it = com.tencent.mm.plugin.downloader_app.model.x.f91960a.iterator();
            while (it.hasNext()) {
                TaskListView taskListView = ((u0) ((com.tencent.mm.plugin.downloader_app.model.p) it.next())).f439201a;
                Iterator it5 = taskListView.Y1.f439187d.iterator();
                while (it5.hasNext()) {
                    com.tencent.mm.plugin.downloader_app.model.q0 q0Var = (com.tencent.mm.plugin.downloader_app.model.q0) it5.next();
                    int i16 = q0Var.f91942c;
                    if (i16 == 2 || i16 == 4 || i16 == 6) {
                        q0Var.f91941b = z16;
                    }
                }
                taskListView.Y1.notifyDataSetChanged();
                com.tencent.mm.plugin.downloader_app.model.x.b(z16);
            }
        }
        deleteTaskFooterView.f91994i = true;
        ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/ui/DeleteTaskFooterView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
