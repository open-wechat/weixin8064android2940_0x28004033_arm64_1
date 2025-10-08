package z94;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.ArrayList;
import java.util.UUID;

/* loaded from: classes14.dex */
public class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f442949d;

    public q(z zVar) {
        this.f442949d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f442949d;
        zVar.getClass();
        zVar.D = UUID.randomUUID().toString();
        c0 c0Var = zVar.G;
        e4 e4Var = c0Var.F;
        if (e4Var != null) {
            e4Var.d();
            c0Var.F.c(2000L, 2000L);
        }
        ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).I.f421616d = 2;
        ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).K.i(zVar.getListVideoUIComponent(), zVar.E, zVar.D, zVar.f421667z.u());
        zVar.k();
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
