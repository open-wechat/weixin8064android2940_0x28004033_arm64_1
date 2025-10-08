package yt3;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.m2;
import eo.r0;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import pw3.x0;
import wq4.oh5;
import wq4.pu5;
import wq4.x4;
import wq4.xu5;
import wq4.xx5;

/* loaded from: classes4.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public static final p f439563a = new p();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f439564b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final Map f439565c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final Map f439566d = new LinkedHashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final List f439567e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public static final Map f439568f = new LinkedHashMap();

    /* renamed from: g, reason: collision with root package name */
    public static final q0 f439569g;

    static {
        int i16 = q0.J0;
        f439569g = new n(p0.f293213d);
    }

    public static final /* synthetic */ Map a() {
        SnsMethodCalculate.markStartTimeMs("access$getPullAdReqStateMap$p", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        Map map = f439565c;
        SnsMethodCalculate.markEndTimeMs("access$getPullAdReqStateMap$p", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        return map;
    }

    public static final /* synthetic */ Map b() {
        SnsMethodCalculate.markStartTimeMs("access$getTimelineReqStateMap$p", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        Map map = f439564b;
        SnsMethodCalculate.markEndTimeMs("access$getTimelineReqStateMap$p", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        return map;
    }

    public static final void c(String str, oh5.l state) {
        SnsMethodCalculate.markStartTimeMs("emitAdPullReqState", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        kotlin.jvm.internal.o.g(state, "state");
        m2.j("AdPullRequestHelper", "emitAdPullReqState() called with: uuid = " + str + ", state = " + ((Boolean) state.f319907d).booleanValue(), null);
        if (str == null) {
            str = "";
        }
        Map map = f439565c;
        synchronized (map) {
            try {
                if (map.containsKey(str)) {
                    i2 i2Var = (i2) ((LinkedHashMap) map).get(str);
                    if (i2Var != null) {
                        ((g3) i2Var).i(state);
                    }
                } else {
                    map.put(str, h3.a(state));
                }
            } finally {
                SnsMethodCalculate.markEndTimeMs("emitAdPullReqState", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
            }
        }
    }

    public static final void d(String str, oh5.l state) {
        SnsMethodCalculate.markStartTimeMs("emitTimelineReqState", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        kotlin.jvm.internal.o.g(state, "state");
        m2.j("AdPullRequestHelper", "emitTimelineRequestState() called with: uuid = " + str + ", state = " + ((Boolean) state.f319907d).booleanValue(), null);
        if (str == null) {
            str = "";
        }
        Map map = f439564b;
        synchronized (map) {
            try {
                if (map.containsKey(str)) {
                    i2 i2Var = (i2) ((LinkedHashMap) map).get(str);
                    if (i2Var != null) {
                        ((g3) i2Var).i(state);
                    }
                } else {
                    map.put(str, h3.a(state));
                }
            } finally {
                SnsMethodCalculate.markEndTimeMs("emitTimelineReqState", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
            }
        }
    }

    public final ADInfo e(x4 x4Var) {
        String str;
        ADInfo aDInfo;
        SnsMethodCalculate.markStartTimeMs("getAdInfoObj", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        kotlin.jvm.internal.o.g(x4Var, "<this>");
        oh5 oh5Var = x4Var.f413982e;
        if (oh5Var == null || (str = oh5Var.f406577d) == null) {
            str = "";
        }
        m2.j("AdPullRequestHelper", "adinfoStr len = " + str.length(), null);
        Map map = f439568f;
        synchronized (map) {
            try {
                aDInfo = (ADInfo) ((LinkedHashMap) map).get(str);
                if (aDInfo == null) {
                    aDInfo = new ADInfo(str);
                    map.put(str, aDInfo);
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("getAdInfoObj", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getAdInfoObj", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        return aDInfo;
    }

    public final x4 f(oh5.l lVar) {
        SnsMethodCalculate.markStartTimeMs("getAdPullObjOrNull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        xu5 xu5Var = (xu5) lVar.f319908e;
        LinkedList linkedList = xu5Var != null ? xu5Var.f414652d : null;
        if (linkedList == null || linkedList.size() < 1) {
            m2.j("AdPullRequestHelper", "AdPullReq  has no adobj!", null);
            SnsMethodCalculate.markEndTimeMs("getAdPullObjOrNull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
            return null;
        }
        x4 x4Var = (x4) linkedList.get(0);
        if (x4Var == null) {
            m2.j("AdPullRequestHelper", "adPull adobj is null!", null);
            SnsMethodCalculate.markEndTimeMs("getAdPullObjOrNull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
            return null;
        }
        m2.j("AdPullRequestHelper", "adPull has adobj~", null);
        SnsMethodCalculate.markEndTimeMs("getAdPullObjOrNull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        return x4Var;
    }

    public final String g(x4 x4Var) {
        SnsObject snsObject;
        SnsMethodCalculate.markStartTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        pu5 pu5Var = x4Var.f413981d;
        String strT0 = x0.t0((pu5Var == null || (snsObject = pu5Var.f407656d) == null) ? 0L : snsObject.Id);
        m2.j("AdPullRequestHelper", "AdvertiseList getSnsId = " + strT0, null);
        kotlin.jvm.internal.o.f(strT0, "also(...)");
        SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        return strT0;
    }

    public final x4 h(oh5.l lVar) {
        pu5 pu5Var;
        SnsObject snsObject;
        SnsMethodCalculate.markStartTimeMs("getTlObjOrNull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        xx5 xx5Var = (xx5) lVar.f319908e;
        LinkedList linkedList = xx5Var != null ? xx5Var.f414716o : null;
        if (linkedList == null || linkedList.size() < 1) {
            m2.j("AdPullRequestHelper", "tlResult has no adobj!", null);
            SnsMethodCalculate.markEndTimeMs("getTlObjOrNull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
            return null;
        }
        x4 x4Var = (x4) linkedList.get(0);
        StringBuilder sb6 = new StringBuilder("tlResult orgAd Id is ");
        sb6.append((x4Var == null || (pu5Var = x4Var.f413981d) == null || (snsObject = pu5Var.f407656d) == null) ? null : Long.valueOf(snsObject.Id));
        m2.j("AdPullRequestHelper", sb6.toString(), null);
        if (x4Var == null) {
            m2.j("AdPullRequestHelper", "tlResult adObj is null!", null);
            SnsMethodCalculate.markEndTimeMs("getTlObjOrNull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
            return null;
        }
        m2.j("AdPullRequestHelper", "tlResult has obj~", null);
        SnsMethodCalculate.markEndTimeMs("getTlObjOrNull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        return x4Var;
    }

    public final boolean i(String str) {
        boolean zB;
        SnsMethodCalculate.markStartTimeMs("isExposed", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        if (str == null) {
            m2.e("AdPullRequestHelper", "this is null!", null);
            SnsMethodCalculate.markEndTimeMs("isExposed", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
            return false;
        }
        Map map = f439566d;
        synchronized (map) {
            try {
                zB = kotlin.jvm.internal.o.b(((LinkedHashMap) map).get(str), Boolean.TRUE);
                m2.j("AdPullRequestHelper", "isExposed " + str + " = " + zB, null);
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("isExposed", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("isExposed", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        return zB;
    }

    public final String j(String str) throws UnsupportedEncodingException {
        SnsMethodCalculate.markStartTimeMs("urlEncode", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        String strB = r0.b(str, rv.f32703b);
        kotlin.jvm.internal.o.f(strB, "encode(...)");
        SnsMethodCalculate.markEndTimeMs("urlEncode", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        return strB;
    }
}
