package yp1;

import android.view.View;
import java.util.ArrayList;
import vp1.z;
import xp1.s;
import xp1.v;

/* loaded from: classes13.dex */
public class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ up1.a f438324d;

    /* renamed from: e */
    public final /* synthetic */ q f438325e;

    public o(q qVar, up1.a aVar) {
        this.f438325e = qVar;
        this.f438324d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q qVar = this.f438325e;
        qVar.f438332e.setPressed(false);
        qVar.f438333f.setPressed(false);
        if (qVar.f438339l || qVar.f438338k) {
            qVar.f438340m = false;
        }
        s sVar = v.f425835b;
        Boolean boolValueOf = Boolean.valueOf(!qVar.f438340m);
        z zVar = qVar.f438328a;
        if (zVar != null) {
            zVar.d(sVar, boolValueOf);
        }
        boolean z16 = !qVar.f438340m;
        qVar.f438340m = z16;
        q.a(qVar, view, z16);
        q.b(qVar, this.f438324d);
        qVar.f438339l = false;
        qVar.f438338k = false;
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
