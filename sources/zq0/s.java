package zq0;

import android.view.View;
import com.tencent.maas.camstudio.MJCamSpatialDesc;
import com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ di5.l f446961d;

    /* renamed from: e */
    public final /* synthetic */ CropView f446962e;

    public s(di5.l lVar, CropView cropView) {
        this.f446961d = lVar;
        this.f446962e = cropView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/crop/CropView$setExitOnClickListener$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MJCamSpatialDesc mJCamSpatialDesc = this.f446962e.f65553o;
        if (mJCamSpatialDesc == null) {
            kotlin.jvm.internal.o.o("initSpatialDesc");
            throw null;
        }
        this.f446961d.invoke(mJCamSpatialDesc);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/crop/CropView$setExitOnClickListener$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
