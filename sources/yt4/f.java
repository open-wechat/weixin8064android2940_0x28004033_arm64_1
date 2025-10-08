package yt4;

import android.os.Build;
import android.util.Log;
import com.tencent.mm.autogen.events.CameraKitOperateEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class f {

    /* renamed from: e, reason: collision with root package name */
    public static long f439592e;

    /* renamed from: a, reason: collision with root package name */
    public static final f f439588a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f439589b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f439590c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f439591d = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f439593f = oh5.h.a(e.f439584d);

    public static final void a(f fVar, int i16, int i17, String str) {
        fVar.getClass();
        CameraKitOperateEvent cameraKitOperateEvent = new CameraKitOperateEvent();
        dl.p1 p1Var = cameraKitOperateEvent.f51371g;
        p1Var.f213804a = i16;
        p1Var.f213805b = i17;
        p1Var.f213806c = str;
        m2.j("CameraHooker", "publish event type:" + i16 + " event:" + cameraKitOperateEvent + " scene:" + str, null);
        cameraKitOperateEvent.e();
    }

    public static final void b(f fVar, String str, Throwable th6, String... strArr) {
        fVar.getClass();
        fVar.c(str, th6, new LinkedHashMap(), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final void c(String str, Throwable th6, Map map, String... strArr) {
        if (((Boolean) ((oh5.n) f439593f).getValue()).booleanValue()) {
            Throwable th7 = (vs4.c.a() || v9.f182561c) ? th6 : null;
            String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
            String strA = zn.d.a();
            String strReplace = th7 == null ? "" : Log.getStackTraceString(th7).replace('\n', ';').replace("\t", "");
            String str2 = strArr2.length >= 1 ? strArr2[0] : "";
            String str3 = strArr2.length >= 2 ? strArr2[1] : "";
            String str4 = strArr2.length >= 3 ? strArr2[2] : "";
            String str5 = strArr2.length >= 4 ? strArr2[3] : "";
            map.put("key5", strArr2.length >= 5 ? strArr2[4] : "");
            map.put("dev-fingerprint", Build.FINGERPRINT);
            map.put("dev-romInfo", eo.e0.a());
            String strB = zn.c.b(map);
            m2.j("MicroMsg.CompatReporter", "#reportCommon: " + str, null);
            zn.c.a(1, 0, str, strA, strReplace, str2, str3, str4, str5, strB);
        }
    }
}
