package yq0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class v0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BeautyView f438646d;

    public v0(BeautyView beautyView) {
        this.f438646d = beautyView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautyView$initEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BeautyView beautyView = this.f438646d;
        androidx.recyclerview.widget.c2 adapter = beautyView.getRecyclerView().getAdapter();
        kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyAdapter");
        u uVar = (u) adapter;
        if (uVar.w()) {
            int i16 = 0;
            for (Object obj : uVar.f438634d) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                x xVar = (x) obj;
                if (xVar instanceof v) {
                    v vVar = (v) xVar;
                    float f16 = vVar.f438645e;
                    float f17 = vVar.f438644d;
                    if (!(f16 == f17)) {
                        vVar.f438645e = f17;
                        uVar.notifyItemChanged(i16);
                    }
                }
                i16 = i17;
            }
            v vVar2 = beautyView.f65497o;
            if (vVar2 != null) {
                beautyView.getSeekBar().setProgress(fi5.d.b(vVar2.f438645e * 100));
            }
            beautyView.f(new u0(beautyView));
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautyView$initEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
