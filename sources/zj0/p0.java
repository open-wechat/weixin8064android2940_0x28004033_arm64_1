package zj0;

import android.opengl.EGLContext;
import android.view.SurfaceView;
import com.tencent.maas.camerafun.MJAIGCParams;
import com.tencent.maas.camerafun.MJAudioFrame;
import com.tencent.maas.camerafun.MJAuditCaptureSettings;
import com.tencent.maas.camstudio.MJAIGCBridgeService;
import com.tencent.maas.camstudio.MJBeautyAdjustmentDesc;
import com.tencent.maas.camstudio.MJCDNBridgeService;
import com.tencent.maas.camstudio.MJCamFilterDesc;
import com.tencent.maas.camstudio.MJCamMusicDesc;
import com.tencent.maas.camstudio.MJCamMusicVolumeDesc;
import com.tencent.maas.camstudio.MJCamPreviewSettings;
import com.tencent.maas.camstudio.MJCamSegmentationDesc;
import com.tencent.maas.camstudio.MJCamSpatialDesc;
import com.tencent.maas.camstudio.MJCamTemplateInfo;
import com.tencent.maas.camstudio.MJCamTemplateOverridingParams;
import com.tencent.maas.camstudio.MJExposureCheckParams;
import com.tencent.maas.camstudio.frame.VideoFrame;
import com.tencent.maas.instamovie.MJRecordingSettings;
import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.moviecomposing.segments.GeographicInfo;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q2;

/* loaded from: classes6.dex */
public interface p0 {
    static /* synthetic */ Object A(p0 p0Var, VideoFrame videoFrame, String str, boolean z16, com.tencent.maas.camstudio.y yVar, boolean z17, boolean z18, Continuation continuation, int i16, Object obj) {
        if (obj == null) {
            return p0Var.Z(videoFrame, str, (i16 & 4) != 0 ? false : z16, (i16 & 8) != 0 ? com.tencent.maas.camstudio.y.PNG : yVar, (i16 & 16) != 0 ? false : z17, (i16 & 32) != 0 ? false : z18, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exportPhoto");
    }

    static /* synthetic */ Object K(p0 p0Var, boolean z16, Continuation continuation, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pausePreview");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        return p0Var.E(z16, continuation);
    }

    MJCamMusicVolumeDesc A0();

    Object B(boolean z16, Continuation continuation);

    void B0(com.tencent.maas.camstudio.b0 b0Var);

    Object C(String str, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, Continuation continuation);

    void C0(MJAudioFrame mJAudioFrame);

    Object D(String str, com.tencent.maas.camstudio.t tVar, Continuation continuation);

    void D0();

    Object E(boolean z16, Continuation continuation);

    Object F(Continuation continuation);

    Object F0(Continuation continuation);

    Object G(MJCamPreviewSettings mJCamPreviewSettings, Continuation continuation);

    Object G0(GeographicInfo geographicInfo, Continuation continuation);

    Object H(Continuation continuation);

    void H0(String str);

    Object I(Continuation continuation);

    int I0(String str, long j16, String str2, com.tencent.maas.camstudio.t tVar, com.tencent.maas.camstudio.q qVar);

    Object J(MJCamSpatialDesc mJCamSpatialDesc, Continuation continuation);

    EGLContext J0();

    void K0(SurfaceView surfaceView);

    void L(com.tencent.maas.camstudio.d0 d0Var);

    Object L0(List list, Continuation continuation);

    Object M(Continuation continuation);

    MJBeautyAdjustmentDesc N(String str);

    Object O(Continuation continuation);

    String P(String str);

    void Q(MJAIGCBridgeService mJAIGCBridgeService);

    Object R(MJBeautyAdjustmentDesc mJBeautyAdjustmentDesc, Continuation continuation);

    Object S(Continuation continuation);

    void T(com.tencent.maas.camstudio.a0 a0Var);

    Object U(Continuation continuation);

    boolean V(com.tencent.maas.material.g gVar);

    Object W(MJCamSegmentationDesc mJCamSegmentationDesc, Continuation continuation);

    void X(com.tencent.maas.camstudio.b0 b0Var);

    int Y(String str, com.tencent.maas.camstudio.p pVar, com.tencent.maas.camstudio.t tVar, di5.l lVar);

    Object Z(VideoFrame videoFrame, String str, boolean z16, com.tencent.maas.camstudio.y yVar, boolean z17, boolean z18, Continuation continuation);

    Object b0(String str, com.tencent.maas.camstudio.p pVar, com.tencent.maas.camstudio.t tVar, Continuation continuation);

    void c0(MJAIGCParams mJAIGCParams, com.tencent.maas.camstudio.b0 b0Var);

    void d0(VideoFrame videoFrame);

    Object e0(MJCamFilterDesc mJCamFilterDesc, Continuation continuation);

    Object f0(MJCamPreviewSettings mJCamPreviewSettings, di5.l lVar, Continuation continuation);

    void g0(String str, com.tencent.maas.camstudio.g0 g0Var);

    Object h0(qf.d dVar, Continuation continuation);

    void i(di5.l lVar);

    void i0(String str, String str2, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, com.tencent.maas.camstudio.b0 b0Var);

    void j(MJCDNBridgeService mJCDNBridgeService);

    MJCamMusicDesc k();

    Object k0(Continuation continuation);

    MJCamTemplateInfo l(String str, long j16);

    boolean l0();

    Object m(String str, com.tencent.maas.camstudio.t tVar, Continuation continuation);

    Object n0(Continuation continuation);

    Object o(MJCamMusicDesc mJCamMusicDesc, Continuation continuation);

    boolean o0(String str, long j16);

    Object p(Continuation continuation);

    void p0(com.tencent.maas.camstudio.f0 f0Var);

    void q();

    Object q0(String str, MJCamTemplateOverridingParams mJCamTemplateOverridingParams, Continuation continuation);

    Object r(MJCamMusicDesc mJCamMusicDesc, Continuation continuation);

    Object r0(String str, Continuation continuation);

    q2 release();

    void s(boolean z16);

    void s0(MJExposureCheckParams mJExposureCheckParams, com.tencent.maas.camstudio.e0 e0Var);

    Object t(MJCamMusicVolumeDesc mJCamMusicVolumeDesc, Continuation continuation);

    void t0(int i16);

    void u(float f16);

    Object u0(boolean z16, Continuation continuation);

    Object v0(Continuation continuation);

    Object w(com.tencent.maas.material.g gVar, Continuation continuation);

    void w0(com.tencent.maas.camstudio.b0 b0Var);

    void x0(MJMusicInfo mJMusicInfo, String str);

    void y(MJAssetInfo mJAssetInfo, String str, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, com.tencent.maas.camstudio.b0 b0Var);

    Object y0(Continuation continuation);

    void z0(boolean z16, com.tencent.maas.camstudio.h0 h0Var);
}
