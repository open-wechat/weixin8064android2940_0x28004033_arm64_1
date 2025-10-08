package zq0;

import android.view.View;
import com.tencent.maas.camstudio.MJCamSpatialDesc;
import com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropView;

/* loaded from: classes12.dex */
public final class q implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ CropView f446957d;

    /* renamed from: e */
    public final /* synthetic */ MJCamSpatialDesc f446958e;

    public q(CropView cropView, MJCamSpatialDesc mJCamSpatialDesc) {
        this.f446957d = cropView;
        this.f446958e = mJCamSpatialDesc;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        view.removeOnLayoutChangeListener(this);
        MJCamSpatialDesc mJCamSpatialDesc = this.f446958e;
        float f16 = mJCamSpatialDesc.getViewPointSize().f29312x / mJCamSpatialDesc.getViewPointSize().f29313y;
        CropView cropView = this.f446957d;
        CropView.c(cropView, f16);
        cropView.d();
    }
}
