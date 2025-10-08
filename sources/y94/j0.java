package y94;

import android.app.ProgressDialog;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.topstory.ui.video.fs.TopStoryFSVideoUI;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class j0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f433308d;

    /* renamed from: e */
    public final /* synthetic */ TopStoryFSVideoUI f433309e;

    public j0(TopStoryFSVideoUI topStoryFSVideoUI, String str) {
        this.f433309e = topStoryFSVideoUI;
        this.f433308d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        TopStoryFSVideoUI topStoryFSVideoUI = this.f433309e;
        View view = topStoryFSVideoUI.f165178t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$15", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$15", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = topStoryFSVideoUI.f165177s;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$15", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$15", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ProgressDialog progressDialog = topStoryFSVideoUI.f165176r;
        if (progressDialog != null) {
            progressDialog.dismiss();
            topStoryFSVideoUI.f165176r = null;
        }
        topStoryFSVideoUI.getClass();
        if (!w4.s(topStoryFSVideoUI)) {
            co.a.makeText(topStoryFSVideoUI, topStoryFSVideoUI.getString(R.string.hsi), 1).show();
            return;
        }
        String str = this.f433308d;
        if (x8.K0(str)) {
            co.a.makeText(topStoryFSVideoUI, topStoryFSVideoUI.getString(R.string.hsj), 1).show();
        } else {
            co.a.makeText(topStoryFSVideoUI, str, 1).show();
        }
    }
}
