package yf3;

import android.view.View;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class c5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d5 f435448d;

    public c5(d5 d5Var) {
        this.f435448d = d5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/ContactWidgetBottleContact$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f435448d.f435483g.i();
        a.h(this, "com/tencent/mm/plugin/profile/ui/ContactWidgetBottleContact$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
