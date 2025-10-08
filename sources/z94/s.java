package z94;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import java.util.ArrayList;
import java.util.UUID;
import mh4.l2;
import wq4.ja6;
import wq4.ma6;

/* loaded from: classes14.dex */
public class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f442953d;

    public s(z zVar) {
        this.f442953d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ja6 ja6Var = new ja6();
        z zVar = this.f442953d;
        ja6Var.f402224i = ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).f165154p.f402224i;
        ja6Var.f402230r = UUID.randomUUID().toString();
        ja6Var.f402221f = ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).f165154p.f402225m;
        ja6Var.f402222g = ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).f165154p.f402222g;
        ja6Var.f402219d = zVar.E.V.f404806h;
        ja6Var.f402220e = ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).f165154p.f402220e;
        ja6Var.f402227o = zVar.E.V;
        ja6Var.f402226n = "topstory";
        ja6Var.f402225m = ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).f165154p.f402225m;
        ma6 ma6Var = zVar.E;
        ja6Var.f402223h = ma6Var.f404818v;
        ja6Var.f402227o.L = ma6Var.L;
        ja6Var.f402229q.addAll(ma6Var.V.W);
        TopStoryBaseVideoUI topStoryBaseVideoUI = (TopStoryBaseVideoUI) zVar.getListVideoUIComponent();
        topStoryBaseVideoUI.getClass();
        l2.r(topStoryBaseVideoUI, ja6Var);
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
