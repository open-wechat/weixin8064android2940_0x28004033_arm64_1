package y94;

import android.view.View;
import java.util.ArrayList;
import java.util.UUID;

/* loaded from: classes14.dex */
public class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f433337d;

    public x(z zVar) {
        this.f433337d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f433337d;
        zVar.getClass();
        zVar.D = UUID.randomUUID().toString();
        zVar.G.B();
        zVar.getFSVideoUIComponent().q4().f421616d = 2;
        zVar.getFSVideoUIComponent().B2().i(zVar.getFSVideoUIComponent(), zVar.E, zVar.D, zVar.f421667z.u());
        zVar.k();
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
