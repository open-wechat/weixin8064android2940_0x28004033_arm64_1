package y94;

import android.app.ProgressDialog;
import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.fs.TopStoryFSVideoUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class i0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TopStoryFSVideoUI f433306d;

    public i0(TopStoryFSVideoUI topStoryFSVideoUI) {
        this.f433306d = topStoryFSVideoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        TopStoryFSVideoUI topStoryFSVideoUI = this.f433306d;
        View view = topStoryFSVideoUI.f165178t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$14", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$14", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = topStoryFSVideoUI.f165177s;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$14", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$14", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        topStoryFSVideoUI.f165172n.smoothScrollBy(0, 3);
        ProgressDialog progressDialog = topStoryFSVideoUI.f165176r;
        if (progressDialog != null) {
            progressDialog.dismiss();
            topStoryFSVideoUI.f165176r = null;
        }
    }
}
