package z75;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public final class j0 implements com.tencent.mm.plugin.vqm.g {

    /* renamed from: b */
    public static final h0 f442609b = new h0(null);

    /* renamed from: c */
    public static final oh5.g f442610c = oh5.h.a(g0.f442598d);

    /* renamed from: a */
    public boolean f442611a;

    public j0() {
        i0 i0Var = new i0(this);
        m2.j("vqm", "init account ...", null);
        bv4.n0.c(y20.i.class);
        if (!com.tencent.mm.plugin.vqm.b.f167309b.a()) {
            m2.j("vqm", "it is not enable!", null);
            return;
        }
        com.tencent.mm.plugin.voipmp.platform.c.f167268b.launch();
        i0Var.alive();
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_vqm_am_enable, false)) {
            m2.j("vqm", "clicfg_vqm_am_enable is enable.", null);
            Object systemService = a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ActivityManager activityManager = (ActivityManager) systemService;
            if (Build.VERSION.SDK_INT >= 30) {
                m2.j("vqm", "query last process exit reasons ... ", null);
                List<ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(a3.f181961b, 0, 0);
                kotlin.jvm.internal.o.f(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
                if (historicalProcessExitReasons.isEmpty()) {
                    m2.j("vqm", "none reasons!", null);
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : historicalProcessExitReasons) {
                        if (kotlin.jvm.internal.o.b(((ApplicationExitInfo) obj).getProcessName(), z9.f182649a)) {
                            arrayList.add(obj);
                        }
                    }
                    List listQ0 = ph5.n0.Q0(arrayList);
                    if (listQ0.isEmpty()) {
                        m2.j("vqm", "none wechat reasons!", null);
                    } else {
                        ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) ph5.n0.V(listQ0);
                        m2.j("vqm", "infolist = " + listQ0 + ", lastProcExitReasons = " + listQ0, null);
                        com.tencent.mm.plugin.vqm.r rVar = com.tencent.mm.plugin.vqm.r.VQMProfileInfoMatrixRebootUnknown;
                        switch (applicationExitInfo.getReason()) {
                            case 1:
                                rVar = com.tencent.mm.plugin.vqm.r.VQMProfileInfoMatrixRebootExitSelfForAndroid;
                                break;
                            case 2:
                                rVar = com.tencent.mm.plugin.vqm.r.VQMProfileInfoMatrixRebootSignaledForAndroid;
                                break;
                            case 3:
                                rVar = com.tencent.mm.plugin.vqm.r.VQMProfileInfoMatrixRebootLowMemoryForAndroid;
                                break;
                            case 4:
                                rVar = com.tencent.mm.plugin.vqm.r.VQMProfileInfoMatrixRebootCrashForAndroid;
                                break;
                            case 5:
                                rVar = com.tencent.mm.plugin.vqm.r.VQMProfileInfoMatrixRebootNativeCrashForAndroid;
                                break;
                            case 6:
                                rVar = com.tencent.mm.plugin.vqm.r.VQMProfileInfoMatrixRebootANRForAndroid;
                                break;
                            case 7:
                                rVar = com.tencent.mm.plugin.vqm.r.VQMProfileInfoMatrixRebootInitializationFailureForAndroid;
                                break;
                            case 8:
                                rVar = com.tencent.mm.plugin.vqm.r.VQMProfileInfoMatrixRebootPermissionChangeForAndroid;
                                break;
                            case 9:
                                rVar = com.tencent.mm.plugin.vqm.r.VQMProfileInfoMatrixRebootExcessiveResourceUsageForAndroid;
                                break;
                            case 10:
                                rVar = com.tencent.mm.plugin.vqm.r.VQMProfileInfoMatrixRebootUserRequestedForAndroid;
                                break;
                            case 11:
                                rVar = com.tencent.mm.plugin.vqm.r.VQMProfileInfoMatrixRebootUserStoppedForAndroid;
                                break;
                            case 12:
                                rVar = com.tencent.mm.plugin.vqm.r.VQMProfileInfoMatrixRebootDependencyDiedForAndroid;
                                break;
                            case 13:
                                rVar = com.tencent.mm.plugin.vqm.r.VQMProfileInfoMatrixRebootOtherForAndroid;
                                break;
                            case 14:
                                rVar = com.tencent.mm.plugin.vqm.r.VQMProfileInfoMatrixRebootFreezerForAndroid;
                                break;
                            case 15:
                                rVar = com.tencent.mm.plugin.vqm.r.VQMProfileInfoMatrixRebootPackageStateChangeForAndroid;
                                break;
                            case 16:
                                rVar = com.tencent.mm.plugin.vqm.r.VQMProfileInfoMatrixRebootPackageUpdatedForAndroid;
                                break;
                        }
                        com.tencent.mm.plugin.vqm.a aVar = com.tencent.mm.plugin.vqm.a.f167286b;
                        com.tencent.mm.plugin.vqm.b0 b0Var = com.tencent.mm.plugin.vqm.b0.Matrix;
                        com.tencent.mm.plugin.vqm.p pVar = new com.tencent.mm.plugin.vqm.p();
                        pVar.C = rVar;
                        pVar.f167411J[23] = true;
                        aVar.e(b0Var, pVar.toByteArrayOrNull());
                    }
                }
            } else {
                m2.j("vqm", "it is not supporting to query last process exit reasons!", null);
            }
        }
        com.tencent.mm.plugin.vqm.a aVar2 = com.tencent.mm.plugin.vqm.a.f167286b;
        aVar2.a(new com.tencent.mm.plugin.vqm.f(this));
        aVar2.launch();
    }

    public final void a() {
        m2.j("vqm", "VQMManager end ...", null);
        if (!com.tencent.mm.plugin.vqm.b.f167309b.a()) {
            m2.j("vqm", "it is not enable!", null);
            return;
        }
        com.tencent.mm.plugin.vqm.a aVar = com.tencent.mm.plugin.vqm.a.f167286b;
        kotlin.jvm.internal.o.f(aVar, "getInstance(...)");
        aVar.b();
    }
}
