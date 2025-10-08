package zq0;

import android.view.View;
import bv4.n0;
import com.tencent.maas.camstudio.MJCamSpatialDesc;
import com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import js0.m7;
import js0.n5;
import zj0.l0;

/* loaded from: classes12.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CropView f446940d;

    public b(CropView cropView) {
        this.f446940d = cropView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/crop/CropView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m7 m7Var = (m7) ((l0) n0.c(l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new n5(m7Var, null), 3, null);
        CropView cropView = this.f446940d;
        MJCamSpatialDesc mJCamSpatialDesc = cropView.f65554p;
        if (mJCamSpatialDesc == null) {
            kotlin.jvm.internal.o.o("currentSpatialDesc");
            throw null;
        }
        zf.b rotationMode = mJCamSpatialDesc.getRotationMode();
        int i16 = rotationMode == null ? -1 : a.f446939a[rotationMode.ordinal()];
        zf.b bVar = zf.b.CW90;
        if (i16 != 1) {
            if (i16 == 2) {
                bVar = zf.b.CW180;
            } else if (i16 == 3) {
                bVar = zf.b.CCW90;
            } else if (i16 == 4) {
                bVar = zf.b.None;
            }
        }
        StringBuilder sb6 = new StringBuilder("Rotate, ");
        MJCamSpatialDesc mJCamSpatialDesc2 = cropView.f65554p;
        if (mJCamSpatialDesc2 == null) {
            kotlin.jvm.internal.o.o("currentSpatialDesc");
            throw null;
        }
        sb6.append(mJCamSpatialDesc2.getRotationMode());
        sb6.append("-> ");
        sb6.append(bVar);
        m2.j("MicroMsg.CropView", sb6.toString(), null);
        MJCamSpatialDesc mJCamSpatialDesc3 = cropView.f65554p;
        if (mJCamSpatialDesc3 == null) {
            kotlin.jvm.internal.o.o("currentSpatialDesc");
            throw null;
        }
        mJCamSpatialDesc3.f29413c = bVar;
        cropView.d();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/crop/CropView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
