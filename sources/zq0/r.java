package zq0;

import android.view.View;
import com.tencent.maas.camstudio.MJCamSpatialDesc;
import com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ di5.l f446959d;

    /* renamed from: e */
    public final /* synthetic */ CropView f446960e;

    public r(di5.l lVar, CropView cropView) {
        this.f446959d = lVar;
        this.f446960e = cropView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/crop/CropView$setExitOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MJCamSpatialDesc mJCamSpatialDesc = this.f446960e.f65554p;
        if (mJCamSpatialDesc == null) {
            kotlin.jvm.internal.o.o("currentSpatialDesc");
            throw null;
        }
        this.f446959d.invoke(mJCamSpatialDesc);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/crop/CropView$setExitOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
