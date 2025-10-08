package yq0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.MakeupView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class d3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MakeupView f438496d;

    public d3(MakeupView makeupView) {
        this.f438496d = makeupView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/MakeupView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = MakeupView.f65521m;
        this.f438496d.a();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/MakeupView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
