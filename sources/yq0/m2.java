package yq0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.FilterView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class m2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FilterView f438572d;

    public m2(FilterView filterView) {
        this.f438572d = filterView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/FilterView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FilterView.f65512n;
        this.f438572d.b();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/FilterView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
