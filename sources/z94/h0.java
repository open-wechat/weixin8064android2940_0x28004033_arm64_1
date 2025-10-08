package z94;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.list.TopStoryListVideoUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryListVideoUI f442926d;

    public h0(TopStoryListVideoUI topStoryListVideoUI) {
        this.f442926d = topStoryListVideoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        TopStoryListVideoUI topStoryListVideoUI = this.f442926d;
        if (topStoryListVideoUI.f165194w1.getVisibility() == 0) {
            View view = topStoryListVideoUI.f165194w1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$12", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$12", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
