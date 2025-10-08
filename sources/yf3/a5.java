package yf3;

import android.view.View;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class a5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b5 f435369d;

    public a5(b5 b5Var) {
        this.f435369d = b5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/ContactWidgetBizInfo$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f435369d.i();
        a.h(this, "com/tencent/mm/plugin/profile/ui/ContactWidgetBizInfo$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
