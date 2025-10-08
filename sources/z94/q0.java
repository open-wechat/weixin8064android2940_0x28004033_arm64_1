package z94;

import android.app.ProgressDialog;
import android.view.View;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.plugin.topstory.ui.video.list.TopStoryListVideoUI;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f442950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TopStoryListVideoUI f442951e;

    public q0(TopStoryListVideoUI topStoryListVideoUI, String str) {
        this.f442951e = topStoryListVideoUI;
        this.f442950d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        TopStoryListVideoUI topStoryListVideoUI = this.f442951e;
        if (topStoryListVideoUI.V) {
            View view = topStoryListVideoUI.f165190s1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = topStoryListVideoUI.f165189r1;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = topStoryListVideoUI.f165188q1;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(4);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = topStoryListVideoUI.f165187p1;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(4);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ProgressDialog progressDialog = topStoryListVideoUI.f165195x0;
        if (progressDialog != null) {
            progressDialog.dismiss();
            topStoryListVideoUI.f165195x0 = null;
        }
        topStoryListVideoUI.getClass();
        if (!w4.s(topStoryListVideoUI)) {
            Toast.makeText(topStoryListVideoUI, topStoryListVideoUI.getString(R.string.hsi), 1).show();
            return;
        }
        String str = this.f442950d;
        if (x8.K0(str)) {
            Toast.makeText(topStoryListVideoUI, topStoryListVideoUI.getString(R.string.hsj), 1).show();
        } else {
            Toast.makeText(topStoryListVideoUI, str, 1).show();
        }
    }
}
