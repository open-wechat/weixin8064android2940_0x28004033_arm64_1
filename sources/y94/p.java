package y94;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f433322d;

    public p(z zVar) {
        this.f433322d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f433322d;
        if (zVar.getFSVideoUIComponent().B2().f421715e) {
            c0 c0Var = zVar.G;
            if (!(c0Var instanceof g1) && c0Var.getVideoTotalTime() - zVar.G.getmPosition() < 2) {
                m2.j("MicroMsg.TopStory.TopStoryFSVideoContainer", "cannot change play status in last 2 seconds", null);
                ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            zVar.getFSVideoUIComponent().q4().d(zVar.E);
            if (zVar.getFSVideoUIComponent().B2().d()) {
                zVar.getFSVideoUIComponent().B2().h();
                zVar.G.C();
            } else {
                zVar.getFSVideoUIComponent().B2().k();
                zVar.G.B();
            }
            zVar.k();
        } else {
            m2.j("MicroMsg.TopStory.TopStoryFSVideoContainer", "no video play now", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
