package zq;

import com.tencent.kinda.framework.ExtensionsOfHKOfflinePayServicesIn_boot;
import com.tencent.kinda.framework.ExtensionsOfOfflinePayTsmServicesIn_boot;
import com.tencent.kinda.framework.ExtensionsOfWxCrossServicesIn_boot;
import com.tencent.kinda.framework.HKOfflinePayServices;
import com.tencent.kinda.framework.OfflinePayTsmServices;
import com.tencent.kinda.framework.WxCrossServices;
import com.tencent.kinda.framework.api.ExtensionsOfIHKOfflinePayServicesIn_boot;
import com.tencent.kinda.framework.api.ExtensionsOfIOfflinePayTsmServicesIn_boot;
import com.tencent.kinda.framework.api.IHKOfflinePayServices;
import com.tencent.kinda.framework.api.IOfflinePayTsmServices;
import com.tencent.kinda.framework.app.ExtensionsOfSubCoreKindaIn_boot;
import com.tencent.kinda.framework.app.SubCoreKinda;
import com.tencent.kinda.framework.jsapi.ExtensionsOfKindaJSInvokeListenerIn_boot;
import com.tencent.kinda.framework.jsapi.KindaJSInvokeListener;
import com.tencent.kinda.framework.widget.tools.ExtensionsOfKindaStaticActivityLifeCycleCallbacksIn_boot;
import com.tencent.kinda.framework.widget.tools.KindaStaticActivityLifeCycleCallbacks;
import com.tencent.mars.smc.ExtensionsOfUDRKVCommReportFeatureServiceIn_boot;
import com.tencent.mars.smc.UDRKVCommReportFeatureService;
import com.tencent.mm.accessibility.feature.AccExptService;
import com.tencent.mm.accessibility.feature.AccStaticForegroundListener;
import com.tencent.mm.accessibility.feature.AccStaticReportDisplayListener;
import com.tencent.mm.accessibility.feature.AccessibilityService;
import com.tencent.mm.accessibility.feature.ActivityAccCallbacks;
import com.tencent.mm.accessibility.feature.ExtensionsOfAccExptServiceIn_boot;
import com.tencent.mm.accessibility.feature.ExtensionsOfAccStaticForegroundListenerIn_boot;
import com.tencent.mm.accessibility.feature.ExtensionsOfAccStaticReportDisplayListenerIn_boot;
import com.tencent.mm.accessibility.feature.ExtensionsOfAccessibilityServiceIn_boot;
import com.tencent.mm.accessibility.feature.ExtensionsOfActivityAccCallbacksIn_boot;
import com.tencent.mm.accessibility.feature.ExtensionsOfIAccExptServiceIn_boot;
import com.tencent.mm.accessibility.feature.ExtensionsOfIAccessibilityServiceIn_boot;
import com.tencent.mm.accessibility.feature.ExtensionsOfScreenRecordStaticForegroundListenerIn_boot;
import com.tencent.mm.accessibility.feature.IAccExptService;
import com.tencent.mm.accessibility.feature.IAccessibilityService;
import com.tencent.mm.accessibility.feature.ScreenRecordStaticForegroundListener;
import vj.o6;
import vj.p6;
import vj.q6;
import vj.r6;

/* loaded from: classes5.dex */
public enum s implements r {
    INSTANCE;

    @Override // zq.r
    public i a(Class cls, r[] rVarArr) {
        if (cls == bv4.w.class) {
            rVarArr[0] = null;
            return bv4.h.INSTANCE;
        }
        if (cls == com.tencent.mm.sdk.event.n.class) {
            rVarArr[0] = null;
            return com.tencent.mm.sdk.event.m.INSTANCE;
        }
        if (cls == ac.e.class) {
            rVarArr[0] = null;
            return ac.d.INSTANCE;
        }
        if (cls == bc.n.class) {
            rVarArr[0] = null;
            return bc.d.INSTANCE;
        }
        if (cls == bc.o.class) {
            rVarArr[0] = null;
            return bc.h.INSTANCE;
        }
        if (cls == bc.p.class) {
            rVarArr[0] = null;
            return bc.l.INSTANCE;
        }
        if (cls == dc.m.class) {
            rVarArr[0] = null;
            return dc.d.INSTANCE;
        }
        if (cls == dc.n.class) {
            rVarArr[0] = null;
            return dc.h.INSTANCE;
        }
        if (cls == dc.o.class) {
            rVarArr[0] = null;
            return dc.l.INSTANCE;
        }
        if (cls == ec.k.class) {
            rVarArr[0] = null;
            return ec.d.INSTANCE;
        }
        if (cls == ec.o.class) {
            rVarArr[0] = null;
            return ec.h.INSTANCE;
        }
        if (cls == cc.q.class) {
            rVarArr[0] = null;
            return cc.d.INSTANCE;
        }
        if (cls == cc.s.class) {
            rVarArr[0] = null;
            return cc.h.INSTANCE;
        }
        if (cls == cc.u.class) {
            rVarArr[0] = null;
            return cc.l.INSTANCE;
        }
        if (cls == cc.y.class) {
            rVarArr[0] = null;
            return cc.p.INSTANCE;
        }
        if (cls == IHKOfflinePayServices.class) {
            rVarArr[0] = null;
            return ExtensionsOfIHKOfflinePayServicesIn_boot.INSTANCE;
        }
        if (cls == IOfflinePayTsmServices.class) {
            rVarArr[0] = null;
            return ExtensionsOfIOfflinePayTsmServicesIn_boot.INSTANCE;
        }
        if (cls == SubCoreKinda.class) {
            rVarArr[0] = null;
            return ExtensionsOfSubCoreKindaIn_boot.INSTANCE;
        }
        if (cls == KindaJSInvokeListener.class) {
            rVarArr[0] = null;
            return ExtensionsOfKindaJSInvokeListenerIn_boot.INSTANCE;
        }
        if (cls == KindaStaticActivityLifeCycleCallbacks.class) {
            rVarArr[0] = null;
            return ExtensionsOfKindaStaticActivityLifeCycleCallbacksIn_boot.INSTANCE;
        }
        if (cls == HKOfflinePayServices.class) {
            rVarArr[0] = null;
            return ExtensionsOfHKOfflinePayServicesIn_boot.INSTANCE;
        }
        if (cls == OfflinePayTsmServices.class) {
            rVarArr[0] = null;
            return ExtensionsOfOfflinePayTsmServicesIn_boot.INSTANCE;
        }
        if (cls == WxCrossServices.class) {
            rVarArr[0] = null;
            return ExtensionsOfWxCrossServicesIn_boot.INSTANCE;
        }
        if (cls == fd.y.class) {
            rVarArr[0] = null;
            return fd.l.INSTANCE;
        }
        if (cls == ud.b.class) {
            rVarArr[0] = null;
            return ud.j.INSTANCE;
        }
        if (cls == com.tencent.luggage.sdk.customize.impl.l.class) {
            rVarArr[0] = null;
            return com.tencent.luggage.sdk.customize.impl.f.INSTANCE;
        }
        if (cls == xd.a0.class) {
            rVarArr[0] = null;
            return xd.m.INSTANCE;
        }
        if (cls == xd.w0.class) {
            rVarArr[0] = null;
            return xd.q.INSTANCE;
        }
        if (cls == com.tencent.luggage.sdk.jsapi.component.service.v1.class) {
            rVarArr[0] = null;
            return com.tencent.luggage.sdk.jsapi.component.service.y0.INSTANCE;
        }
        if (cls == com.tencent.luggage.sdk.jsapi.component.service.a2.class) {
            rVarArr[0] = null;
            return com.tencent.luggage.sdk.jsapi.component.service.c1.INSTANCE;
        }
        if (cls == com.tencent.luggage.sdk.jsapi.component.webaudio.r.class) {
            rVarArr[0] = null;
            return com.tencent.luggage.sdk.jsapi.component.webaudio.d.INSTANCE;
        }
        if (cls == ie.i.class) {
            rVarArr[0] = null;
            return ie.d.INSTANCE;
        }
        if (cls == UDRKVCommReportFeatureService.class) {
            rVarArr[0] = null;
            return ExtensionsOfUDRKVCommReportFeatureServiceIn_boot.INSTANCE;
        }
        if (cls == sg.k.class) {
            rVarArr[0] = null;
            return sg.y.INSTANCE;
        }
        if (cls == sg.l.class) {
            rVarArr[0] = null;
            return sg.c0.INSTANCE;
        }
        if (cls == sg.u.class) {
            rVarArr[0] = null;
            return sg.g0.INSTANCE;
        }
        if (cls == rg.n0.class) {
            rVarArr[0] = null;
            return rg.m0.INSTANCE;
        }
        if (cls == AccExptService.class) {
            rVarArr[0] = null;
            return ExtensionsOfAccExptServiceIn_boot.INSTANCE;
        }
        if (cls == AccStaticForegroundListener.class) {
            rVarArr[0] = null;
            return ExtensionsOfAccStaticForegroundListenerIn_boot.INSTANCE;
        }
        if (cls == AccStaticReportDisplayListener.class) {
            rVarArr[0] = null;
            return ExtensionsOfAccStaticReportDisplayListenerIn_boot.INSTANCE;
        }
        if (cls == AccessibilityService.class) {
            rVarArr[0] = null;
            return ExtensionsOfAccessibilityServiceIn_boot.INSTANCE;
        }
        if (cls == ActivityAccCallbacks.class) {
            rVarArr[0] = null;
            return ExtensionsOfActivityAccCallbacksIn_boot.INSTANCE;
        }
        if (cls == IAccExptService.class) {
            rVarArr[0] = null;
            return ExtensionsOfIAccExptServiceIn_boot.INSTANCE;
        }
        if (cls == IAccessibilityService.class) {
            rVarArr[0] = null;
            return ExtensionsOfIAccessibilityServiceIn_boot.INSTANCE;
        }
        if (cls == ScreenRecordStaticForegroundListener.class) {
            rVarArr[0] = null;
            return ExtensionsOfScreenRecordStaticForegroundListenerIn_boot.INSTANCE;
        }
        if (cls == zi.b.class) {
            rVarArr[0] = null;
            return zi.h.INSTANCE;
        }
        if (cls == bj.r.class) {
            rVarArr[0] = null;
            return bj.d.INSTANCE;
        }
        if (cls == ej.i.class) {
            rVarArr[0] = null;
            return ej.d.INSTANCE;
        }
        if (cls == ej.j.class) {
            rVarArr[0] = null;
            return ej.h.INSTANCE;
        }
        if (cls == com.tencent.mm.advertise.impl.jsapi.v.class) {
            rVarArr[0] = null;
            return com.tencent.mm.advertise.impl.jsapi.d.INSTANCE;
        }
        if (cls == jj.e.class) {
            rVarArr[0] = null;
            return jj.d.INSTANCE;
        }
        if (cls == lj.f.class) {
            rVarArr[0] = null;
            return lj.d.INSTANCE;
        }
        if (cls == oj.k.class) {
            rVarArr[0] = null;
            return oj.f.INSTANCE;
        }
        if (cls == oj.p.class) {
            rVarArr[0] = null;
            return oj.j.INSTANCE;
        }
        if (cls == dj.m.class) {
            rVarArr[0] = null;
            return dj.d.INSTANCE;
        }
        if (cls == dj.w.class) {
            rVarArr[0] = null;
            return dj.h.INSTANCE;
        }
        if (cls == dj.k0.class) {
            rVarArr[0] = null;
            return dj.l.INSTANCE;
        }
        if (cls == wj.g.class) {
            rVarArr[0] = null;
            return wj.d.INSTANCE;
        }
        if (cls == xj.i.class) {
            rVarArr[0] = null;
            return xj.d.INSTANCE;
        }
        if (cls == xj.k.class) {
            rVarArr[0] = null;
            return xj.h.INSTANCE;
        }
        if (cls == o6.class) {
            rVarArr[0] = null;
            return vj.j0.INSTANCE;
        }
        if (cls == p6.class) {
            rVarArr[0] = null;
            return vj.n0.INSTANCE;
        }
        if (cls == q6.class) {
            rVarArr[0] = null;
            return vj.r0.INSTANCE;
        }
        if (cls == r6.class) {
            rVarArr[0] = null;
            return vj.v0.INSTANCE;
        }
        rVarArr[0] = d0.INSTANCE;
        return a.INSTANCE;
    }
}
