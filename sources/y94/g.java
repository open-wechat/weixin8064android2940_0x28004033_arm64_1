package y94;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f433297d;

    public g(z zVar) {
        this.f433297d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f433297d;
        if (zVar.getFSItemUIComponent() != null && ((d0) zVar.getFSItemUIComponent()).getAdapterPosition() != zVar.getFSVideoUIComponent().S2()) {
            zVar.getFSVideoUIComponent().q4().f421616d = 2;
            zVar.getFSVideoUIComponent().v1(zVar.f421667z.u());
            zVar.getFSVideoUIComponent().q4().d(zVar.E);
            ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).da().a(zVar.getFSVideoUIComponent().v0(), zVar.E, zVar.f421667z.u(), 2, "");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
