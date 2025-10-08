package ys1;

import android.view.View;
import com.tencent.mm.plugin.downloader_app.ui.DownloadMainUI;
import com.tencent.mm.plugin.downloader_app.ui.TaskManagerHeaderView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class c1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskManagerHeaderView f439155d;

    public c1(TaskManagerHeaderView taskManagerHeaderView) {
        this.f439155d = taskManagerHeaderView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader_app/ui/TaskManagerHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TaskManagerHeaderView taskManagerHeaderView = this.f439155d;
        if (taskManagerHeaderView.getContext() instanceof DownloadMainUI) {
            ((DownloadMainUI) taskManagerHeaderView.getContext()).f91998e.j1();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/ui/TaskManagerHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
