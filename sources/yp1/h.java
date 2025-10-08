package yp1;

import android.view.View;
import com.tencent.mm.plugin.component.editor.EditorUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ up1.a f438308d;

    /* renamed from: e */
    public final /* synthetic */ q f438309e;

    public h(q qVar, up1.a aVar) {
        this.f438309e = qVar;
        this.f438308d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q qVar = this.f438309e;
        View view2 = qVar.f438329b;
        char c16 = (view2 == null || view2.getVisibility() == 8) ? (char) 0 : qVar.f438331d.getVisibility() == 0 ? (char) 3 : (char) 1;
        up1.a aVar = this.f438308d;
        if (c16 == 1) {
            ((EditorUI) aVar).c7(false, 0L);
            qVar.c(3, 100L);
        } else if (c16 == 3) {
            ((EditorUI) aVar).c7(true, 50L);
            qVar.c(1, 0L);
        } else if (c16 == 2) {
            qVar.c(3, 0L);
        }
        aVar.u0(1L);
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
