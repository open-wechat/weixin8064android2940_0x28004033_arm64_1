package y94;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.fs.TopStoryFSVideoUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public class p0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TopStoryFSVideoUI f433323d;

    public p0(TopStoryFSVideoUI topStoryFSVideoUI) {
        this.f433323d = topStoryFSVideoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        TopStoryFSVideoUI topStoryFSVideoUI = this.f433323d;
        if (topStoryFSVideoUI.f165180v.getVisibility() == 0) {
            View view = topStoryFSVideoUI.f165180v;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$19", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$19", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
