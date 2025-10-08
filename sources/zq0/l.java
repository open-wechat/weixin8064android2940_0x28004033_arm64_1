package zq0;

import bv4.n0;
import com.tencent.maas.base.Vec2;
import com.tencent.maas.camstudio.MJCamSpatialDesc;
import com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropDrawView;
import com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropView;
import com.tencent.mm.sdk.platformtools.m2;
import js0.l5;
import js0.m7;
import js0.o5;
import zj0.l0;

/* loaded from: classes12.dex */
public final class l extends mo0.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CropView f446952a;

    public l(CropView cropView) {
        this.f446952a = cropView;
    }

    @Override // mo0.f
    public boolean a(mo0.h hVar) {
        CropDrawView cropDraw = this.f446952a.getCropDraw();
        cropDraw.f65539o = false;
        cropDraw.invalidate();
        return true;
    }

    @Override // mo0.f
    public void b(mo0.h hVar) {
        if (hVar != null) {
            CropView cropView = this.f446952a;
            MJCamSpatialDesc mJCamSpatialDesc = cropView.f65554p;
            if (mJCamSpatialDesc == null) {
                kotlin.jvm.internal.o.o("currentSpatialDesc");
                throw null;
            }
            float scale = mJCamSpatialDesc.getScale() * hVar.a();
            if (scale > 5.0f) {
                scale = 5.0f;
            }
            if (scale < 0.2f) {
                scale = 0.2f;
            }
            MJCamSpatialDesc mJCamSpatialDesc2 = cropView.f65554p;
            if (mJCamSpatialDesc2 == null) {
                kotlin.jvm.internal.o.o("currentSpatialDesc");
                throw null;
            }
            mJCamSpatialDesc2.getScale();
            MJCamSpatialDesc mJCamSpatialDesc3 = cropView.f65554p;
            if (mJCamSpatialDesc3 == null) {
                kotlin.jvm.internal.o.o("currentSpatialDesc");
                throw null;
            }
            mJCamSpatialDesc3.f29415e = scale;
            cropView.d();
        }
    }

    @Override // mo0.g, mo0.f
    public void c(mo0.h hVar) {
        if (hVar != null) {
            float f16 = hVar.f306038b - hVar.f306040d;
            CropView cropView = this.f446952a;
            float fWidth = f16 / cropView.getCropDraw().getClipRect().width();
            MJCamSpatialDesc mJCamSpatialDesc = cropView.f65554p;
            if (mJCamSpatialDesc == null) {
                kotlin.jvm.internal.o.o("currentSpatialDesc");
                throw null;
            }
            float f17 = fWidth * mJCamSpatialDesc.getViewPointSize().f29312x;
            float fHeight = (-(hVar.f306039c - hVar.f306041e)) / cropView.getCropDraw().getClipRect().height();
            MJCamSpatialDesc mJCamSpatialDesc2 = cropView.f65554p;
            if (mJCamSpatialDesc2 == null) {
                kotlin.jvm.internal.o.o("currentSpatialDesc");
                throw null;
            }
            float f18 = fHeight * mJCamSpatialDesc2.getViewPointSize().f29313y;
            MJCamSpatialDesc mJCamSpatialDesc3 = cropView.f65554p;
            if (mJCamSpatialDesc3 == null) {
                kotlin.jvm.internal.o.o("currentSpatialDesc");
                throw null;
            }
            mJCamSpatialDesc3.getPosition().f29312x += f17;
            MJCamSpatialDesc mJCamSpatialDesc4 = cropView.f65554p;
            if (mJCamSpatialDesc4 == null) {
                kotlin.jvm.internal.o.o("currentSpatialDesc");
                throw null;
            }
            mJCamSpatialDesc4.getPosition().f29313y += f18;
            MJCamSpatialDesc mJCamSpatialDesc5 = cropView.f65554p;
            if (mJCamSpatialDesc5 == null) {
                kotlin.jvm.internal.o.o("currentSpatialDesc");
                throw null;
            }
            Vec2 vec2M40clone = mJCamSpatialDesc5.getPosition().m40clone();
            kotlin.jvm.internal.o.f(vec2M40clone, "clone(...)");
            CropView.b(cropView);
            StringBuilder sb6 = new StringBuilder("gesture, move: (");
            sb6.append(f17);
            sb6.append(", ");
            sb6.append(f18);
            sb6.append("), position: ");
            sb6.append(vec2M40clone);
            sb6.append(", snapPosition: ");
            MJCamSpatialDesc mJCamSpatialDesc6 = cropView.f65554p;
            if (mJCamSpatialDesc6 == null) {
                kotlin.jvm.internal.o.o("currentSpatialDesc");
                throw null;
            }
            sb6.append(mJCamSpatialDesc6.getPosition());
            m2.j("MicroMsg.CropView", sb6.toString(), null);
            cropView.d();
        }
    }

    @Override // mo0.f
    public void d(mo0.h hVar) {
        m7 m7Var = (m7) ((l0) n0.c(l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new o5(m7Var, null), 3, null);
        m7 m7Var2 = (m7) ((l0) n0.c(l0.class));
        kotlinx.coroutines.l.d(m7Var2.ga(), null, null, new l5(m7Var2, null), 3, null);
        CropView cropView = this.f446952a;
        CropDrawView cropDraw = cropView.getCropDraw();
        cropDraw.f65539o = true;
        cropDraw.invalidate();
        CropDrawView cropDraw2 = cropView.getCropDraw();
        cropDraw2.f65537m = false;
        cropDraw2.f65538n = false;
        cropDraw2.invalidate();
        CropDrawView cropDraw3 = cropView.getCropDraw();
        cropDraw3.f65540p = false;
        cropDraw3.f65541q = false;
        cropDraw3.f65542r = false;
        cropDraw3.f65543s = false;
        cropDraw3.invalidate();
    }
}
