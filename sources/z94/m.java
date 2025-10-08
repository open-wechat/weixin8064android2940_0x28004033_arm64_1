package z94;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f442941d;

    public m(z zVar) {
        this.f442941d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f442941d;
        if (!((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).K.f421715e) {
            m2.j("MicroMsg.TopStory.TopStoryListVideoContainer", "no video play now", null);
        } else {
            if (zVar.G.getVideoTotalTime() - zVar.G.getmPosition() < 2) {
                m2.j("MicroMsg.TopStory.TopStoryListVideoContainer", "cannot change play status in last 2 seconds", null);
                ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).I.d(zVar.E);
            if (((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).K.d()) {
                ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).K.h();
                e4 e4Var = zVar.G.F;
                if (e4Var != null) {
                    e4Var.d();
                }
            } else {
                ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).K.k();
                c0 c0Var = zVar.G;
                e4 e4Var2 = c0Var.F;
                if (e4Var2 != null) {
                    e4Var2.d();
                    c0Var.F.c(2000L, 2000L);
                }
            }
            zVar.k();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
