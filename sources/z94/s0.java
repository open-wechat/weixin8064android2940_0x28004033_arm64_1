package z94;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.list.TopStoryListVideoUI;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;

/* loaded from: classes14.dex */
public class s0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryListVideoUI f442954d;

    public s0(TopStoryListVideoUI topStoryListVideoUI) {
        this.f442954d = topStoryListVideoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j1.u().d().x(y2.USERINFO_TOP_STORY_SHORT_VIDEO_FS_SCROLL_TIPS_INT, 1);
        TopStoryListVideoUI topStoryListVideoUI = this.f442954d;
        topStoryListVideoUI.K.k();
        View view2 = topStoryListVideoUI.f165191t1;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$9", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$9", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        topStoryListVideoUI.f165162x.c(topStoryListVideoUI);
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
