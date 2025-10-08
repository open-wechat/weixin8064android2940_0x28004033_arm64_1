package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.RecommendDeleteContactUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class fb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RecommendDeleteContactUI f435546d;

    public fb(RecommendDeleteContactUI recommendDeleteContactUI) {
        this.f435546d = recommendDeleteContactUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/RecommendDeleteContactUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f435546d.finish();
        a.h(this, "com/tencent/mm/plugin/profile/ui/RecommendDeleteContactUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
