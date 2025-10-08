package z94;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f442945d;

    public o(z zVar) {
        this.f442945d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f442945d;
        if (zVar.C == x94.f.MOBILE_NET) {
            ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).H.f421706a = true;
            zVar.A.m4(2);
        }
        if (((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).H.b()) {
            zVar.C = x94.f.UNKNOWN;
            if (((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).K.f421715e) {
                ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).K.k();
                zVar.k();
            } else {
                zVar.p(true, false);
            }
            oh4.a.a(19);
        } else {
            oh4.a.a(20);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
