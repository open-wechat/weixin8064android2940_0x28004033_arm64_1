package z94;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import com.tencent.mm.plugin.topstory.ui.video.list.TopStoryListVideoUI;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f442952d;

    public r(z zVar) {
        this.f442952d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f442952d;
        if (zVar.getListItemUIComponent() != null && ((x94.m) zVar.getListItemUIComponent()).u() != ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).f165154p.f402234v) {
            ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).I.f421616d = 2;
            ((TopStoryListVideoUI) zVar.getListVideoUIComponent()).v1(zVar.f421667z.u());
            ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).I.d(zVar.E);
            ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).da().a(((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).f165154p, zVar.E, zVar.f421667z.u(), 2, "");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
