package y94;

import android.media.AudioManager;
import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.fs.TopStoryFSVideoUI;
import java.util.ArrayList;
import wq4.ja6;

/* loaded from: classes14.dex */
public class r0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TopStoryFSVideoUI f433327d;

    public r0(TopStoryFSVideoUI topStoryFSVideoUI) {
        this.f433327d = topStoryFSVideoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TopStoryFSVideoUI topStoryFSVideoUI = this.f433327d;
        ja6 ja6Var = topStoryFSVideoUI.f165171m;
        if (ja6Var.f402236x) {
            ja6Var.f402236x = false;
            if (topStoryFSVideoUI.M6() == 0) {
                sn.a.c((AudioManager) topStoryFSVideoUI.getContext().getSystemService("audio"), 3, 1, 0);
            }
        } else {
            ja6Var.f402236x = true;
        }
        topStoryFSVideoUI.P6();
        topStoryFSVideoUI.t();
        topStoryFSVideoUI.m();
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
