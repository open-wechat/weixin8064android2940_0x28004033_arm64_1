package y94;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f433326d;

    public r(z zVar) {
        this.f433326d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f433326d;
        a fSItemUIComponent = zVar.getFSItemUIComponent();
        int iU = zVar.f421667z.u();
        d0 d0Var = (d0) fSItemUIComponent;
        x94.b bVar = d0Var.f421722d;
        d0Var.q(bVar, bVar.B(), d0Var.f433280h, iU);
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
