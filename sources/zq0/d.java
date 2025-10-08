package zq0;

import android.view.View;
import bv4.n0;
import com.tencent.maas.camstudio.MJCamSpatialDesc;
import com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import js0.k5;
import js0.m7;
import zj0.l0;

/* loaded from: classes12.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CropView f446942d;

    public d(CropView cropView) {
        this.f446942d = cropView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/crop/CropView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m7 m7Var = (m7) ((l0) n0.c(l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new k5(m7Var, null), 3, null);
        CropView cropView = this.f446942d;
        MJCamSpatialDesc mJCamSpatialDesc = cropView.f65554p;
        if (mJCamSpatialDesc == null) {
            kotlin.jvm.internal.o.o("currentSpatialDesc");
            throw null;
        }
        zf.a flipMode = mJCamSpatialDesc.getFlipMode();
        int i16 = flipMode == null ? -1 : c.f446941a[flipMode.ordinal()];
        zf.a aVar = zf.a.Horizontal;
        if (i16 != 1) {
            if (i16 == 2) {
                aVar = zf.a.None;
            } else if (i16 == 3) {
                aVar = zf.a.HorizontalAndVertical;
            } else if (i16 == 4) {
                aVar = zf.a.Vertical;
            }
        }
        StringBuilder sb6 = new StringBuilder("Flip, ");
        MJCamSpatialDesc mJCamSpatialDesc2 = cropView.f65554p;
        if (mJCamSpatialDesc2 == null) {
            kotlin.jvm.internal.o.o("currentSpatialDesc");
            throw null;
        }
        sb6.append(mJCamSpatialDesc2.getFlipMode());
        sb6.append(" -> ");
        sb6.append(aVar);
        m2.j("MicroMsg.CropView", sb6.toString(), null);
        MJCamSpatialDesc mJCamSpatialDesc3 = cropView.f65554p;
        if (mJCamSpatialDesc3 == null) {
            kotlin.jvm.internal.o.o("currentSpatialDesc");
            throw null;
        }
        mJCamSpatialDesc3.f29414d = aVar;
        cropView.d();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/crop/CropView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
