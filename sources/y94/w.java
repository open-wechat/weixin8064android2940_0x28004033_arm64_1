package y94;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f433336d;

    public w(z zVar) {
        this.f433336d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f433336d;
        zVar.getFSVideoUIComponent().q4().f421616d = 2;
        if (zVar.getFSItemUIComponent() == null || ((d0) zVar.getFSItemUIComponent()).getAdapterPosition() != zVar.getFSVideoUIComponent().S2()) {
            zVar.getFSVideoUIComponent().v1(zVar.f421667z.u());
            zVar.getFSVideoUIComponent().q4().d(zVar.E);
            ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).da().a(zVar.getFSVideoUIComponent().v0(), zVar.E, zVar.f421667z.u(), 2, "");
        } else {
            zVar.p(!zVar.getFSVideoUIComponent().u1().f421706a, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
