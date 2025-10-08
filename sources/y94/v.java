package y94;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class v implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f433334d;

    public v(z zVar) {
        this.f433334d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f433334d;
        if (zVar.C == x94.f.MOBILE_NET) {
            zVar.getFSVideoUIComponent().u1().f421706a = true;
            zVar.A.m4(2);
        }
        if (zVar.getFSVideoUIComponent().u1().b()) {
            zVar.C = x94.f.UNKNOWN;
            if (zVar.getFSVideoUIComponent().B2().f421715e) {
                zVar.getFSVideoUIComponent().B2().k();
            } else {
                zVar.p(true, false);
            }
            oh4.a.a(19);
        } else {
            oh4.a.a(20);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
