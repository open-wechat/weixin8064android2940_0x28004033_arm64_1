package ys1;

import android.view.View;
import android.view.ViewStub;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader_app.ui.DownloadMainUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r f439184d;

    public q(r rVar) {
        this.f439184d = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        DownloadMainUI downloadMainUI = this.f439184d.f439186d;
        if (downloadMainUI.f92007q == null) {
            View viewFindViewById = downloadMainUI.findViewById(R.id.imn);
            downloadMainUI.f92007q = viewFindViewById;
            downloadMainUI.f92007q = ((ViewStub) viewFindViewById).inflate();
        }
        View view = downloadMainUI.f92007q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/downloader_app/ui/DownloadMainUI", "showLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/downloader_app/ui/DownloadMainUI", "showLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
