package yp1;

import android.view.View;
import java.util.ArrayList;
import vp1.z;

/* loaded from: classes10.dex */
public class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z f438321d;

    /* renamed from: e */
    public final /* synthetic */ up1.a f438322e;

    /* renamed from: f */
    public final /* synthetic */ q f438323f;

    public n(q qVar, z zVar, up1.a aVar) {
        this.f438323f = qVar;
        this.f438321d = zVar;
        this.f438322e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qp1.k kVar = new qp1.k();
        z zVar = this.f438321d;
        if (zVar != null) {
            vp1.d.q().r(kVar, zVar.c(), true, true, false, false, true);
        } else {
            vp1.d.q().r(kVar, null, true, true, false, false, true);
        }
        q.b(this.f438323f, this.f438322e);
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
