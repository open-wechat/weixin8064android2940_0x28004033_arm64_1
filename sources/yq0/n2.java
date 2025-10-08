package yq0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.FilterView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class n2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FilterView f438581d;

    public n2(FilterView filterView) {
        this.f438581d = filterView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/FilterView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FilterView.f65512n;
        this.f438581d.b();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/FilterView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
