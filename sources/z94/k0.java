package z94;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.list.TopStoryListVideoUI;
import java.util.ArrayList;
import x94.l1;

/* loaded from: classes14.dex */
public class k0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryListVideoUI f442938d;

    public k0(TopStoryListVideoUI topStoryListVideoUI) {
        this.f442938d = topStoryListVideoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TopStoryListVideoUI topStoryListVideoUI = this.f442938d;
        l1 l1Var = topStoryListVideoUI.K;
        if (l1Var.f421715e && l1Var.f421713c.getItemUIComponent() != null) {
            topStoryListVideoUI.K.f421713c.getItemUIComponent().t();
            topStoryListVideoUI.K.f421713c.getItemUIComponent().m();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
