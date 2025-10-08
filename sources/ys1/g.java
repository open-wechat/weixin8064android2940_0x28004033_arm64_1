package ys1;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f439162d;

    public g(j jVar) {
        this.f439162d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f439162d.f439170b.f92007q;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/downloader_app/ui/DownloadMainUI", "hideLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/downloader_app/ui/DownloadMainUI", "hideLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
