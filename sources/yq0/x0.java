package yq0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BeautyView f438661d;

    public x0(BeautyView beautyView) {
        this.f438661d = beautyView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautyView$initEvent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = BeautyView.f65488w;
        this.f438661d.d();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautyView$initEvent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
