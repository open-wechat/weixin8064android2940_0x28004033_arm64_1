package yi3;

import com.tencent.mm.autogen.mmdata.rpt.SightVideoLogStruct;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes13.dex */
public final class j {

    /* renamed from: c */
    public static long f437089c;

    /* renamed from: a */
    public static final j f437087a = new j();

    /* renamed from: b */
    public static SightVideoLogStruct f437088b = new SightVideoLogStruct();

    /* renamed from: d */
    public static final ArrayList f437090d = new ArrayList();

    public final void a() {
        SightVideoLogStruct sightVideoLogStruct = f437088b;
        sightVideoLogStruct.f57478m = sightVideoLogStruct.b("RouterLog", b(), true);
        m2.j("MicroMsg.VideoWidgetReporter", "videoWidgetReporter doReport >> " + f437089c + ", " + f437088b.n(), null);
        SightVideoLogStruct sightVideoLogStruct2 = f437088b;
        if (sightVideoLogStruct2.H != 0 && f437089c != 0) {
            sightVideoLogStruct2.k();
        }
        f437089c = 0L;
    }

    public final String b() {
        StringBuilder sb6 = new StringBuilder();
        Iterator it = f437090d.iterator();
        while (it.hasNext()) {
            sb6.append((String) it.next());
            sb6.append("#");
        }
        String string = sb6.toString();
        o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }

    public final void c(int i16) {
        m2.j("MicroMsg.VideoWidgetReporter", "setABAPramsUseDaemon >> " + i16, null);
        f437088b.f57481p = i16;
    }

    public final void d(String workTagId) {
        o.g(workTagId, "workTagId");
        m2.j("MicroMsg.VideoWidgetReporter", "setBackgroundWorkTagId >> workTagId: ".concat(workTagId), null);
        SightVideoLogStruct sightVideoLogStruct = f437088b;
        sightVideoLogStruct.U = sightVideoLogStruct.b("BackgroundWorkId", workTagId, true);
    }

    public final void e(lf0.g gVar) {
        StringBuilder sb6 = new StringBuilder("setCameraDataJSON >> ");
        sb6.append(gVar != null);
        m2.j("MicroMsg.VideoWidgetReporter", sb6.toString(), null);
        if (gVar == null) {
            return;
        }
        f437088b.f57474i = gVar.optBoolean("isUseCamera2") ? 2 : 1;
        f437088b.f57488w = gVar.optInt("CameraOpenCost");
        f437088b.f57489x = gVar.optInt("CameraFirstFrameCost");
        f437088b.f57490y = gVar.optInt("HighRecordStopWaitTime");
        f437088b.f57491z = gVar.optInt("LowRecordStopWaitTime");
        SightVideoLogStruct sightVideoLogStruct = f437088b;
        sightVideoLogStruct.A = sightVideoLogStruct.b("RecordMuxerType", gVar.optBoolean("RecordMuxerType") ? "ffmpeg" : "mp4v2", true);
        SightVideoLogStruct sightVideoLogStruct2 = f437088b;
        long jOptLong = sightVideoLogStruct2.I;
        if (jOptLong == 0) {
            jOptLong = gVar.optLong("OpenCameraTimeStamp");
        }
        sightVideoLogStruct2.I = jOptLong;
        SightVideoLogStruct sightVideoLogStruct3 = f437088b;
        long jOptLong2 = sightVideoLogStruct3.f57468J;
        if (jOptLong2 == 0) {
            jOptLong2 = gVar.optLong("StartPreviewTimeStamp");
        }
        sightVideoLogStruct3.f57468J = jOptLong2;
        SightVideoLogStruct sightVideoLogStruct4 = f437088b;
        long jOptLong3 = sightVideoLogStruct4.K;
        if (jOptLong3 == 0) {
            jOptLong3 = gVar.optLong("PreviewSuccessTImeStamp");
        }
        sightVideoLogStruct4.K = jOptLong3;
    }

    public final void f(int i16) {
        m2.j("MicroMsg.VideoWidgetReporter", "setCaptureHevcEncode:" + i16, null);
        f437088b.R = (long) i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(RecordConfigProvider recordConfigProvider) {
        String str;
        m2.j("MicroMsg.VideoWidgetReporter", "setConfigProvider", null);
        SightVideoLogStruct sightVideoLogStruct = f437088b;
        if (recordConfigProvider == null || (str = recordConfigProvider.A) == null) {
            str = "";
        }
        sightVideoLogStruct.f57479n = sightVideoLogStruct.b("EditPathList", str, true);
        f437088b.f57483r = (recordConfigProvider != null ? o.b(recordConfigProvider.f146469u, Boolean.TRUE) : 0) ^ 1;
        SightVideoLogStruct sightVideoLogStruct2 = f437088b;
        sightVideoLogStruct2.E = sightVideoLogStruct2.b("ConfigParam", String.valueOf(recordConfigProvider != null ? recordConfigProvider.f146462n : null), true);
    }

    public final void h(int... editMaterials) {
        o.g(editMaterials, "editMaterials");
        m2.j("MicroMsg.VideoWidgetReporter", "setEditElementList", null);
        lf0.g gVar = new lf0.g();
        gVar.o("emoji", editMaterials[0]);
        gVar.o(MimeTypes.BASE_TYPE_TEXT, editMaterials[1]);
        gVar.o("music", editMaterials[2]);
        String string = gVar.toString();
        o.f(string, "toString(...)");
        SightVideoLogStruct sightVideoLogStruct = f437088b;
        sightVideoLogStruct.f57480o = sightVideoLogStruct.b("EditElementList", i0.r(string, ",", ";", false), true);
    }

    public final void i(int i16) {
        m2.j("MicroMsg.VideoWidgetReporter", "setEnterScene >> " + i16, null);
        f437088b.f57470e = i16;
    }

    public final void j(int i16, long j16) {
        m2.j("MicroMsg.VideoWidgetReporter", "exitType: " + i16 + ", sendType: " + j16, null);
        SightVideoLogStruct sightVideoLogStruct = f437088b;
        sightVideoLogStruct.f57487v = i16;
        sightVideoLogStruct.D = j16;
    }

    public final void k(long j16) {
        m2.j("MicroMsg.VideoWidgetReporter", "setFinishRecordTimeStamp >> " + j16, null);
        f437088b.M = j16;
    }

    public final void l(long j16) {
        m2.j("MicroMsg.VideoWidgetReporter", "setInitRouterTimeStamp >> timeStamp: " + j16, null);
        if (f437089c != 0) {
            m2.j("MicroMsg.VideoWidgetReporter", "videoWidgetReporter doReport In setInitRouterTImeStamp", null);
            SightVideoLogStruct sightVideoLogStruct = f437088b;
            sightVideoLogStruct.f57478m = sightVideoLogStruct.b("RouterLog", b(), true);
            f437088b.k();
        }
        m2.j("MicroMsg.VideoWidgetReporter", "videoWidgetReporter doReset", null);
        f437088b = new SightVideoLogStruct();
        f437090d.clear();
        f437089c = j16;
        f437088b.H = j16;
    }

    public final void m(int i16) {
        m2.j("MicroMsg.VideoWidgetReporter", "setJumpToThirdApp >> " + i16, null);
        f437088b.f57486u = i16;
    }

    public final void n(String videoPath) {
        String string;
        o.g(videoPath, "videoPath");
        m2.j("MicroMsg.VideoWidgetReporter", "setMixVideoInfo >> ".concat(videoPath), null);
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(videoPath, true);
        long jL = w6.l(videoPath) / 1024;
        m2.j("MicroMsg.VideoWidgetReporter", "setMixVideoInfo >> fileSize: " + jL + " KB", null);
        SightVideoLogStruct sightVideoLogStruct = f437088b;
        sightVideoLogStruct.G = sightVideoLogStruct.b("MixVideoInfo", (bVarC == null || (string = bVarC.toString()) == null) ? "" : i0.r(string, ",", ";", false), true);
        f437088b.V = jL;
    }

    public final void o(int i16) {
        m2.j("MicroMsg.VideoWidgetReporter", "setMuxResult >> " + i16, null);
        f437088b.f57484s = i16;
        j(1, 1L);
    }

    public final void p(String videoPath) {
        String string;
        o.g(videoPath, "videoPath");
        m2.j("MicroMsg.VideoWidgetReporter", "setPhotoAlbumVideoInfo >> ".concat(videoPath), null);
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(videoPath, true);
        SightVideoLogStruct sightVideoLogStruct = f437088b;
        sightVideoLogStruct.F = sightVideoLogStruct.b("PhotoAlbumVideoInfo", (bVarC == null || (string = bVarC.toString()) == null) ? "" : i0.r(string, ",", ";", false), true);
    }

    public final void q(boolean z16) {
        m2.j("MicroMsg.VideoWidgetReporter", "setRecordCameraRet >> type: " + z16, null);
        f437088b.f57475j = !z16 ? 1 : 0;
    }

    public final void r(String str) {
        String string;
        m2.j("MicroMsg.VideoWidgetReporter", "setRecordHighBitrateVideo >> filePath: " + str, null);
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        SightVideoLogStruct sightVideoLogStruct = f437088b;
        if (bVarC == null || (string = bVarC.toString()) == null) {
            string = "";
        }
        sightVideoLogStruct.f57476k = sightVideoLogStruct.b("RecordHighBitrateVideo", string, true);
    }

    public final void s(String str) {
        String string;
        m2.j("MicroMsg.VideoWidgetReporter", "setRecordLowBitrateVideo >> filePath: " + str, null);
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        SightVideoLogStruct sightVideoLogStruct = f437088b;
        if (bVarC == null || (string = bVarC.toString()) == null) {
            string = "";
        }
        sightVideoLogStruct.f57477l = sightVideoLogStruct.b("RecordLowBitrateVideo", string, true);
    }

    public final void t(int i16) {
        m2.j("MicroMsg.VideoWidgetReporter", "setSNSDoubleCheck >> " + i16, null);
        f437088b.f57485t = i16;
    }

    public final void u(long j16) {
        m2.j("MicroMsg.VideoWidgetReporter", "setStartRecordTimeStamp >> " + j16, null);
        f437088b.L = j16;
    }

    public final void v(int i16) {
        m2.j("MicroMsg.VideoWidgetReporter", "setTecEnterScene >> type: " + i16, null);
        f437088b.T = i16;
    }

    public final void w(int i16) {
        m2.j("MicroMsg.VideoWidgetReporter", "setUseDaemon >> " + i16, null);
        f437088b.f57482q = i16;
    }
}
