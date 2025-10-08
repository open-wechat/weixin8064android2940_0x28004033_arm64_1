package ys1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader_app.ui.DownloadMainUI;
import com.tencent.mm.plugin.downloader_app.ui.TaskListView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ DownloadMainUI f439200d;

    public u(DownloadMainUI downloadMainUI) {
        this.f439200d = downloadMainUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        DownloadMainUI downloadMainUI = this.f439200d;
        if (!downloadMainUI.f92005o) {
            com.tencent.mm.ui.widget.snackbar.j.b(downloadMainUI.getString(R.string.jq6), null, downloadMainUI, null, null);
        }
        TaskListView taskListView = downloadMainUI.f91998e;
        com.tencent.mm.plugin.downloader_app.model.m0 m0Var = downloadMainUI.f92003m;
        int iIndexOf = taskListView.Y1.f439187d.indexOf((com.tencent.mm.plugin.downloader_app.model.q0) ((HashMap) m0Var.f91933b).get(downloadMainUI.f92004n));
        if (iIndexOf < 0 || iIndexOf >= downloadMainUI.f91998e.getSize()) {
            m2.e("MicroMsg.DownloadMainUI", "error position < 0", null);
            return;
        }
        TaskListView taskListView2 = downloadMainUI.f91998e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iIndexOf));
        Collections.reverse(arrayList);
        ie0.a.d(taskListView2, arrayList.toArray(), "com/tencent/mm/plugin/downloader_app/ui/DownloadMainUI$9", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        taskListView2.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(taskListView2, "com/tencent/mm/plugin/downloader_app/ui/DownloadMainUI$9", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
