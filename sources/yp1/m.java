package yp1;

import android.view.View;
import java.util.ArrayList;
import vp1.z;
import xp1.v;

/* loaded from: classes13.dex */
public class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ up1.a f438319d;

    /* renamed from: e */
    public final /* synthetic */ q f438320e;

    public m(q qVar, up1.a aVar) {
        this.f438320e = qVar;
        this.f438319d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q qVar = this.f438320e;
        qVar.f438332e.setPressed(false);
        qVar.f438334g.setPressed(false);
        if (qVar.f438338k || qVar.f438340m) {
            qVar.f438339l = false;
        }
        xp1.j jVar = v.f425837d;
        Boolean boolValueOf = Boolean.valueOf(!qVar.f438339l);
        z zVar = qVar.f438328a;
        if (zVar != null) {
            zVar.d(jVar, boolValueOf);
        }
        boolean z16 = !qVar.f438339l;
        qVar.f438339l = z16;
        q.a(qVar, view, z16);
        q.b(qVar, this.f438319d);
        qVar.f438338k = false;
        qVar.f438340m = false;
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
