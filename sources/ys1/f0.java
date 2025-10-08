package ys1;

import android.view.View;
import com.tencent.mm.plugin.downloader_app.ui.TaskItemView;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskItemView f439161d;

    public f0(TaskItemView taskItemView) {
        this.f439161d = taskItemView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader_app/ui/TaskItemView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TaskItemView taskItemView = this.f439161d;
        m0 m0Var = taskItemView.D;
        if (m0Var != null && ((n) m0Var).a(view, 2)) {
            ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/ui/TaskItemView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            com.tencent.mm.plugin.downloader_app.model.o.d(taskItemView.getContext(), taskItemView.B);
            ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/ui/TaskItemView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
