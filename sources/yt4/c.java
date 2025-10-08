package yt4;

import android.app.ActivityManager;
import android.hardware.Camera;
import android.os.Process;
import android.os.SystemClock;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes8.dex */
public final class c implements ie0.c {
    @Override // ie0.c
    public Object a(String str, String str2, String str3, String str4, String str5, Object obj, Object[] objArr) {
        int i16;
        int i17;
        int previewFrameRate;
        Object[] objArr2 = objArr;
        f fVar = f.f439588a;
        Object obj2 = null;
        m2.j("CameraHooker", "[CameraHooker] method:" + str4 + ",methodDec:" + str5 + ",caller:" + obj, null);
        if (str4 != null) {
            int iHashCode = str4.hashCode();
            int iHashCode2 = 0;
            if (iHashCode != -452631290) {
                if (iHashCode != 3417674) {
                    if (iHashCode == 1090594823 && str4.equals("release")) {
                        if (obj instanceof Camera) {
                            Camera camera = (Camera) obj;
                            f.a(f.f439588a, 1, 3, camera.getParameters().get("wechat-scene"));
                            camera.release();
                            iHashCode2 = camera.hashCode();
                        }
                        m2.j("CameraHooker", "on camera release " + iHashCode2, null);
                        return null;
                    }
                } else if (str4.equals("open")) {
                    if (kotlin.jvm.internal.o.b(str5, "()Landroid/hardware/Camera;")) {
                        if (fu4.t.b(fu4.t.f233727a, str4, null, 2, null)) {
                            m2.s("CameraHooker", "openCamera return", null);
                            f.b(f.f439588a, "openCameraHook", new Throwable(), "3", "return");
                            return null;
                        }
                        try {
                            m2.j("CameraHooker", "on camera open", null);
                            Camera cameraOpen = Camera.open();
                            f fVar2 = f.f439588a;
                            f.b(fVar2, "openCameraHook", new Throwable(), "1");
                            f.a(fVar2, 1, 1, cameraOpen.getParameters().get("wechat-scene"));
                            return cameraOpen;
                        } catch (Throwable th6) {
                            f fVar3 = f.f439588a;
                            m2.n("CameraHooker", th6, "openCamera failed", new Object[0]);
                            f.b(f.f439588a, "openCameraHook", th6, "2", th6.getMessage());
                            tn.n.f365950a.e(th6);
                            throw th6;
                        }
                    }
                    if (kotlin.jvm.internal.o.b(str5, "(I)Landroid/hardware/Camera;")) {
                        if (fu4.t.b(fu4.t.f233727a, str4, null, 2, null)) {
                            f.b(f.f439588a, "openCameraIdHook", new Throwable(), "3", "return");
                            return null;
                        }
                        if (objArr2 != null) {
                            if (!(!(objArr2.length == 0))) {
                                objArr2 = null;
                            }
                            if (objArr2 != null) {
                                if (!(objArr2[0] instanceof Integer)) {
                                    objArr2 = null;
                                }
                                if (objArr2 != null) {
                                    Object obj3 = objArr2[0];
                                    kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.Int");
                                    int iIntValue = ((Integer) obj3).intValue();
                                    try {
                                        m2.j("CameraHooker", "on camera open: " + iIntValue, null);
                                        Camera cameraOpen2 = Camera.open(iIntValue);
                                        f fVar4 = f.f439588a;
                                        f.b(fVar4, "openCameraIdHook", new Throwable(), "1", "", "id-" + iIntValue);
                                        f.a(fVar4, 1, 1, cameraOpen2.getParameters().get("wechat-scene"));
                                        return cameraOpen2;
                                    } catch (Throwable th7) {
                                        f fVar5 = f.f439588a;
                                        m2.n("CameraHooker", th7, "openCameraId failed, id = " + iIntValue, new Object[0]);
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                                        linkedHashMap.put("permission", Boolean.valueOf(pp4.u.h(a3.f181960a, "android.permission.CAMERA")));
                                        linkedHashMap.put("fg", Boolean.valueOf(!AppExplicitBackgroundOwner.INSTANCE.isBackground()));
                                        linkedHashMap.put("fgResumeDuringMin", Long.valueOf(f.f439592e <= 0 ? -1L : (SystemClock.uptimeMillis() - f.f439592e) / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL));
                                        linkedHashMap.put("fgResumeDuringSec", Long.valueOf(f.f439592e <= 0 ? -1L : (SystemClock.uptimeMillis() - f.f439592e) / 1000));
                                        String str6 = com.tencent.matrix.lifecycle.owners.f0.f34132a;
                                        linkedHashMap.put("recentScene", com.tencent.matrix.lifecycle.owners.f0.f34148q);
                                        linkedHashMap.put("visibleScene", com.tencent.matrix.lifecycle.owners.f0.f34153v);
                                        Object systemService = a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                                        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                                        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
                                        kotlin.jvm.internal.o.f(runningAppProcesses, "getRunningAppProcesses(...)");
                                        Iterator<T> it = runningAppProcesses.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            Object next = it.next();
                                            if (((ActivityManager.RunningAppProcessInfo) next).pid == Process.myPid()) {
                                                obj2 = next;
                                                break;
                                            }
                                        }
                                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj2;
                                        if (runningAppProcessInfo != null) {
                                            linkedHashMap.put("importance", Integer.valueOf(runningAppProcessInfo.importance));
                                        }
                                        f.f439588a.c("openCameraIdHook", th7, linkedHashMap, "2", th7.getMessage(), "id-" + iIntValue);
                                        tn.n.f365950a.e(th7);
                                        throw th7;
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (str4.equals("startPreview")) {
                if (obj instanceof Camera) {
                    Camera camera2 = (Camera) obj;
                    camera2.startPreview();
                    Camera.Size previewSize = camera2.getParameters().getPreviewSize();
                    int i18 = previewSize.width;
                    i17 = previewSize.height;
                    previewFrameRate = camera2.getParameters().getPreviewFrameRate();
                    int iHashCode3 = camera2.hashCode();
                    f.a(f.f439588a, 1, 2, camera2.getParameters().get("wechat-scene"));
                    i16 = i18;
                    iHashCode2 = iHashCode3;
                } else {
                    i16 = 0;
                    i17 = 0;
                    previewFrameRate = 0;
                }
                m2.j("CameraHooker", "on camera startPreview " + iHashCode2 + ": " + i16 + '-' + i17 + ", fps " + previewFrameRate, null);
            }
        }
        return null;
    }
}
