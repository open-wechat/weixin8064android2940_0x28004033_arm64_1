package yp1;

import android.view.View;
import java.util.ArrayList;
import vp1.z;
import xp1.v;

/* loaded from: classes13.dex */
public class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ up1.a f438317d;

    /* renamed from: e */
    public final /* synthetic */ q f438318e;

    public l(q qVar, up1.a aVar) {
        this.f438318e = qVar;
        this.f438317d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q qVar = this.f438318e;
        qVar.f438334g.setPressed(false);
        qVar.f438333f.setPressed(false);
        if (qVar.f438339l || qVar.f438340m) {
            qVar.f438338k = false;
        }
        xp1.c cVar = v.f425836c;
        Boolean boolValueOf = Boolean.valueOf(!qVar.f438338k);
        z zVar = qVar.f438328a;
        if (zVar != null) {
            zVar.d(cVar, boolValueOf);
        }
        boolean z16 = !qVar.f438338k;
        qVar.f438338k = z16;
        q.a(qVar, view, z16);
        q.b(qVar, this.f438317d);
        qVar.f438339l = false;
        qVar.f438340m = false;
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
