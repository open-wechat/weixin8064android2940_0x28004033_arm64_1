package ym0;

import android.graphics.Point;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f437746a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static CameraManager f437747b = null;

    /* renamed from: c, reason: collision with root package name */
    public static String f437748c = null;

    /* renamed from: d, reason: collision with root package name */
    public static int f437749d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static Point f437750e = null;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f437751f = true;

    /* renamed from: g, reason: collision with root package name */
    public static boolean f437752g = false;

    /* renamed from: h, reason: collision with root package name */
    public static boolean f437753h = true;

    /* renamed from: i, reason: collision with root package name */
    public static boolean f437754i;

    /* renamed from: j, reason: collision with root package name */
    public static boolean f437755j;

    /* renamed from: k, reason: collision with root package name */
    public static String f437756k;

    /* renamed from: l, reason: collision with root package name */
    public static int f437757l;

    /* renamed from: m, reason: collision with root package name */
    public static int f437758m;

    /* renamed from: n, reason: collision with root package name */
    public static boolean f437759n;

    /* renamed from: o, reason: collision with root package name */
    public static di5.l f437760o;

    /* renamed from: p, reason: collision with root package name */
    public static Boolean f437761p;

    /* renamed from: q, reason: collision with root package name */
    public static ArrayList f437762q;

    /* renamed from: r, reason: collision with root package name */
    public static ArrayList f437763r;

    /* renamed from: s, reason: collision with root package name */
    public static ArrayList f437764s;

    static {
        int[] iArr = ln0.c.f298815a;
        f437754i = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_camera_use_video_stabilization_switch, true);
        f437755j = true;
        f437757l = 40;
        f437758m = 40;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0068 A[EDGE_INSN: B:72:0x0068->B:30:0x0068 BREAK  A[LOOP:1: B:14:0x003c->B:75:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[LOOP:1: B:14:0x003c->B:75:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(android.hardware.camera2.CaptureRequest.Builder r12, java.util.List r13) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ym0.c.a(android.hardware.camera2.CaptureRequest$Builder, java.util.List):int");
    }

    public final String b(int i16) {
        Integer num;
        CameraManager cameraManager = f437747b;
        String str = null;
        String[] cameraIdList = cameraManager != null ? cameraManager.getCameraIdList() : null;
        if (cameraIdList != null) {
            int length = cameraIdList.length;
            int i17 = 0;
            while (true) {
                if (i17 >= length) {
                    break;
                }
                String str2 = cameraIdList[i17];
                CameraManager cameraManager2 = f437747b;
                CameraCharacteristics cameraCharacteristics = cameraManager2 != null ? cameraManager2.getCameraCharacteristics(str2) : null;
                if ((cameraCharacteristics == null || (num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)) == null || num.intValue() != i16) ? false : true) {
                    str = str2;
                    break;
                }
                i17++;
            }
        }
        if (str != null) {
            return str;
        }
        m2.e("MicroMsg.CameraUtil", "can not find the id: %s in camera manage", Integer.valueOf(i16));
        return String.valueOf(i16);
    }

    public final Size[] c() {
        CameraCharacteristics cameraCharacteristics;
        String strB = f437748c;
        if (strB == null) {
            strB = b(1);
        }
        CameraManager cameraManager = f437747b;
        StreamConfigurationMap streamConfigurationMap = (cameraManager == null || (cameraCharacteristics = cameraManager.getCameraCharacteristics(strB)) == null) ? null : (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        Size[] outputSizes = streamConfigurationMap != null ? streamConfigurationMap.getOutputSizes(35) : null;
        o.d(outputSizes);
        d(outputSizes, "image");
        return outputSizes;
    }

    public final void d(Size[] sizeArr, String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (Size size : sizeArr) {
            stringBuffer.append("size: " + size.getHeight() + ',' + size.getWidth() + " ratios " + ((size.getHeight() * 1.0d) / size.getWidth()) + "||");
        }
        m2.j("MicroMsg.CameraUtil", "Print currentCamera " + f437748c + " support " + str + " sizes " + ((Object) stringBuffer), null);
    }

    public final void e(CaptureRequest.Builder builder) throws NoSuchMethodException, SecurityException {
        o.g(builder, "builder");
        ArrayList<an0.a> arrayList = f437762q;
        if (arrayList != null) {
            for (an0.a aVar : arrayList) {
                m2.j("MicroMsg.CameraUtil", "close effect :  " + aVar.f4598f, null);
                Object obj = aVar.f4595c;
                o.d(obj);
                zm0.b.a(builder, aVar, false, obj);
            }
        }
    }

    public final void f(boolean z16, CaptureRequest.Builder builder) {
        o.g(builder, "builder");
        if (ln0.c.c()) {
            if (z16) {
                builder.set(CaptureRequest.FLASH_MODE, 1);
                return;
            } else {
                builder.set(CaptureRequest.FLASH_MODE, 0);
                return;
            }
        }
        if (z16) {
            builder.set(CaptureRequest.FLASH_MODE, 2);
        } else {
            builder.set(CaptureRequest.FLASH_MODE, 0);
        }
    }
}
