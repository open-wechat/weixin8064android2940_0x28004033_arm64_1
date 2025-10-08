package ys1;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader_app.ui.DeleteTaskFooterView;
import com.tencent.mm.plugin.downloader_app.ui.TaskListView;
import java.util.ArrayList;
import java.util.Iterator;
import tw4.e1;

/* loaded from: classes9.dex */
public class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ DeleteTaskFooterView f439160d;

    public f(DeleteTaskFooterView deleteTaskFooterView) {
        this.f439160d = deleteTaskFooterView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader_app/ui/DeleteTaskFooterView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = DeleteTaskFooterView.f91988o;
        this.f439160d.getClass();
        Iterator it = com.tencent.mm.plugin.downloader_app.model.x.f91961b.iterator();
        while (it.hasNext()) {
            TaskListView taskListView = ((v0) ((com.tencent.mm.plugin.downloader_app.model.q) it.next())).f439202a;
            e1.z(taskListView.getContext(), taskListView.getContext().getString(R.string.bos), "", taskListView.getContext().getString(R.string.jq8), taskListView.getContext().getString(R.string.jq7), new b1(taskListView), new s0(taskListView));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/ui/DeleteTaskFooterView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
