package yl0;

import android.os.Bundle;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.ZoomState;
import androidx.lifecycle.g0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f437559d;

    /* renamed from: e */
    public final /* synthetic */ z f437560e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(z zVar, Continuation continuation) {
        super(2, continuation);
        this.f437560e = zVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f437560e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Camera camera;
        CameraInfo cameraInfo;
        g0 zoomState;
        ZoomState zoomState2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f437559d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            i2 i2Var = this.f437560e.f437626t;
            em0.g gVar = em0.g.f222066h;
            Bundle bundle = new Bundle();
            z zVar = this.f437560e;
            if (zVar.f384197n.f4300c && (camera = zVar.A) != null && (cameraInfo = camera.getCameraInfo()) != null && (zoomState = cameraInfo.getZoomState()) != null && (zoomState2 = (ZoomState) zoomState.getValue()) != null) {
                bundle.putFloat("camera_float_1", zoomState2.getMinZoomRatio());
                bundle.putFloat("camera_float_2", zoomState2.getMaxZoomRatio());
                bundle.putFloat("camera_float_3", zoomState2.getZoomRatio());
            }
            bundle.putInt("camera_int_3", 0);
            bundle.putBoolean("camera_boolean", !zVar.f384197n.f4300c);
            oh5.l lVar = new oh5.l(gVar, bundle);
            this.f437559d = 1;
            ((g3) i2Var).emit(lVar, this);
            if (f0Var == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
