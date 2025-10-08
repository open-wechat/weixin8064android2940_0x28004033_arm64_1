package yq0;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautifyPanel;
import com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BeautifyPanel f438497d;

    public e(BeautifyPanel beautifyPanel) {
        this.f438497d = beautifyPanel;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautifyPanel$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = g.f438512g;
        BeautifyPanel beautifyPanel = this.f438497d;
        beautifyPanel.f65487g = gVar;
        MMCustomDraggableLayout.a(beautifyPanel.f65486f, false, 1, null);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautifyPanel$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
