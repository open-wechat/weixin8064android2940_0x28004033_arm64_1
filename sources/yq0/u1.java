package yq0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.FaceEffectView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class u1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceEffectView f438639d;

    public u1(FaceEffectView faceEffectView) {
        this.f438639d = faceEffectView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/FaceEffectView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FaceEffectView.f65505m;
        this.f438639d.a();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/FaceEffectView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
