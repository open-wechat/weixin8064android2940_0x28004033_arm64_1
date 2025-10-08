package yq0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BeautyView f438658d;

    public w0(BeautyView beautyView) {
        this.f438658d = beautyView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautyView$initEvent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = BeautyView.f65488w;
        this.f438658d.d();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautyView$initEvent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
