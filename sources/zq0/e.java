package zq0;

import android.view.View;
import bv4.n0;
import com.tencent.maas.camstudio.MJCamSpatialDesc;
import com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import js0.m5;
import js0.m7;
import zj0.l0;

/* loaded from: classes12.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CropView f446943d;

    public e(CropView cropView) {
        this.f446943d = cropView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/crop/CropView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m7 m7Var = (m7) ((l0) n0.c(l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new m5(m7Var, null), 3, null);
        StringBuilder sb6 = new StringBuilder("Reset, ");
        CropView cropView = this.f446943d;
        MJCamSpatialDesc mJCamSpatialDesc = cropView.f65554p;
        if (mJCamSpatialDesc == null) {
            kotlin.jvm.internal.o.o("currentSpatialDesc");
            throw null;
        }
        sb6.append(mJCamSpatialDesc);
        sb6.append(" -> ");
        MJCamSpatialDesc mJCamSpatialDesc2 = cropView.f65553o;
        if (mJCamSpatialDesc2 == null) {
            kotlin.jvm.internal.o.o("initSpatialDesc");
            throw null;
        }
        sb6.append(mJCamSpatialDesc2);
        m2.j("MicroMsg.CropView", sb6.toString(), null);
        MJCamSpatialDesc mJCamSpatialDesc3 = cropView.f65554p;
        if (mJCamSpatialDesc3 == null) {
            kotlin.jvm.internal.o.o("currentSpatialDesc");
            throw null;
        }
        MJCamSpatialDesc mJCamSpatialDesc4 = cropView.f65553o;
        if (mJCamSpatialDesc4 == null) {
            kotlin.jvm.internal.o.o("initSpatialDesc");
            throw null;
        }
        mJCamSpatialDesc3.f29413c = mJCamSpatialDesc4.getRotationMode();
        MJCamSpatialDesc mJCamSpatialDesc5 = cropView.f65554p;
        if (mJCamSpatialDesc5 == null) {
            kotlin.jvm.internal.o.o("currentSpatialDesc");
            throw null;
        }
        MJCamSpatialDesc mJCamSpatialDesc6 = cropView.f65553o;
        if (mJCamSpatialDesc6 == null) {
            kotlin.jvm.internal.o.o("initSpatialDesc");
            throw null;
        }
        mJCamSpatialDesc5.f29414d = mJCamSpatialDesc6.getFlipMode();
        MJCamSpatialDesc mJCamSpatialDesc7 = cropView.f65554p;
        if (mJCamSpatialDesc7 == null) {
            kotlin.jvm.internal.o.o("currentSpatialDesc");
            throw null;
        }
        MJCamSpatialDesc mJCamSpatialDesc8 = cropView.f65553o;
        if (mJCamSpatialDesc8 == null) {
            kotlin.jvm.internal.o.o("initSpatialDesc");
            throw null;
        }
        mJCamSpatialDesc7.f29412b = mJCamSpatialDesc8.getScaleMode();
        MJCamSpatialDesc mJCamSpatialDesc9 = cropView.f65554p;
        if (mJCamSpatialDesc9 == null) {
            kotlin.jvm.internal.o.o("currentSpatialDesc");
            throw null;
        }
        MJCamSpatialDesc mJCamSpatialDesc10 = cropView.f65553o;
        if (mJCamSpatialDesc10 == null) {
            kotlin.jvm.internal.o.o("initSpatialDesc");
            throw null;
        }
        mJCamSpatialDesc9.f29415e = mJCamSpatialDesc10.getScale();
        MJCamSpatialDesc mJCamSpatialDesc11 = cropView.f65554p;
        if (mJCamSpatialDesc11 == null) {
            kotlin.jvm.internal.o.o("currentSpatialDesc");
            throw null;
        }
        MJCamSpatialDesc mJCamSpatialDesc12 = cropView.f65553o;
        if (mJCamSpatialDesc12 == null) {
            kotlin.jvm.internal.o.o("initSpatialDesc");
            throw null;
        }
        mJCamSpatialDesc11.f29416f = mJCamSpatialDesc12.getPosition().m40clone();
        cropView.d();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/crop/CropView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
