package yp1;

import android.view.View;
import java.util.ArrayList;
import vp1.z;
import xp1.v;

/* loaded from: classes13.dex */
public class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ up1.a f438326d;

    /* renamed from: e */
    public final /* synthetic */ q f438327e;

    public p(q qVar, up1.a aVar) {
        this.f438327e = qVar;
        this.f438326d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xp1.b bVar = v.f425834a;
        q qVar = this.f438327e;
        Boolean boolValueOf = Boolean.valueOf(!qVar.f438341n);
        z zVar = qVar.f438328a;
        if (zVar != null) {
            zVar.d(bVar, boolValueOf);
        }
        boolean z16 = !qVar.f438341n;
        qVar.f438341n = z16;
        q.a(qVar, view, z16);
        q.b(qVar, this.f438326d);
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
