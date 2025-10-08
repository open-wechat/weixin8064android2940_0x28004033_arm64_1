package y94;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.fs.TopStoryFSVideoUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class q0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TopStoryFSVideoUI f433325d;

    public q0(TopStoryFSVideoUI topStoryFSVideoUI) {
        this.f433325d = topStoryFSVideoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TopStoryFSVideoUI topStoryFSVideoUI = this.f433325d;
        topStoryFSVideoUI.H.a();
        Intent intent = new Intent();
        intent.putExtra("key_video_play_info", x8.c1(topStoryFSVideoUI.H.f421619g, ";"));
        intent.putExtra("key_search_id", topStoryFSVideoUI.f165171m.f402225m);
        topStoryFSVideoUI.setResult(-1, intent);
        if (!topStoryFSVideoUI.A.U(2, false)) {
            topStoryFSVideoUI.finish();
        }
        if (!topStoryFSVideoUI.f165184z.p2(2)) {
            topStoryFSVideoUI.finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
