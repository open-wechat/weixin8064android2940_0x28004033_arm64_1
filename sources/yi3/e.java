package yi3;

import com.tencent.mm.autogen.mmdata.rpt.CameraActionsLogStruct;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f437068a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static CameraActionsLogStruct f437069b = null;

    /* renamed from: c, reason: collision with root package name */
    public static String f437070c = "";

    /* renamed from: d, reason: collision with root package name */
    public static String f437071d = "";

    /* renamed from: e, reason: collision with root package name */
    public static String f437072e = "";

    /* renamed from: f, reason: collision with root package name */
    public static int f437073f;

    public final void a(int i16) {
        StringBuilder sb6 = new StringBuilder("setContentType >> ");
        sb6.append(i16);
        sb6.append(", ");
        CameraActionsLogStruct cameraActionsLogStruct = f437069b;
        sb6.append(cameraActionsLogStruct != null ? cameraActionsLogStruct.f52802o : null);
        m2.j("MicroMsg.ImproveRecordReporter", sb6.toString(), null);
        CameraActionsLogStruct cameraActionsLogStruct2 = f437069b;
        if (cameraActionsLogStruct2 == null) {
            return;
        }
        cameraActionsLogStruct2.f52796i = i16;
    }

    public final void b(int i16) {
        StringBuilder sb6 = new StringBuilder("setCurrentLight >> ");
        CameraActionsLogStruct cameraActionsLogStruct = f437069b;
        sb6.append(cameraActionsLogStruct != null ? cameraActionsLogStruct.f52802o : null);
        sb6.append(", ");
        sb6.append(i16);
        m2.j("MicroMsg.ImproveRecordReporter", sb6.toString(), null);
        CameraActionsLogStruct cameraActionsLogStruct2 = f437069b;
        if (cameraActionsLogStruct2 == null) {
            return;
        }
        cameraActionsLogStruct2.f52803p = i16;
    }

    public final void c(int i16) {
        StringBuilder sb6 = new StringBuilder("setEnterScene >> ");
        sb6.append(i16);
        sb6.append(", ");
        CameraActionsLogStruct cameraActionsLogStruct = f437069b;
        sb6.append(cameraActionsLogStruct != null ? cameraActionsLogStruct.f52802o : null);
        m2.j("MicroMsg.ImproveRecordReporter", sb6.toString(), null);
        CameraActionsLogStruct cameraActionsLogStruct2 = f437069b;
        if (cameraActionsLogStruct2 == null) {
            return;
        }
        cameraActionsLogStruct2.f52791d = i16;
    }

    public final void d() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        f437070c = String.valueOf(jCurrentTimeMillis);
        m2.j("MicroMsg.ImproveRecordReporter", "setEnterTimeStamp >> " + jCurrentTimeMillis + ", " + f437070c, null);
        CameraActionsLogStruct cameraActionsLogStruct = new CameraActionsLogStruct();
        f437069b = cameraActionsLogStruct;
        cameraActionsLogStruct.f52793f = jCurrentTimeMillis;
        cameraActionsLogStruct.f52802o = cameraActionsLogStruct.b("CameraSessionID", f437070c, true);
        CameraActionsLogStruct cameraActionsLogStruct2 = f437069b;
        if (cameraActionsLogStruct2 == null) {
            return;
        }
        cameraActionsLogStruct2.C = cameraActionsLogStruct2.b("CameraEnterSessionID", f437071d, true);
    }

    public final void e(int i16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder("setExitResult >> ");
        sb6.append(i16);
        sb6.append(", ");
        CameraActionsLogStruct cameraActionsLogStruct = f437069b;
        sb6.append(cameraActionsLogStruct != null ? cameraActionsLogStruct.f52802o : null);
        sb6.append(", ");
        sb6.append(jCurrentTimeMillis);
        m2.j("MicroMsg.ImproveRecordReporter", sb6.toString(), null);
        CameraActionsLogStruct cameraActionsLogStruct2 = f437069b;
        if (cameraActionsLogStruct2 != null) {
            cameraActionsLogStruct2.f52792e = i16;
        }
        if (cameraActionsLogStruct2 != null) {
            cameraActionsLogStruct2.f52794g = jCurrentTimeMillis;
        }
        if (cameraActionsLogStruct2 != null) {
            cameraActionsLogStruct2.D = cameraActionsLogStruct2.b("ChatUserName", f437072e, true);
        }
        CameraActionsLogStruct cameraActionsLogStruct3 = f437069b;
        if (cameraActionsLogStruct3 != null) {
            cameraActionsLogStruct3.E = f437073f;
        }
        if (cameraActionsLogStruct3 != null) {
            cameraActionsLogStruct3.k();
        }
    }

    public final void f(int i16) {
        StringBuilder sb6 = new StringBuilder("setFinalContentSource >> ");
        sb6.append(i16);
        sb6.append(", ");
        CameraActionsLogStruct cameraActionsLogStruct = f437069b;
        sb6.append(cameraActionsLogStruct != null ? cameraActionsLogStruct.f52802o : null);
        m2.j("MicroMsg.ImproveRecordReporter", sb6.toString(), null);
        CameraActionsLogStruct cameraActionsLogStruct2 = f437069b;
        if (cameraActionsLogStruct2 == null) {
            return;
        }
        cameraActionsLogStruct2.f52795h = i16;
    }

    public final void g(int i16) {
        StringBuilder sb6 = new StringBuilder("setFlashLightStatus >> ");
        sb6.append(i16);
        sb6.append(", ");
        CameraActionsLogStruct cameraActionsLogStruct = f437069b;
        sb6.append(cameraActionsLogStruct != null ? cameraActionsLogStruct.f52802o : null);
        m2.j("MicroMsg.ImproveRecordReporter", sb6.toString(), null);
        CameraActionsLogStruct cameraActionsLogStruct2 = f437069b;
        if (cameraActionsLogStruct2 == null) {
            return;
        }
        cameraActionsLogStruct2.f52797j = i16;
    }

    public final void h(int i16) {
        m2.j("MicroMsg.ImproveRecordReporter", "setRecordVideoResult >> code: " + i16, null);
        CameraActionsLogStruct cameraActionsLogStruct = new CameraActionsLogStruct();
        cameraActionsLogStruct.f52809v = i16;
        cameraActionsLogStruct.k();
    }

    public final void i(int i16) {
        StringBuilder sb6 = new StringBuilder("setVideoDuration >> ");
        CameraActionsLogStruct cameraActionsLogStruct = f437069b;
        sb6.append(cameraActionsLogStruct != null ? cameraActionsLogStruct.f52802o : null);
        sb6.append(", ");
        sb6.append(i16);
        m2.j("MicroMsg.ImproveRecordReporter", sb6.toString(), null);
        CameraActionsLogStruct cameraActionsLogStruct2 = f437069b;
        if (cameraActionsLogStruct2 == null) {
            return;
        }
        cameraActionsLogStruct2.f52801n = i16;
    }
}
