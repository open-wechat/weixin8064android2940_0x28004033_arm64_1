package yq0;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautifyPanel;
import com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BeautifyPanel f438470d;

    public b(BeautifyPanel beautifyPanel) {
        this.f438470d = beautifyPanel;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautifyPanel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = g.f438509d;
        BeautifyPanel beautifyPanel = this.f438470d;
        beautifyPanel.f65487g = gVar;
        MMCustomDraggableLayout.a(beautifyPanel.f65486f, false, 1, null);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautifyPanel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
