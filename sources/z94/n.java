package z94;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.list.TopStoryListVideoUI;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f442943d;

    public n(z zVar) {
        this.f442943d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((TopStoryListVideoUI) this.f442943d.getListVideoUIComponent()).v();
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
