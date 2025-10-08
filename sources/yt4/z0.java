package yt4;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.SystemClock;
import android.util.Pair;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sensitive.business.BusinessStackRecorder;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f439694d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f439695e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(e1 e1Var, Continuation continuation) {
        super(2, continuation);
        this.f439695e = e1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        z0 z0Var = new z0(this.f439695e, continuation);
        z0Var.f439694d = obj;
        return z0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z0 z0Var = (z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int i16;
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z16 = true;
        boolean z17 = Build.VERSION.SDK_INT > 29 && !a3.q();
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (z17) {
            i16 = 0;
        } else {
            i16 = 0;
            for (Map.Entry entry : k1.f439648a.entrySet()) {
                Object value = entry.getValue();
                String strC = ((du4.p) value).c();
                if (!(((strC == null || strC.length() == 0) ? z16 : false) ^ z16)) {
                    value = null;
                }
                du4.p pVar = (du4.p) value;
                if (pVar != null) {
                    p1 p1Var = new p1((String) entry.getKey(), pVar.c(), pVar.b());
                    oh5.l lVarA = p1Var.a();
                    Boolean bool = (Boolean) lVarA.f319907d;
                    if (bool.booleanValue()) {
                        i16++;
                        m1 m1Var = p1Var.f439676f;
                        Object obj2 = m1Var != null ? m1Var.f439656b : null;
                        if (obj2 != null) {
                            pVar.d(obj2);
                        }
                    } else {
                        eu4.g gVar = eu4.g.f224072a;
                        ah0.v.L(eu4.g.f224073b, false, new eu4.c(null, (String) entry.getKey()), 2, null);
                    }
                    StringBuilder sb6 = new StringBuilder("service ");
                    sb6.append((String) entry.getKey());
                    sb6.append(" hook ");
                    sb6.append(bool.booleanValue() ? oa.b.SUCCESS : StateEvent.ProcessResult.FAILED);
                    sb6.append(" , processName:");
                    sb6.append(com.tencent.mm.app.z.f51272c);
                    sb6.append(", errMsg:");
                    sb6.append((String) lVarA.f319908e);
                    m2.j("Kenneth-methodCall", sb6.toString(), null);
                    f0Var = f0Var2;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    m2.j("Kenneth-methodCall", "service " + ((String) entry.getKey()) + " hook failed, processName:" + com.tencent.mm.app.z.f51272c, null);
                }
                z16 = true;
            }
            eu4.g gVar2 = eu4.g.f224072a;
            ah0.v.L(eu4.g.f224073b, false, new eu4.f(SystemClock.uptimeMillis() - jUptimeMillis, i16), 2, null);
        }
        try {
            if (!(Build.VERSION.SDK_INT > 29 && !a3.q())) {
                i.f439635a.c();
            }
        } catch (Throwable th6) {
            eu4.g gVar3 = eu4.g.f224072a;
            ah0.v.L(eu4.g.f224073b, false, new eu4.c("HookContentProvider:", "HookContentProvider"), 2, null);
            Map map = e1.f439585f;
            this.f439695e.getClass();
            m2.j("Kenneth-methodCall", "hook provider failed:" + th6.getMessage() + ",size = 0", null);
        }
        if (kotlin.jvm.internal.o.b(com.tencent.mm.app.z.f51272c, "com.tencent.mm")) {
            if (eo.h.a(33)) {
                Context context = a3.f181960a;
                BusinessStackRecorder businessStackRecorderB = BusinessStackRecorder.f182699f.b();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.tencent.mm.sensitive.SENSITIVE_PAGE_ENTER");
                intentFilter.addAction("com.tencent.mm.sensitive.SENSITIVE_PAGE_EXIT");
                context.registerReceiver(businessStackRecorderB, intentFilter);
            } else {
                Context context2 = a3.f181960a;
                BusinessStackRecorder businessStackRecorderB2 = BusinessStackRecorder.f182699f.b();
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("com.tencent.mm.sensitive.SENSITIVE_PAGE_ENTER");
                intentFilter2.addAction("com.tencent.mm.sensitive.SENSITIVE_PAGE_EXIT");
                context2.registerReceiver(businessStackRecorderB2, intentFilter2, 4);
            }
        }
        zt4.b bVar = BusinessStackRecorder.f182699f;
        bVar.b().getClass();
        Context context3 = a3.f181960a;
        kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type android.app.Application");
        ((Application) context3).registerActivityLifecycleCallbacks(bVar.b());
        p45.b.f324399d.c(bVar.b());
        f fVar = f.f439588a;
        AppExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(new a());
        HashMap map2 = f.f439590c;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create("startActivityForResult", "(Landroid/content/Intent;I)V"));
        map2.put("android/app/Activity", arrayList);
        he0.a.h().k(map2, b.f439571a);
        HashMap map3 = f.f439589b;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Pair.create("open", "()Landroid/hardware/Camera;"));
        arrayList2.add(Pair.create("open", "(I)Landroid/hardware/Camera;"));
        arrayList2.add(Pair.create("startPreview", "()V"));
        arrayList2.add(Pair.create("release", "()V"));
        map3.put("android/hardware/Camera", arrayList2);
        he0.a.h().k(map3, new c());
        HashMap map4 = f.f439591d;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Pair.create("openCamera", "(Ljava/lang/String;Landroid/hardware/camera2/CameraDevice$StateCallback;Landroid/os/Handler;)V"));
        arrayList3.add(Pair.create("openCamera", "(Ljava/lang/String;Ljava/util/concurrent/Executor;Landroid/hardware/camera2/CameraDevice$StateCallback;)V"));
        map4.put("android/hardware/camera2/CameraManager", arrayList3);
        he0.a.h().k(map4, new d());
        HashMap map5 = s0.f439680a;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Pair.create("startRecording", "()V"));
        map5.put("android/media/AudioRecord", arrayList4);
        HashMap map6 = s0.f439681b;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(Pair.create("startLocalAudio", "()V"));
        map6.put("com/tencent/trtc/TRTCCloud", arrayList5);
        he0.a.h().k(map5, q0.f439677a);
        he0.a.h().k(map6, r0.f439679a);
        HashMap map7 = p.f439668b;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(Pair.create("exportToPublicDownloadDirImpl", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;"));
        arrayList6.add(Pair.create("exportImageImpl", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"));
        arrayList6.add(Pair.create("exportVideoImpl", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"));
        map7.put("com/tencent/mm/platformtools/ExportFileUtil", arrayList6);
        he0.a.h().k(map7, m.f439653a);
        HashMap map8 = p.f439669c;
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(Pair.create("saveBitmapToImage", "(Landroid/graphics/Bitmap;II;Ljava/lang/String;Z)Ljava/lang/String;"));
        map8.put("com/tencent/mm/sdk/platformtools/BitmapUtil", arrayList7);
        he0.a.h().k(map8, o.f439662a);
        m2.j("Kenneth-methodCall", "hook duration=" + (SystemClock.uptimeMillis() - jUptimeMillis) + ",successCount = " + i16 + ",count = " + k1.f439648a.size() + ",processName:" + com.tencent.mm.app.z.f51272c, null);
        return f0Var2;
    }
}
