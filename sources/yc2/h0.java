package yc2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.AndroidFinderLivePostReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderFaceVerifyStreamStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveActionStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveEntranceLogStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveNearbyStartLiveLogStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveOverPageReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveResultStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveStreamStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderNoticeLiveStreamStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderStartLiveResultStruct;
import com.tencent.mm.autogen.mmdata.rpt.LiveRecordRelatedStruct;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.d8;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.Downloads;
import dz0.w6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.qa;
import qb2.ae;
import qb2.fd;
import qb2.nc;
import qb2.yd;
import wq4.jp1;
import wq4.o60;
import x52.nl;

@cv4.b
/* loaded from: classes3.dex */
public final class h0 extends bv4.w implements qa {

    /* renamed from: i */
    public static final h4 f433913i = new h4();

    /* renamed from: m */
    public static final d f433914m = new d();

    /* renamed from: n */
    public static final v f433915n = new v();

    /* renamed from: o */
    public static final h f433916o = new h();

    /* renamed from: d */
    public JSONObject f433917d;

    /* renamed from: f */
    public boolean f433919f;

    /* renamed from: g */
    public boolean f433920g;

    /* renamed from: e */
    public final int f433918e = -100;

    /* renamed from: h */
    public final List f433921h = ph5.c0.i(1001, 1002, 1003);

    public static void Vc(h0 h0Var, z2 type, int i16, g0 g0Var, int i17, Object obj) throws JSONException {
        if ((i17 & 2) != 0) {
            i16 = -1;
        }
        if ((i17 & 4) != 0) {
            g0Var = null;
        }
        h0Var.getClass();
        kotlin.jvm.internal.o.g(type, "type");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", type.f434737d);
        if (i16 > 0) {
            jSONObject.put("money", i16);
        }
        if (g0Var != null) {
            jSONObject.put("errortype", g0Var.f433877a);
            jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, g0Var.f433878b);
            jSONObject.put("errormsg", g0Var.f433879c);
        }
        qa.L6(h0Var, i4.V, jSONObject.toString(), null, 4, null);
    }

    public static /* synthetic */ void dd(h0 h0Var, int i16, int i17, long j16, int i18, int i19, Object obj) throws JSONException {
        if ((i19 & 4) != 0) {
            j16 = 0;
        }
        long j17 = j16;
        if ((i19 & 8) != 0) {
            i18 = 0;
        }
        h0Var.Wc(i16, i17, j17, i18);
    }

    public final void Ad(i3 action) {
        kotlin.jvm.internal.o.g(action, "action");
        com.tencent.mm.sdk.platformtools.m2.s("HABBYGE-MALI.HellLiveReport", "reportVest, action: " + action.name(), null);
        int iOrdinal = action.ordinal();
        h4 h4Var = f433913i;
        if ((iOrdinal != 7 && iOrdinal != 8 && iOrdinal != 9) || this.f433920g || h4Var.f433965t) {
            if (!h4Var.f433965t) {
                qa.L6(this, i4.A, String.valueOf(action.f433995d), null, 4, null);
                return;
            }
            h4Var.getClass();
            int iOrdinal2 = action.ordinal();
            Mc(iOrdinal2 != 3 ? iOrdinal2 != 4 ? iOrdinal2 != 5 ? iOrdinal2 != 6 ? iOrdinal2 != 10 ? l1.f434075e : l1.f434080m : l1.f434079i : l1.f434078h : l1.f434077g : l1.f434076f);
        }
    }

    public final void Ba(FinderLiveEntranceLogStruct struct, String str) {
        kotlin.jvm.internal.o.g(struct, "struct");
        struct.f54294d = struct.b("UserName", str == null ? "" : str, true);
        h4 h4Var = f433913i;
        struct.f54308r = h4Var.l(str);
        struct.f54297g = struct.b("SessionID", h4Var.h(), true);
        struct.f54298h = System.currentTimeMillis();
        struct.A = struct.b("switch_extra", ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Md(), true);
    }

    public final String Ca() throws JSONException {
        String str;
        vi0.t0 t0Var = vi0.t0.f382084a;
        nc ncVar = nc.f334681a;
        ri0.b bVar = nc.f334711w;
        if (bVar == null || (str = bVar.f346116a) == null) {
            str = "";
        }
        vi0.i0 i0VarB = t0Var.b(str);
        int i16 = i0VarB != null ? i0VarB.f382026f : 0;
        h4 h4Var = f433913i;
        h4Var.f433953h = i16;
        ri0.b bVar2 = nc.f334711w;
        h4Var.f433954i = bVar2 != null ? bVar2.f346118c : 0;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", h4Var.f433953h);
        jSONObject.put("result", h4Var.f433954i);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return wk5.i0.r(string, ",", ";", false);
    }

    public final void Cd(t1 exitType) {
        kotlin.jvm.internal.o.g(exitType, "exitType");
        h4 h4Var = f433913i;
        h4Var.getClass();
        h4Var.f433938J = exitType;
    }

    public final void Db(long j16, long j17, String str, long j18, long j19, u1 actionType, String commentscene, long j26, long j27, x3 enterType, String str2, String clickSubTabContextId, String chnlExtra) {
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        kotlin.jvm.internal.o.g(enterType, "enterType");
        kotlin.jvm.internal.o.g(clickSubTabContextId, "clickSubTabContextId");
        kotlin.jvm.internal.o.g(chnlExtra, "chnlExtra");
        if (!TextUtils.isEmpty(commentscene)) {
            da(new u0(j16, j17, str == null ? "" : str, j18, j19, actionType, commentscene, j26, -1L, "", "", j27, enterType, str2 == null ? "" : str2, null, clickSubTabContextId, chnlExtra, null, null, Downloads.SPLIT_RANGE_SIZE_WAP, null));
            return;
        }
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strE = ay1.c.g().e();
        if (((qz.i) ((rz.n) bv4.n0.c(rz.n.class))).aa(strE)) {
            String str3 = str == null ? "" : str;
            m1 m1Var = m1.f434097d;
            ((qz.i) ((rz.n) bv4.n0.c(rz.n.class))).getClass();
            long jA = ux1.q.f376784a.a(strE);
            String str4 = ux1.o.f376765h;
            String str5 = str4 == null ? "" : str4;
            String str6 = ux1.o.f376766i;
            da(new u0(j16, j17, str3, 0L, j19, actionType, "temp_6", j26, jA, str5, str6 == null ? "" : str6, j27, enterType, null, null, clickSubTabContextId, chnlExtra, null, null, 417792, null));
        }
    }

    public final void Ed(o1 coverType) {
        kotlin.jvm.internal.o.g(coverType, "coverType");
        f433913i.P = coverType.f434189d;
    }

    public final void Fa(String str, long j16, long j17) {
        h4 h4Var = f433913i;
        h4Var.getClass();
        if (str == null) {
            str = "";
        }
        h4Var.C = str;
        h4Var.D = ah0.v.t(j16);
        h4Var.E = ah0.v.t(j17);
    }

    public final void Fd(String enterJsonstr) {
        kotlin.jvm.internal.o.g(enterJsonstr, "enterJsonstr");
        try {
            int iOptInt = new JSONObject(enterJsonstr).optInt("entericontype");
            x3 x3Var = x3.f434694o;
            if (iOptInt == 1001) {
                h4 h4Var = f433913i;
                h4Var.getClass();
                h4Var.I = x3Var;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("HABBYGE-MALI.HellLiveReport", "setEnterType error:" + e16.getMessage(), null);
        }
    }

    public void Hb(BaseFinderFeed feed, u1 actionType, String commentscene, String chnlExtra, String str) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        kotlin.jvm.internal.o.g(chnlExtra, "chnlExtra");
        long itemId = feed.getItemId();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strS = fx1.b.s(itemId);
        b0 b0Var = d0.A;
        h65.c cVarA = b0Var.a(feed);
        String userName = feed.getFeedObject().getUserName();
        kotlin.jvm.internal.o.d(strS);
        Object objA = cVarA.a(0);
        kotlin.jvm.internal.o.f(objA, "$1(...)");
        long jLongValue = ((Number) objA).longValue();
        Object objA2 = cVarA.a(1);
        kotlin.jvm.internal.o.f(objA2, "$2(...)");
        int iIntValue = ((Number) objA2).intValue();
        String strB = b0Var.b(feed);
        c0 c0Var = c0.f433765e;
        Object objA3 = cVarA.a(2);
        kotlin.jvm.internal.o.f(objA3, "$3(...)");
        f433914m.h(new d0(feed, userName, 0, strS, itemId, jLongValue, actionType, commentscene, iIntValue, strB, c0Var, true, ((Boolean) objA3).booleanValue(), 0, null, null, chnlExtra, null, 0L, null, 0, 0L, 0, null, null, null, 67035136, null), str);
    }

    public final Map Ia(p1 status) {
        kotlin.jvm.internal.o.g(status, "status");
        return ph5.c1.k(new oh5.l("anchor_status", String.valueOf(status.f434242d)));
    }

    public final void Jb(RecyclerView recyclerView, u1 actionType, String commentscene, w event, int i16, int i17) {
        String str;
        w wVar;
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        kotlin.jvm.internal.o.g(event, "event");
        if (kotlin.jvm.internal.o.b(commentscene, "80") || kotlin.jvm.internal.o.b(commentscene, "94")) {
            ux1.i iVar = ux1.o.f376758a;
            str = ux1.o.f376759b ? "80" : "94";
        } else {
            str = commentscene;
        }
        w wVar2 = w.f434643e;
        if (event == wVar2) {
            f433913i.getClass();
        }
        nz.r rVar = (nz.r) bv4.n0.c(nz.r.class);
        ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).getClass();
        qh2.x xVar = qh2.x.f337126a;
        ((mz.m) rVar).da(qh2.x.f337127b);
        nz.r rVar2 = (nz.r) bv4.n0.c(nz.r.class);
        ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).getClass();
        ((mz.m) rVar2).fa(qh2.x.f337131f);
        if (i16 == -1 && this.f433921h.contains(Integer.valueOf(i17))) {
            ux1.o.f376773p = i17;
            return;
        }
        int i18 = this.f433918e;
        if (i16 != i18 && i17 != i18) {
            ux1.o.f376773p = i17;
            if (i16 == 1001) {
                wVar2 = w.f434644f;
            } else if (i17 != 1001) {
                return;
            }
            wVar = wVar2;
        } else if ((event == wVar2 || event == w.f434644f) && ux1.o.f376773p != 1001) {
            return;
        } else {
            wVar = event;
        }
        f433914m.f(recyclerView, actionType, str, wVar, 0, -1L, 0);
    }

    public final void Jc(f1 action, String actionResult) {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(actionResult, "actionResult");
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iOrdinal = action.ordinal();
        h4 h4Var = f433913i;
        if (iOrdinal == 1) {
            l1 l1Var = l1.f434075e;
            if (kotlin.jvm.internal.o.b(actionResult, String.valueOf(2))) {
                ux1.o.f376770m = String.valueOf(h4Var.f433964s);
                ux1.o.f376771n = jCurrentTimeMillis;
            } else {
                l1 l1Var2 = l1.f434075e;
                if (kotlin.jvm.internal.o.b(actionResult, String.valueOf(1))) {
                    h4Var.f433965t = true;
                } else {
                    l1 l1Var3 = l1.f434075e;
                    if (kotlin.jvm.internal.o.b(actionResult, String.valueOf(3)) && !h4Var.f433965t) {
                        return;
                    }
                }
            }
        } else if (iOrdinal == 2) {
            h4Var.f433965t = false;
        }
        FinderLiveOverPageReportStruct finderLiveOverPageReportStruct = new FinderLiveOverPageReportStruct();
        finderLiveOverPageReportStruct.f54396d = action.f433861d;
        finderLiveOverPageReportStruct.f54397e = finderLiveOverPageReportStruct.b("ActionResult", wk5.i0.r(actionResult, ",", ";", false), true);
        finderLiveOverPageReportStruct.f54398f = jCurrentTimeMillis;
        finderLiveOverPageReportStruct.f54399g = finderLiveOverPageReportStruct.b("SessionId", String.valueOf(h4Var.f433964s), true);
        finderLiveOverPageReportStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveReport", "report21919: actionType=" + finderLiveOverPageReportStruct.f54396d + ", actionResult=" + finderLiveOverPageReportStruct.f54397e + ", actionTimeMs=" + finderLiveOverPageReportStruct.f54398f + ", sessionId=" + finderLiveOverPageReportStruct.f54399g, null);
    }

    public final void Jd(int i16) {
        f433913i.N = i16;
    }

    public final JSONObject Ka(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Objects.toString(jSONObject);
        Objects.toString(jSONObject2);
        if (jSONObject == null && jSONObject2 != null) {
            return jSONObject2;
        }
        if (jSONObject != null && jSONObject2 == null) {
            return jSONObject;
        }
        if (jSONObject != null && jSONObject2 != null) {
            Iterator<String> itKeys = jSONObject.keys();
            kotlin.jvm.internal.o.f(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.get(next));
            }
        }
        Objects.toString(jSONObject);
        Objects.toString(jSONObject2);
        return jSONObject2;
    }

    public final void Kd(n3 source) {
        kotlin.jvm.internal.o.g(source, "source");
        h4 h4Var = f433913i;
        h4Var.getClass();
        h4Var.f433944c0 = source;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public String Ld(String commentscene, Intent intent) {
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        boolean z16 = false;
        if (intent != null && intent.getIntExtra("tab_type", 0) == 9) {
            z16 = true;
        }
        if (!kotlin.jvm.internal.o.b(commentscene, "25")) {
            return commentscene;
        }
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strE = ay1.c.g().e();
        if (strE == null || ((qz.i) ((rz.n) bv4.n0.c(rz.n.class))).aa(strE)) {
            return commentscene;
        }
        switch (strE.hashCode()) {
            case 48626:
                if (!strE.equals("101")) {
                }
                return "25";
            case 48627:
                if (!strE.equals("102")) {
                }
                return "25";
            case 48690:
                if (strE.equals("123")) {
                    return "38";
                }
                break;
            case 48780:
                if (strE.equals("150")) {
                    return "15";
                }
                break;
            case 56601:
                if (!strE.equals("999")) {
                }
                return "25";
        }
        if (z16) {
            return "39";
        }
        return "25";
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Ma(xd2.m r17, qb2.k4 r18, int r19, long r20) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yc2.h0.Ma(xd2.m, qb2.k4, int, long):void");
    }

    public void Mb(i4 actionType, String str, String str2) {
        kotlin.jvm.internal.o.g(actionType, "actionType");
        if (md2.k4.f304092a.A1()) {
            gc(actionType, str, str2);
        }
    }

    public final void Mc(l1 action) {
        kotlin.jvm.internal.o.g(action, "action");
        com.tencent.mm.sdk.platformtools.m2.s("HABBYGE-MALI.HellLiveReport", "report21919OnVest, action: " + action.name(), null);
        if (action == l1.f434075e) {
            return;
        }
        Jc(f1.f433857f, String.valueOf(action.f434082d));
    }

    public final void Md(JSONObject chnlExtra) {
        kotlin.jvm.internal.o.g(chnlExtra, "chnlExtra");
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveReport", "updateAnchorBaseChnlExtra chnlExtra: " + chnlExtra + " anchorBaseChnlExtra: " + this.f433917d, null);
        JSONObject jSONObject = this.f433917d;
        if (jSONObject == null) {
            this.f433917d = chnlExtra;
        } else {
            this.f433917d = Ka(chnlExtra, jSONObject);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Na(long j16, String str, String str2) {
        a1 a1Var = a1.f433727e;
        h4 h4Var = f433913i;
        if (j16 == 2) {
            n3 n3Var = h4Var.f433970y;
            kotlin.jvm.internal.o.g(n3Var, "<set-?>");
            h4Var.f433944c0 = n3Var;
        }
        FinderLiveStreamStruct finderLiveStreamStruct = new FinderLiveStreamStruct();
        finderLiveStreamStruct.f54545d = finderLiveStreamStruct.b("FinderUsrname", h4Var.f(), true);
        finderLiveStreamStruct.f54546e = finderLiveStreamStruct.b("FinderWxAppInfo", h4Var.i(), true);
        finderLiveStreamStruct.f54547f = h4Var.k();
        finderLiveStreamStruct.f54548g = finderLiveStreamStruct.b("FinderSessionId", h4Var.h(), true);
        finderLiveStreamStruct.f54549h = System.currentTimeMillis();
        tb2.e eVar = tb2.e.f363001m;
        finderLiveStreamStruct.f54555n = eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).E4() : 0;
        if (j16 == 15) {
            n2 n2Var = n2.f434156e;
            if (kotlin.jvm.internal.o.b(str, String.valueOf(1))) {
                h4Var.f433961p = n2Var;
            } else {
                n2 n2Var2 = n2.f434157f;
                if (kotlin.jvm.internal.o.b(str, String.valueOf(2))) {
                    h4Var.f433961p = n2Var2;
                }
            }
        }
        finderLiveStreamStruct.f54550i = j16;
        finderLiveStreamStruct.p(str != null ? wk5.i0.r(str, ",", ";", false) : "");
        finderLiveStreamStruct.f54552k = h4Var.f433944c0.f434171d;
        finderLiveStreamStruct.f54554m = finderLiveStreamStruct.b("Params", str2, true);
        finderLiveStreamStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveReport", "report21017: finderUsrname=" + finderLiveStreamStruct.f54545d + ", finderWxAppInfo=" + finderLiveStreamStruct.f54546e + ", isPrivate=" + finderLiveStreamStruct.f54547f + ", finderSessionId=" + finderLiveStreamStruct.f54548g + ", actionTimeMs=" + finderLiveStreamStruct.f54549h + ", actionType=" + finderLiveStreamStruct.f54550i + ", sourceScene=" + finderLiveStreamStruct.f54552k + ", actionJson=" + finderLiveStreamStruct.f54551j + ", params=" + finderLiveStreamStruct.f54554m + ",ScreenType=" + finderLiveStreamStruct.f54555n, null);
        String strN = finderLiveStreamStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        String strR = wk5.i0.r(strN, ",", ";", false);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostReporter", "[reportActionBeforeLive] data = ".concat(strR), null);
        AndroidFinderLivePostReportStruct androidFinderLivePostReportStruct = new AndroidFinderLivePostReportStruct();
        androidFinderLivePostReportStruct.p("21017");
        androidFinderLivePostReportStruct.q(strR);
        androidFinderLivePostReportStruct.k();
    }

    public final void Nc(String viewId, String eventId, Map map) {
        Map mapK;
        vh0.p pVar;
        vh0.p pVar2;
        kotlin.jvm.internal.o.g(viewId, "viewId");
        kotlin.jvm.internal.o.g(eventId, "eventId");
        nc ncVar = nc.f334681a;
        th0.q qVarE = ncVar.e();
        boolean z16 = false;
        boolean zH = (qVarE == null || (pVar2 = qVarE.D) == null) ? false : pVar2.h();
        p0 p0Var = (p0) bv4.n0.c(p0.class);
        if (zH) {
            mapK = p0Var.f434219r;
        } else {
            oh5.l[] lVarArr = new oh5.l[4];
            String str = p0Var.f434206f;
            if (str == null) {
                str = "";
            }
            lVarArr[0] = new oh5.l("finder_usnername", str);
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strC = fx1.b.c();
            if (strC == null) {
                strC = "";
            }
            lVarArr[1] = new oh5.l("finder_context_id", strC);
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strD = fx1.b.d();
            if (strD == null) {
                strD = "";
            }
            lVarArr[2] = new oh5.l("finder_tab_context_id", strD);
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            lVarArr[3] = new oh5.l("behaviour_session_id", strYa != null ? strYa : "");
            mapK = ph5.c1.k(lVarArr);
        }
        mapK.put("view_id", viewId);
        th0.q qVarE2 = ncVar.e();
        if (qVarE2 != null && (pVar = qVarE2.D) != null && pVar.h()) {
            z16 = true;
        }
        mapK.put("set_stage", Integer.valueOf(z16 ? 2 : 1));
        if (map != null) {
            mapK.putAll(map);
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc(eventId, mapK, 25561);
    }

    public void Pa(int i16, int i17, long j16, Map map) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("entrance_type", i17);
        jSONObject.put("entrance_id", j16);
        zd2.z0 z0Var = (zd2.z0) nc.f334681a.i(zd2.z0.class);
        if (z0Var != null) {
            Integer num = z0Var.f444376w;
            Long l16 = z0Var.f444377x;
            String str = z0Var.f444378y;
            if (num != null && l16 != null && str != null) {
                long jLongValue = l16.longValue();
                jSONObject.put("strategy_id", num.intValue());
                jSONObject.put("guide_live_id", jLongValue);
                jSONObject.put("guide_finderusername", str);
            }
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveReport", "#report21017ForAnchorLivePath " + jSONObject, null);
        a1 a1Var = a1.f433727e;
        qa.wf(this, 36L, jSONObject.toString(), null, 4, null);
    }

    public final void Qb(int i16, int i17) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        if (i16 == 2) {
            jSONObject.put("times", i17);
        }
        qa.L6(this, i4.F, jSONObject.toString(), null, 4, null);
    }

    public void Ra(int i16) throws JSONException {
        a1 a1Var = a1.f433727e;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        qa.wf(this, 52L, jSONObject.toString(), null, 4, null);
    }

    public final void Rb(int i16, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.putOpt("result", str);
        qa.L6(this, i4.G, jSONObject.toString(), null, 4, null);
    }

    public final void Sa(t1 type) {
        kotlinx.coroutines.flow.i2 i2Var;
        o60 o60Var;
        String string;
        kotlin.jvm.internal.o.g(type, "type");
        FinderStartLiveResultStruct finderStartLiveResultStruct = new FinderStartLiveResultStruct();
        h4 h4Var = f433913i;
        finderStartLiveResultStruct.f55010d = finderStartLiveResultStruct.b("FinderUsrname", h4Var.f(), true);
        finderStartLiveResultStruct.f55011e = finderStartLiveResultStruct.b("FinderWxAppInfo", h4Var.i(), true);
        finderStartLiveResultStruct.f55012f = h4Var.k();
        finderStartLiveResultStruct.f55013g = finderStartLiveResultStruct.b("FinderSessionId", h4Var.h(), true);
        finderStartLiveResultStruct.f55014h = System.currentTimeMillis();
        finderStartLiveResultStruct.f55025s = type.f434532d;
        finderStartLiveResultStruct.f55015i = k12.a.v2(k12.b.f285577e, false, 1, null) != null ? r2.D0().getInteger(20) : 0;
        finderStartLiveResultStruct.f55016j = gi0.b.f247236a.b().f270147a == 0 ? 2 : 1;
        finderStartLiveResultStruct.f55017k = h4Var.K;
        finderStartLiveResultStruct.f55018l = System.currentTimeMillis() - finderStartLiveResultStruct.f55017k;
        finderStartLiveResultStruct.f55020n = h4Var.L;
        JSONObject jSONObject = h4Var.M;
        String strR = (jSONObject == null || (string = jSONObject.toString()) == null) ? "" : wk5.i0.r(string, ",", ";", false);
        h4Var.M = null;
        finderStartLiveResultStruct.f55021o = finderStartLiveResultStruct.b("PoiJson", strR, true);
        String str = h4Var.O;
        String strR2 = str != null ? wk5.i0.r(str, ",", ";", false) : "";
        h4Var.O = null;
        finderStartLiveResultStruct.f55022p = finderStartLiveResultStruct.b("Description", strR2, true);
        finderStartLiveResultStruct.f55019m = h4Var.P;
        finderStartLiveResultStruct.f55028v = finderStartLiveResultStruct.b("ShopWindowId", "", true);
        finderStartLiveResultStruct.f55027u = finderStartLiveResultStruct.b("GoodsListJson", "", true);
        Iterator it = h4Var.Z.iterator();
        while (it.hasNext()) {
            finderStartLiveResultStruct.f55027u = finderStartLiveResultStruct.b("GoodsListJson", finderStartLiveResultStruct.f55027u + ((Long) it.next()).longValue() + '#', true);
        }
        String str2 = finderStartLiveResultStruct.f55027u;
        kotlin.jvm.internal.o.f(str2, "getGoodsListJson(...)");
        if (wk5.i0.l(str2, "#", false)) {
            String str3 = finderStartLiveResultStruct.f55027u;
            kotlin.jvm.internal.o.f(str3, "getGoodsListJson(...)");
            String strSubstring = str3.substring(0, finderStartLiveResultStruct.f55027u.length() - 1);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            finderStartLiveResultStruct.f55027u = finderStartLiveResultStruct.b("GoodsListJson", strSubstring, true);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            h4 h4Var2 = f433913i;
            synchronized (h4Var2.f433946d0) {
                for (Map.Entry entry : h4Var2.f433946d0.entrySet()) {
                    jSONObject2.put((String) entry.getKey(), entry.getValue());
                }
            }
            jSONObject2.put("detail_set_list", ae.f334170a.c());
            zd2.x0 x0Var = (zd2.x0) nc.f334681a.i(zd2.x0.class);
            jSONObject2.put("display_mode", (x0Var == null || (i2Var = x0Var.D) == null || (o60Var = (o60) ((kotlinx.coroutines.flow.g3) i2Var).getValue()) == null) ? 0 : o60Var.f406326d);
        } catch (Throwable unused) {
        }
        String string2 = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        finderStartLiveResultStruct.I = finderStartLiveResultStruct.b("ChnlExtra", wk5.i0.r(string2, ",", ";", false), true);
        int iOrdinal = type.ordinal();
        if (iOrdinal == 0) {
            h4 h4Var3 = f433913i;
            finderStartLiveResultStruct.f55023q = finderStartLiveResultStruct.b("LiveId", h4Var3.c(), true);
            finderStartLiveResultStruct.f55024r = finderStartLiveResultStruct.b("FeedId", h4Var3.b(), true);
            finderStartLiveResultStruct.f55026t = finderStartLiveResultStruct.b("ErrorCode", "0", true);
        } else if (iOrdinal == 1) {
            h4 h4Var4 = f433913i;
            finderStartLiveResultStruct.f55023q = finderStartLiveResultStruct.b("LiveId", h4Var4.c(), true);
            finderStartLiveResultStruct.f55024r = finderStartLiveResultStruct.b("FeedId", h4Var4.b(), true);
            finderStartLiveResultStruct.f55026t = finderStartLiveResultStruct.b("ErrorCode", String.valueOf(h4Var4.N), true);
        } else if (iOrdinal == 2) {
            finderStartLiveResultStruct.f55023q = finderStartLiveResultStruct.b("LiveId", "0", true);
            finderStartLiveResultStruct.f55024r = finderStartLiveResultStruct.b("FeedId", "0", true);
            finderStartLiveResultStruct.f55026t = finderStartLiveResultStruct.b("ErrorCode", String.valueOf(f433913i.N), true);
        } else if (iOrdinal == 3) {
            finderStartLiveResultStruct.f55023q = finderStartLiveResultStruct.b("LiveId", "0", true);
            finderStartLiveResultStruct.f55024r = finderStartLiveResultStruct.b("FeedId", "0", true);
            finderStartLiveResultStruct.f55026t = finderStartLiveResultStruct.b("ErrorCode", "0", true);
            h4 h4Var5 = f433913i;
            h4Var5.getClass();
            h4Var5.f433968w = "";
            h4Var5.f433969x = "";
            h4Var5.A = p3.f434244e;
            h4Var5.B = 0L;
        }
        h4 h4Var6 = f433913i;
        h4Var6.getClass();
        finderStartLiveResultStruct.f55030x = finderStartLiveResultStruct.b("RetouchResult", "0;0;0;0;0", true);
        finderStartLiveResultStruct.f55031y = finderStartLiveResultStruct.b("FiltersResult", Ca(), true);
        finderStartLiveResultStruct.B = finderStartLiveResultStruct.b("ConnectSwitch", String.valueOf(h4Var6.f433961p.f434159d), true);
        finderStartLiveResultStruct.f55029w = h4Var6.f433944c0.f434171d;
        finderStartLiveResultStruct.f55032z = finderStartLiveResultStruct.b("Tag", eo.r0.b(h4Var6.f433968w, rv.f32703b), true);
        finderStartLiveResultStruct.A = finderStartLiveResultStruct.b("SubTag", eo.r0.b(h4Var6.f433969x, rv.f32703b), true);
        p3 p3Var = h4Var6.A;
        finderStartLiveResultStruct.C = p3Var.f434247d;
        finderStartLiveResultStruct.D = p3Var == p3.f434245f ? h4Var6.B : 0L;
        finderStartLiveResultStruct.E = finderStartLiveResultStruct.b("BeautyResult", qb2.b.f334173a.a(), true);
        finderStartLiveResultStruct.H = finderStartLiveResultStruct.b("MeizhuangResult", yd.f335173a.a(0), true);
        finderStartLiveResultStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveReport", "report21024: chnl_extra:" + finderStartLiveResultStruct.I, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveReport", "report21024: finderUsrname=" + finderStartLiveResultStruct.f55010d + ", finderWxAppInfo=" + finderStartLiveResultStruct.f55011e + ", isPrivate=" + finderStartLiveResultStruct.f55012f + ", finderSessionId=" + finderStartLiveResultStruct.f55013g + ", actionTimeMs=" + finderStartLiveResultStruct.f55014h + ", exitType=" + finderStartLiveResultStruct.f55025s + ", fansCount=" + finderStartLiveResultStruct.f55015i + ", cameraStatus=" + finderStartLiveResultStruct.f55016j + ", enterUITimeMs=" + finderStartLiveResultStruct.f55017k + ", stayTimeMs=" + finderStartLiveResultStruct.f55018l + ", coverType=" + finderStartLiveResultStruct.f55019m + ", ruleType=" + finderStartLiveResultStruct.f55020n + ", poiJson=" + finderStartLiveResultStruct.f55021o + ", description=" + finderStartLiveResultStruct.f55022p + ", liveId=" + finderStartLiveResultStruct.f55023q + ", feedId=" + finderStartLiveResultStruct.f55024r + ", errorCode=" + finderStartLiveResultStruct.f55026t + ", goodsListJson=" + finderStartLiveResultStruct.f55027u + ", retouchResult=" + finderStartLiveResultStruct.f55030x + ", filtersResult=" + finderStartLiveResultStruct.f55031y + ", connectSwitch=" + finderStartLiveResultStruct.B + ", sourceScene=" + finderStartLiveResultStruct.f55029w + ", tag=" + h4Var6.f433968w + ", subTag=" + h4Var6.f433969x + ", visibleRange=" + finderStartLiveResultStruct.C + ", beautyResult=" + finderStartLiveResultStruct.E + ", shopWindowId=" + finderStartLiveResultStruct.f55028v, null);
    }

    public void Ta(RecyclerView recyclerView, u1 actionType, String commentscene, w event, int i16, long j16, int i17) {
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        kotlin.jvm.internal.o.g(event, "event");
        Context context = recyclerView != null ? recyclerView.getContext() : null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        String strLd = Ld(commentscene, activity != null ? activity.getIntent() : null);
        com.tencent.mm.sdk.platformtools.m2.j("Audience21053ReportKarl", "before commentScene: " + commentscene + ", new commentScene: " + strLd, null);
        f433914m.f(recyclerView, actionType, strLd, event, i16, j16, i17);
    }

    public final void Wc(int i16, int i17, long j16, int i18) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        if (i17 == 0) {
            jSONObject.put("result", 1);
        } else if (i17 == 1) {
            jSONObject.put("result", 2);
        } else if (i17 > 0) {
            jSONObject.put("result", i17);
        }
        if (j16 > 0) {
            jSONObject.put("product", j16);
        }
        if (i18 > 0) {
            jSONObject.put("total_during", i18);
        }
        qa.L6(this, i4.Z, jSONObject.toString(), null, 4, null);
    }

    public final void Zb(int i16, fd fdVar) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        if (fdVar != null) {
            if (fdVar.getType() == 20124) {
                md2.k4.f304092a.P(jSONObject, fdVar);
            } else {
                jSONObject.put("source_type", 2);
            }
        }
        qa.L6(this, i4.L, jSONObject.toString(), null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0220  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void aa(yc2.t0 r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 788
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yc2.h0.aa(yc2.t0, java.lang.String):void");
    }

    public void cb(long j16, long j17, String str, long j18, long j19, u1 actionType, String commentscene, String chnlExtra, int i16, FinderObject finderObject) {
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        kotlin.jvm.internal.o.g(chnlExtra, "chnlExtra");
        aa(new t0(j16, j17, str == null ? "" : str, j18, j19, actionType, commentscene, 0L, 0L, null, null, i16, "", "", chnlExtra, null, finderObject, 34688, null), null);
    }

    public final void da(u0 enterData) {
        String strD;
        h4 h4Var = f433913i;
        h4Var.f433943c = false;
        h4Var.f433939a = "";
        d dVar = f433914m;
        dVar.getClass();
        kotlin.jvm.internal.o.g(enterData, "enterData");
        FinderLiveEntranceLogStruct finderLiveEntranceLogStruct = new FinderLiveEntranceLogStruct();
        ((h0) bv4.n0.c(h0.class)).Ba(finderLiveEntranceLogStruct, enterData.f434568c);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        long j16 = enterData.f434566a;
        finderLiveEntranceLogStruct.t(fx1.b.s(j16));
        long j17 = enterData.f434567b;
        finderLiveEntranceLogStruct.f54295e = j17;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        finderLiveEntranceLogStruct.u(fx1.b.s(j17));
        u1 u1Var = enterData.f434571f;
        finderLiveEntranceLogStruct.f54299i = u1Var.f434604d;
        String str = enterData.f434572g;
        finderLiveEntranceLogStruct.r(str);
        finderLiveEntranceLogStruct.f54301k = enterData.f434569d;
        finderLiveEntranceLogStruct.f54302l = enterData.f434573h;
        finderLiveEntranceLogStruct.f54303m = enterData.f434574i;
        finderLiveEntranceLogStruct.w(enterData.f434575j);
        finderLiveEntranceLogStruct.f54311u = finderLiveEntranceLogStruct.b("SnsFeedId", enterData.f434576k, true);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        finderLiveEntranceLogStruct.s(fx1.b.c());
        finderLiveEntranceLogStruct.f54306p = enterData.f434570e;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        finderLiveEntranceLogStruct.q(fx1.b.d());
        finderLiveEntranceLogStruct.f54316z = finderLiveEntranceLogStruct.b("ClickSubTabContextId", enterData.f434581p, true);
        boolean zX = wk5.i0.x(str, "temp_", false, 2, null);
        String str2 = enterData.f434579n;
        if (zX) {
            finderLiveEntranceLogStruct.v(str2);
            if (TextUtils.isEmpty(finderLiveEntranceLogStruct.f54309s) && kotlin.jvm.internal.o.b(finderLiveEntranceLogStruct.f54300j, "temp_2")) {
                ((h0) bv4.n0.c(h0.class)).getClass();
                finderLiveEntranceLogStruct.v(h4Var.f433971z);
            }
        } else {
            finderLiveEntranceLogStruct.v(dVar.c(j16, d8.b(finderLiveEntranceLogStruct.f54300j)));
        }
        if (TextUtils.isEmpty(finderLiveEntranceLogStruct.f54309s)) {
            finderLiveEntranceLogStruct.v(str2);
        }
        finderLiveEntranceLogStruct.f54312v = enterData.f434577l;
        finderLiveEntranceLogStruct.p(wk5.i0.t(dVar.d(u1Var, enterData.f434582q), ",", ";", false, 4, null));
        ((h0) bv4.n0.c(h0.class)).getClass();
        finderLiveEntranceLogStruct.f54313w = h4Var.e(finderLiveEntranceLogStruct.f54300j, enterData.f434578m.f434696d);
        if (kotlin.jvm.internal.o.b(finderLiveEntranceLogStruct.f54300j, "61") || kotlin.jvm.internal.o.b(((mz.o) ((nz.s) bv4.n0.c(nz.s.class))).aa(), "123")) {
            if (TextUtils.isEmpty(ux1.o.f376772o)) {
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                strD = ay1.c.g().d();
            } else {
                strD = ux1.o.f376772o;
            }
            finderLiveEntranceLogStruct.f54314x = finderLiveEntranceLogStruct.b("SnsSessionID", strD, true);
        }
        finderLiveEntranceLogStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.Audience21053Report", "report21053OnEnter, struct=\nfeedId=" + finderLiveEntranceLogStruct.f54296f + "\nliveId=" + finderLiveEntranceLogStruct.f54310t + "\nuserName=" + finderLiveEntranceLogStruct.f54294d + "\nisPrivate=" + finderLiveEntranceLogStruct.f54308r + "\nsessionID=" + finderLiveEntranceLogStruct.f54297g + "\nactionTS=" + finderLiveEntranceLogStruct.f54298h + "\naction=" + finderLiveEntranceLogStruct.f54299i + "\ncommentScene=" + finderLiveEntranceLogStruct.f54300j + "\nindex=" + finderLiveEntranceLogStruct.f54301k + "\nenterStatus=" + finderLiveEntranceLogStruct.f54302l + "\ncontextId=" + finderLiveEntranceLogStruct.f54305o + "\nonlineNum=" + finderLiveEntranceLogStruct.f54306p + "\nclickTabContextId=" + finderLiveEntranceLogStruct.f54307q + "\nclickSubTabContextId=" + finderLiveEntranceLogStruct.f54316z + "\nsessionBuffer=" + finderLiveEntranceLogStruct.f54309s + "\nshareType=" + finderLiveEntranceLogStruct.f54303m + "\nshareUserName=" + finderLiveEntranceLogStruct.f54304n + "\nenterSessionId=" + finderLiveEntranceLogStruct.f54312v + "\nenterIconType=" + finderLiveEntranceLogStruct.f54313w + "\nsnsSessionID=" + finderLiveEntranceLogStruct.f54314x + "\nsnsFeedId=" + finderLiveEntranceLogStruct.f54311u, null);
    }

    public final String fa(Map map, boolean z16) {
        if (z16) {
            CharSequence charSequence = (CharSequence) map.get("liveId");
            boolean z17 = charSequence == null || charSequence.length() == 0;
            h4 h4Var = f433913i;
            if (z17) {
                map.put("liveId", h4Var.D);
            }
            CharSequence charSequence2 = (CharSequence) map.get("feedId");
            if (charSequence2 == null || charSequence2.length() == 0) {
                map.put("feedId", h4Var.E);
            }
            CharSequence charSequence3 = (CharSequence) map.get("share_id");
            if (charSequence3 == null || charSequence3.length() == 0) {
                map.put("share_id", h4Var.F);
            }
            zd2.d dVar = (zd2.d) nc.f334681a.i(zd2.d.class);
            map.put("is_mmbiz_live", dVar != null && dVar.f443676f ? "1" : "0");
        }
        String string = new JSONObject(ph5.c1.q(map)).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return wk5.i0.r(string, ",", ";", false);
    }

    public h4 ga() {
        return f433913i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gc(i4 i4Var, String str, String str2) {
        JSONObject jSONObject;
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iOrdinal = i4Var.ordinal();
        h4 h4Var = f433913i;
        if (iOrdinal == 0) {
            h4Var.f433964s = jCurrentTimeMillis;
            h4Var.T.f434251d = jCurrentTimeMillis;
        } else if (iOrdinal == 2) {
            w1 w1Var = w1.f434651e;
            if (kotlin.jvm.internal.o.b(str, String.valueOf(1))) {
                h4Var.f433949f = false;
                h4Var.f433951g = false;
            }
        } else if (iOrdinal != 8) {
            if (iOrdinal == 18) {
                d2[] d2VarArr = d2.f433829d;
                if (kotlin.jvm.internal.o.b(str, String.valueOf(2))) {
                    j2 j2Var = j2.f434047e;
                    h4Var.getClass();
                    h4Var.f433963r = j2Var;
                }
            } else if (iOrdinal == 19) {
                i3 i3Var = i3.f433986e;
                if (kotlin.jvm.internal.o.b(str, String.valueOf(1))) {
                    this.f433920g = true;
                } else if (kotlin.jvm.internal.o.b(str, String.valueOf(3))) {
                    this.f433920g = false;
                }
            }
        } else if (h4Var.S <= 0) {
            return;
        }
        FinderLiveActionStruct finderLiveActionStruct = new FinderLiveActionStruct();
        finderLiveActionStruct.f54199d = finderLiveActionStruct.b("FinderUsrname", h4Var.f(), true);
        finderLiveActionStruct.f54200e = finderLiveActionStruct.b("FinderWxAppInfo", h4Var.i(), true);
        finderLiveActionStruct.f54201f = h4Var.k();
        finderLiveActionStruct.f54202g = finderLiveActionStruct.b("FinderSessionId", h4Var.h(), true);
        finderLiveActionStruct.f54203h = jCurrentTimeMillis;
        tb2.e eVar = tb2.e.f363001m;
        finderLiveActionStruct.f54214s = eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).E4() : 0;
        finderLiveActionStruct.f54204i = finderLiveActionStruct.b("LiveId", h4Var.c(), true);
        finderLiveActionStruct.f54205j = finderLiveActionStruct.b("FeedId", h4Var.b(), true);
        p4 p4Var = h4Var.T;
        finderLiveActionStruct.f54206k = finderLiveActionStruct.b("Description", TextUtils.isEmpty(p4Var.f434250c) ? h4Var.d() : p4Var.f434250c, true);
        finderLiveActionStruct.f54207l = h4Var.S;
        finderLiveActionStruct.f54208m = h4Var.Q;
        finderLiveActionStruct.f54209n = h4Var.R;
        finderLiveActionStruct.f54210o = i4Var.f434036d;
        int iOrdinal2 = i4Var.ordinal();
        String strR = "";
        if (iOrdinal2 == 13) {
            h4Var.getClass();
            finderLiveActionStruct.f54211p = finderLiveActionStruct.b("ActionResult", "0;0;0;0;0", true);
        } else if (iOrdinal2 != 14) {
            finderLiveActionStruct.f54211p = finderLiveActionStruct.b("ActionResult", str != null ? wk5.i0.r(str, ",", ";", false) : "", true);
        } else {
            finderLiveActionStruct.f54211p = finderLiveActionStruct.b("ActionResult", Ca(), true);
        }
        finderLiveActionStruct.f54212q = h4Var.f433944c0.f434171d;
        try {
            jSONObject = new JSONObject(str2 != null ? wk5.i0.r(str2, ";", ",", false) : "");
        } catch (Throwable unused) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectKa = Ka(this.f433917d, jSONObject);
        if (jSONObjectKa != null && (string = jSONObjectKa.toString()) != null) {
            strR = wk5.i0.r(string, ",", ";", false);
        }
        finderLiveActionStruct.f54213r = finderLiveActionStruct.b("ChnlExtra", strR, true);
        finderLiveActionStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveReport", "report21054: finderUsrname=" + finderLiveActionStruct.f54199d + ", finderWxAppInfo=" + finderLiveActionStruct.f54200e + ", isPrivate=" + finderLiveActionStruct.f54201f + ", finderSessionId=" + finderLiveActionStruct.f54202g + ", actionTimeMs=" + finderLiveActionStruct.f54203h + ", liveId=" + finderLiveActionStruct.f54204i + ", feedId=" + finderLiveActionStruct.f54205j + ", description=" + finderLiveActionStruct.f54206k + ", sourceScene=" + finderLiveActionStruct.f54212q + ", liveTime=" + finderLiveActionStruct.f54207l + ", likeCount=" + finderLiveActionStruct.f54208m + ", onlineCount=" + finderLiveActionStruct.f54209n + ", actionType=" + finderLiveActionStruct.f54210o + ", actionResult=" + finderLiveActionStruct.f54211p + ", chnlExtra=" + finderLiveActionStruct.f54213r + ",ScreenType=" + finderLiveActionStruct.f54214s, null);
    }

    public void hb(BaseFinderFeed feed, long j16, u1 actionType, String commentscene, String chnlExtra, String str) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        kotlin.jvm.internal.o.g(chnlExtra, "chnlExtra");
        long itemId = feed.getItemId();
        jp1 liveInfo = feed.getFeedObject().getLiveInfo();
        aa(new t0(itemId, liveInfo != null ? liveInfo.getLong(0) : 0L, feed.getFeedObject().getUserName(), j16, feed.getFeedObject().getLiveInfo() != null ? r2.getInteger(1) : -1L, actionType, commentscene, 0L, 0L, null, null, 0, null, null, chnlExtra, null, feed.getFeedObject().getFeedObject(), 49024, null), str);
    }

    public final void hc(g1 type, String str) throws JSONException, NumberFormatException {
        kotlin.jvm.internal.o.g(type, "type");
        int iOrdinal = type.ordinal();
        String str2 = null;
        if (iOrdinal == 0) {
            f433913i.f433949f = true;
        } else if (iOrdinal != 5) {
            if (iOrdinal != 6) {
                if (iOrdinal == 7) {
                    f433913i.f433951g = true;
                }
            } else {
                if (str == null) {
                    return;
                }
                try {
                    List listB0 = wk5.n0.b0(str, new String[]{"@"}, false, 0, 6, null);
                    int i16 = Integer.parseInt((String) listB0.get(0));
                    List listB02 = wk5.n0.b0((CharSequence) listB0.get(1), new String[]{";"}, false, 0, 6, null);
                    String string = i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.dp5) : com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.dp8) : com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.dp_) : com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.dqw) : TextUtils.isEmpty((CharSequence) listB02.get(0)) ? com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.dp5) : (String) listB02.get(0);
                    kotlin.jvm.internal.o.d(string);
                    String str3 = string + ';' + ((String) listB02.get(1)) + ';' + ((String) listB02.get(2)) + ';' + ((String) listB02.get(3));
                    f433913i.f433947e++;
                    str2 = str3;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("HABBYGE-MALI.HellLiveReport", "START_LOTTERY_SUCCESS crash: " + e16.getMessage(), null);
                    return;
                }
            }
        } else if (TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", type.f433897d);
        jSONObject.put("result", str2 == null ? str == null ? "" : str : str2);
        qa.L6(this, i4.f434018s, jSONObject.toString(), null, 4, null);
    }

    public void ic(int i16) throws JSONException {
        i4 i4Var = i4.M1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        qa.L6(this, i4Var, jSONObject.toString(), null, 4, null);
    }

    public final void jd(String str, long j16, String str2, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveReport", "reportDeviceStatus liveId:" + str + " liveScene:" + j16 + " finderNickname:" + str2 + " isAnchor:" + z16, null);
        h hVar = f433916o;
        hVar.a();
        hVar.f433901a = str;
        hVar.f433902b = j16;
        hVar.f433903c = str2;
        hVar.f433912l = ((Number) ((o32.g) ((oh5.n) x52.c2.R).getValue()).p()).intValue() == 1;
        com.tencent.mm.sdk.platformtools.e4 e4Var = hVar.f433904d;
        if (z16) {
            e4Var.c(0L, 5000L);
        } else {
            e4Var.c(0L, 120000L);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DeviceStatusReporter", "startReportDeviceStatus switch:" + hVar.f433912l, null);
    }

    public void lb(sf2.h1 h1Var, String str, long j16, u1 actionType, String commentscene) {
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        if (h1Var == null) {
            aa(new t0(0L, 0L, str == null ? "" : str, j16, -1L, actionType, commentscene, 0L, 0L, null, null, 0, null, null, null, null, null, 130944, null), null);
            return;
        }
        long itemId = h1Var.getItemId();
        FinderObject finderObject = h1Var.f355383d;
        jp1 liveInfo = finderObject.getLiveInfo();
        long j17 = liveInfo != null ? liveInfo.getLong(0) : 0L;
        String username = finderObject.getUsername();
        if (username == null) {
            username = "";
        }
        aa(new t0(itemId, j17, username, j16, finderObject.getLiveInfo() != null ? r2.getInteger(1) : -1L, actionType, commentscene, 0L, 0L, null, null, 0, null, null, null, null, h1Var.f355383d, 65408, null), null);
    }

    public final void lc() {
        String strSubstring;
        boolean z16;
        h4 h4Var = f433913i;
        long j16 = h4Var.T.f434251d;
        long j17 = 0;
        if (j16 <= 0) {
            return;
        }
        FinderLiveResultStruct finderLiveResultStruct = new FinderLiveResultStruct();
        finderLiveResultStruct.f54492d = finderLiveResultStruct.b("FinderUsrname", h4Var.f(), true);
        finderLiveResultStruct.f54493e = finderLiveResultStruct.b("FinderWxAppInfo", h4Var.i(), true);
        finderLiveResultStruct.f54494f = h4Var.k();
        finderLiveResultStruct.f54495g = finderLiveResultStruct.b("FinderSessionId", h4Var.h(), true);
        finderLiveResultStruct.f54496h = System.currentTimeMillis();
        p4 p4Var = h4Var.T;
        finderLiveResultStruct.f54504p = p4Var.f434255h;
        finderLiveResultStruct.f54505q = p4Var.f434256i;
        finderLiveResultStruct.f54506r = p4Var.f434257j;
        finderLiveResultStruct.f54502n = p4Var.f434254g;
        String strC = p4Var.f434248a;
        if (TextUtils.isEmpty(strC) || kotlin.jvm.internal.o.b(strC, "0") || kotlin.jvm.internal.o.b(strC, "-1")) {
            strC = h4Var.c();
        }
        finderLiveResultStruct.f54497i = finderLiveResultStruct.b("LiveId", strC, true);
        String strB = p4Var.f434249b;
        if (TextUtils.isEmpty(strB) || kotlin.jvm.internal.o.b(strB, "0") || kotlin.jvm.internal.o.b(strB, "-1")) {
            strB = h4Var.b();
        }
        finderLiveResultStruct.f54498j = finderLiveResultStruct.b("FeedId", strB, true);
        finderLiveResultStruct.f54499k = finderLiveResultStruct.b("Description", TextUtils.isEmpty(p4Var.f434250c) ? h4Var.d() : p4Var.f434250c, true);
        finderLiveResultStruct.f54500l = j16;
        finderLiveResultStruct.f54501m = p4Var.f434252e;
        finderLiveResultStruct.f54503o = p4Var.f434253f;
        finderLiveResultStruct.f54507s = p4Var.f434258k;
        finderLiveResultStruct.f54508t = p4Var.f434259l;
        finderLiveResultStruct.f54509u = p4Var.f434260m;
        finderLiveResultStruct.f54510v = p4Var.f434261n;
        finderLiveResultStruct.f54511w = p4Var.f434262o;
        finderLiveResultStruct.f54512x = p4Var.f434263p;
        finderLiveResultStruct.f54513y = p4Var.f434264q;
        finderLiveResultStruct.f54514z = p4Var.f434265r;
        finderLiveResultStruct.A = p4Var.f434266s;
        finderLiveResultStruct.B = p4Var.f434267t;
        finderLiveResultStruct.C = p4Var.f434268u;
        HashMap map = p4Var.f434269v;
        if (map.isEmpty()) {
            strSubstring = "";
        } else {
            strSubstring = "";
            for (Map.Entry entry : map.entrySet()) {
                Iterator it = ((LinkedList) entry.getValue()).iterator();
                while (it.hasNext()) {
                    s0 s0Var = (s0) it.next();
                    if (s0Var.f434492b) {
                        j17 += s0Var.f434491a;
                    }
                }
                strSubstring = strSubstring + ((Number) entry.getKey()).longValue() + ':' + j17 + '#';
                j17 = 0;
            }
            if (wk5.i0.m(strSubstring, "#", false, 2, null)) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            }
        }
        finderLiveResultStruct.D = finderLiveResultStruct.b("PromoteGoodsJson", strSubstring, true);
        finderLiveResultStruct.E = p4Var.f434269v.size();
        finderLiveResultStruct.F = finderLiveResultStruct.b("ShopWindowId", p4Var.f434272y, true);
        finderLiveResultStruct.G = p4Var.f434270w;
        finderLiveResultStruct.f54491J = p4Var.f434271x;
        finderLiveResultStruct.I = h4Var.f433947e;
        finderLiveResultStruct.H = h4Var.f433944c0.f434171d;
        finderLiveResultStruct.K = h4Var.f433955j;
        finderLiveResultStruct.M = finderLiveResultStruct.b("Tag", eo.r0.b(h4Var.f433968w, rv.f32703b), true);
        finderLiveResultStruct.N = finderLiveResultStruct.b("SubTag", eo.r0.b(h4Var.f433969x, rv.f32703b), true);
        ArrayList arrayList = h4Var.f433956k;
        if (arrayList.isEmpty()) {
            finderLiveResultStruct.L = finderLiveResultStruct.b("ConnectDuration", "", true);
            z16 = true;
        } else {
            Iterator it5 = arrayList.iterator();
            String strSubstring2 = "";
            while (it5.hasNext()) {
                h65.c cVar = (h65.c) it5.next();
                Object objA = cVar.a(2);
                kotlin.jvm.internal.o.f(objA, "$3(...)");
                if (((Boolean) objA).booleanValue()) {
                    strSubstring2 = strSubstring2 + ((o2) cVar.a(0)).f434194d + '|' + cVar.a(1) + ';';
                }
            }
            z16 = true;
            if (!kotlin.jvm.internal.o.b(strSubstring2, "")) {
                strSubstring2 = strSubstring2.substring(0, strSubstring2.length() - 1);
                kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
            }
            finderLiveResultStruct.L = finderLiveResultStruct.b("ConnectDuration", strSubstring2, true);
        }
        ArrayList arrayList2 = h4Var.f433958m;
        if (arrayList2.isEmpty()) {
            finderLiveResultStruct.P = finderLiveResultStruct.b("MicWithAnchor", "", z16);
        } else {
            Iterator it6 = arrayList2.iterator();
            String strSubstring3 = "";
            while (it6.hasNext()) {
                h65.c cVar2 = (h65.c) it6.next();
                Object objA2 = cVar2.a(2);
                kotlin.jvm.internal.o.f(objA2, "$3(...)");
                if (((Boolean) objA2).booleanValue()) {
                    strSubstring3 = strSubstring3 + ((String) cVar2.a(0)) + '|' + cVar2.a(1) + ';';
                }
            }
            if (!kotlin.jvm.internal.o.b(strSubstring3, "")) {
                strSubstring3 = strSubstring3.substring(0, strSubstring3.length() - 1);
                kotlin.jvm.internal.o.f(strSubstring3, "substring(...)");
            }
            finderLiveResultStruct.P = finderLiveResultStruct.b("MicWithAnchor", strSubstring3, true);
        }
        finderLiveResultStruct.O = h4Var.f433963r.f434050d;
        p3 p3Var = h4Var.A;
        finderLiveResultStruct.Q = p3Var.f434247d;
        finderLiveResultStruct.S = p3Var == p3.f434245f ? h4Var.B : 0L;
        finderLiveResultStruct.R = ux1.o.f376764g;
        String string = h4Var.f433952g0.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderLiveResultStruct.T = finderLiveResultStruct.b("PresentationJson", wk5.i0.r(string, ",", ";", false), true);
        finderLiveResultStruct.k();
        p4Var.f434248a = "";
        p4Var.f434249b = "";
        p4Var.f434250c = "";
        p4Var.f434251d = 0L;
        p4Var.f434252e = 0L;
        p4Var.f434254g = 0L;
        p4Var.f434253f = 0L;
        p4Var.f434255h = 0L;
        p4Var.f434256i = 0L;
        p4Var.f434257j = 0L;
        p4Var.f434258k = 0;
        p4Var.f434259l = 0L;
        p4Var.f434260m = 0L;
        p4Var.f434261n = 0L;
        p4Var.f434262o = 0L;
        p4Var.f434263p = 0L;
        p4Var.f434264q = 0L;
        p4Var.f434265r = 0L;
        p4Var.f434266s = 0L;
        p4Var.f434267t = 0L;
        p4Var.f434268u = 0L;
        p4Var.f434272y = "";
        p4Var.f434270w = 0L;
        p4Var.f434271x = 0L;
        p4Var.f434269v.clear();
        h4Var.Q = 0L;
        h4Var.R = 0L;
        h4Var.S = 0L;
        h4Var.U = false;
        h4Var.V = false;
        h4Var.W = false;
        h4Var.X = false;
        h4Var.Y = false;
        h4Var.f433955j = 0;
        arrayList.clear();
        h4Var.f433957l = false;
        arrayList2.clear();
        h4Var.Z.clear();
        h4Var.f433947e = 0L;
        h4Var.f433949f = false;
        h4Var.f433951g = false;
        h4Var.f433968w = "";
        h4Var.f433969x = "";
        h4Var.A = p3.f434244e;
        h4Var.B = 0L;
        h4Var.f433963r = j2.f434048f;
        ux1.o.f376764g = 0;
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveReport", "report21056: finderUsrname=" + finderLiveResultStruct.f54492d + ", finderWxAppInfo=" + finderLiveResultStruct.f54493e + ", isPrivate=" + finderLiveResultStruct.f54494f + ", finderSessionId=" + finderLiveResultStruct.f54495g + ", actionTimeMs=" + finderLiveResultStruct.f54496h + ", audienceCount=" + finderLiveResultStruct.f54504p + ", likeCount=" + finderLiveResultStruct.f54505q + ", newFansNum=" + finderLiveResultStruct.f54506r + ", liveDurationSeconds=" + finderLiveResultStruct.f54502n + ", liveId=" + finderLiveResultStruct.f54497i + ", feedId=" + finderLiveResultStruct.f54498j + ", description=" + finderLiveResultStruct.f54499k + ", liveStartTimeMs=" + finderLiveResultStruct.f54500l + ", liveEndTimeMs=" + finderLiveResultStruct.f54501m + ", oriFansCount=" + finderLiveResultStruct.f54503o + ", errorCode=" + finderLiveResultStruct.f54507s + ", floatingCount=" + finderLiveResultStruct.f54508t + ", shareSnsCount=" + finderLiveResultStruct.f54509u + ", shareSessionCount=" + finderLiveResultStruct.f54510v + ", exchangeCameraCount=" + finderLiveResultStruct.f54511w + ", complainCount=" + finderLiveResultStruct.f54512x + ", allCommentCloseCount=" + finderLiveResultStruct.f54513y + ", allCommentOpenCount=" + finderLiveResultStruct.f54514z + ", personalCommentCloseCount=" + finderLiveResultStruct.A + ", personalCommentOpenCount=" + finderLiveResultStruct.B + ", kickOutCount=" + finderLiveResultStruct.C + ", promoteGoodsJson=" + finderLiveResultStruct.D + ", promoteGoodsCount=" + finderLiveResultStruct.E + ", shopWindowId=" + finderLiveResultStruct.F + ", nudgeCount=" + finderLiveResultStruct.f54491J + ", lotteryCount=" + finderLiveResultStruct.I + ", connectCount=" + finderLiveResultStruct.K + ", connectDuration=" + finderLiveResultStruct.L + ", micWithAnchor=" + finderLiveResultStruct.P + ", sourceScene=" + finderLiveResultStruct.H + ", isGift=" + finderLiveResultStruct.O + ", tag=" + h4Var.f433968w + ", subTag=" + h4Var.f433969x + ", visibleRange=" + finderLiveResultStruct.Q + ", topComment=" + finderLiveResultStruct.G + ", presentationJson=" + finderLiveResultStruct.T, null);
    }

    public void ld(int i16, int i17, int i18, String audienceFinderUsername) {
        int i19;
        kotlin.jvm.internal.o.g(audienceFinderUsername, "audienceFinderUsername");
        lf0.g gVar = new lf0.g();
        int i26 = 3;
        if (i17 == 1) {
            f2[] f2VarArr = f2.f433862d;
            i19 = 1;
        } else if (i17 == 2) {
            f2[] f2VarArr2 = f2.f433862d;
            i19 = 2;
        } else if (i17 != 3) {
            i19 = 0;
        } else {
            f2[] f2VarArr3 = f2.f433862d;
            i19 = 3;
        }
        if (i18 == 0 || i18 == 1) {
            g2[] g2VarArr = g2.f433898d;
        } else if (i18 == 2) {
            g2[] g2VarArr2 = g2.f433898d;
            i26 = 2;
        } else if (i18 != 3) {
            i26 = 0;
        } else {
            g2[] g2VarArr3 = g2.f433898d;
            i26 = 1;
        }
        gVar.s("result", Integer.valueOf(i16));
        gVar.s(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(i19));
        gVar.s("type", Integer.valueOf(i26));
        if (!(audienceFinderUsername.length() == 0)) {
            gVar.s("audience_finder_username", audienceFinderUsername);
        }
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        qa.L6(this, i4.P, string, null, 4, null);
    }

    public final void ma() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        h4 h4Var = f433913i;
        for (int size = h4Var.f433958m.size() - 1; -1 < size; size--) {
            Object obj = h4Var.f433958m.get(size);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            h65.c cVar = (h65.c) obj;
            Object objA = cVar.a(1);
            kotlin.jvm.internal.o.f(objA, "$2(...)");
            if (((Number) objA).longValue() > 0 && kotlin.jvm.internal.o.b(cVar.a(2), Boolean.FALSE)) {
                Object objA2 = cVar.a(1);
                kotlin.jvm.internal.o.f(objA2, "$2(...)");
                long jLongValue = (jCurrentTimeMillis - ((Number) objA2).longValue()) / 1000;
                if (jLongValue >= 0) {
                    h4Var.f433958m.set(size, h65.j.d(cVar.a(0), Long.valueOf(jLongValue), Boolean.TRUE));
                    return;
                }
            }
        }
    }

    public void mc(t2 actionType, String str, String description, String sessionId) {
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(description, "description");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        if (actionType == t2.f434537i) {
            ((qz.i) ((rz.q) bv4.n0.c(rz.q.class))).da(0);
        }
        FinderNoticeLiveStreamStruct finderNoticeLiveStreamStruct = new FinderNoticeLiveStreamStruct();
        h4 h4Var = f433913i;
        finderNoticeLiveStreamStruct.f54610d = finderNoticeLiveStreamStruct.b("FinderUsrname", h4Var.f(), true);
        finderNoticeLiveStreamStruct.f54611e = finderNoticeLiveStreamStruct.b("FinderWxAppInfo", h4Var.i(), true);
        finderNoticeLiveStreamStruct.f54612f = h4Var.k();
        finderNoticeLiveStreamStruct.f54613g = finderNoticeLiveStreamStruct.b("FinderSessionId", h4Var.h(), true);
        finderNoticeLiveStreamStruct.f54614h = System.currentTimeMillis();
        finderNoticeLiveStreamStruct.f54615i = actionType.f434549d;
        finderNoticeLiveStreamStruct.f54616j = finderNoticeLiveStreamStruct.b("ActionJson", str != null ? wk5.i0.r(str, ",", ";", false) : "", true);
        finderNoticeLiveStreamStruct.f54617k = h4Var.f433948e0.f433984d;
        finderNoticeLiveStreamStruct.f54619m = 1L;
        byte[] bytes = description.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        finderNoticeLiveStreamStruct.f54618l = finderNoticeLiveStreamStruct.b("Description", Base64.encodeToString(bytes, 0), true);
        finderNoticeLiveStreamStruct.f54613g = finderNoticeLiveStreamStruct.b("FinderSessionId", sessionId, true);
        finderNoticeLiveStreamStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveReport", "report21106: finderUsrname=" + finderNoticeLiveStreamStruct.f54610d + ", finderWxAppInfo=" + finderNoticeLiveStreamStruct.f54611e + ", isPrivate=" + finderNoticeLiveStreamStruct.f54612f + ", finderSessionId=" + finderNoticeLiveStreamStruct.f54613g + ", actionTimeMs=" + finderNoticeLiveStreamStruct.f54614h + ", actionType=" + finderNoticeLiveStreamStruct.f54615i + ", sourceScene=" + finderNoticeLiveStreamStruct.f54617k + ", actionJson=" + finderNoticeLiveStreamStruct.f54616j + ", finderSessionId=" + finderNoticeLiveStreamStruct.f54613g, null);
    }

    public void ob(BaseFinderFeed baseFinderFeed, long j16, u1 actionType, String commentscene, String clickTabContextId, String clickSubTabContextId, String chnlExtra) {
        FinderItem feedObject;
        FinderItem feedObject2;
        jp1 liveInfo;
        FinderItem feedObject3;
        String userName;
        FinderItem feedObject4;
        jp1 liveInfo2;
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        kotlin.jvm.internal.o.g(clickTabContextId, "clickTabContextId");
        kotlin.jvm.internal.o.g(clickSubTabContextId, "clickSubTabContextId");
        kotlin.jvm.internal.o.g(chnlExtra, "chnlExtra");
        nl nlVar = nl.f420402a;
        String sessionBuffer = (baseFinderFeed == null || !(((Number) ((o32.g) ((oh5.n) nl.D0).getValue()).p()).intValue() == 1)) ? "" : baseFinderFeed.getFeedObject().getFeedObject().getSessionBuffer();
        long j17 = 0;
        long itemId = baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L;
        if (baseFinderFeed != null && (feedObject4 = baseFinderFeed.getFeedObject()) != null && (liveInfo2 = feedObject4.getLiveInfo()) != null) {
            j17 = liveInfo2.getLong(0);
        }
        aa(new t0(itemId, j17, (baseFinderFeed == null || (feedObject3 = baseFinderFeed.getFeedObject()) == null || (userName = feedObject3.getUserName()) == null) ? "" : userName, j16, (baseFinderFeed == null || (feedObject2 = baseFinderFeed.getFeedObject()) == null || (liveInfo = feedObject2.getLiveInfo()) == null) ? -1L : liveInfo.getInteger(1), actionType, commentscene, 0L, 0L, null, null, 0, clickTabContextId, clickSubTabContextId, chnlExtra, null, (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null) ? null : feedObject.getFeedObject(), 36736, null), sessionBuffer);
    }

    public final void qc(w2 actionType, String str) {
        kotlin.jvm.internal.o.g(actionType, "actionType");
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        if (x8.D0(str, ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(com.tencent.mm.sdk.platformtools.a3.f181960a))) {
            FinderFaceVerifyStreamStruct finderFaceVerifyStreamStruct = new FinderFaceVerifyStreamStruct();
            finderFaceVerifyStreamStruct.f53916d = finderFaceVerifyStreamStruct.b("FinderUsrname", str == null ? "" : str, true);
            h4 h4Var = f433913i;
            finderFaceVerifyStreamStruct.f53917e = finderFaceVerifyStreamStruct.b("FinderWxAppInfo", h4Var.i(), true);
            finderFaceVerifyStreamStruct.f53918f = h4Var.l(str);
            finderFaceVerifyStreamStruct.f53919g = finderFaceVerifyStreamStruct.b("FinderSessionId", h4Var.h(), true);
            finderFaceVerifyStreamStruct.f53920h = System.currentTimeMillis();
            finderFaceVerifyStreamStruct.f53921i = actionType.f434666d;
            finderFaceVerifyStreamStruct.k();
            com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveReport", "report21113: finderUsrname=" + finderFaceVerifyStreamStruct.f53916d + ", finderWxAppInfo=" + finderFaceVerifyStreamStruct.f53917e + ", isPrivate=" + finderFaceVerifyStreamStruct.f53918f + ", finderSessionId=" + finderFaceVerifyStreamStruct.f53919g + ", actionTimeMs=" + finderFaceVerifyStreamStruct.f53920h + ", actionJson=" + finderFaceVerifyStreamStruct.f53921i, null);
        }
    }

    public final void rd(m2 linkOp, String str, int i16, int i17) throws JSONException {
        kotlin.jvm.internal.o.g(linkOp, "linkOp");
        int iOrdinal = linkOp.ordinal();
        h4 h4Var = f433913i;
        if (iOrdinal == 1) {
            h4Var.f433955j++;
            h4Var.f433956k.add(h65.j.d(o2.f434191f, Long.valueOf(System.currentTimeMillis()), Boolean.FALSE));
        } else if (iOrdinal == 2) {
            h4Var.f433955j++;
            h4Var.f433956k.add(h65.j.d(o2.f434192g, Long.valueOf(System.currentTimeMillis()), Boolean.FALSE));
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                switch (iOrdinal) {
                    case 10:
                        if (str != null) {
                            h4Var.f433957l = true;
                            h4Var.f433958m.add(h65.j.d(str, Long.valueOf(System.currentTimeMillis()), Boolean.FALSE));
                            break;
                        } else {
                            return;
                        }
                    case 11:
                        if (h4Var.f433957l) {
                            ma();
                            return;
                        }
                        break;
                    case 12:
                        ma();
                        return;
                }
            } else {
                if (h4Var.f433962q) {
                    sa(o2.f434192g);
                    h4Var.f433962q = false;
                    return;
                }
                sa(o2.f434192g);
            }
        } else if (!h4Var.f433960o) {
            sa(o2.f434191f);
            return;
        } else {
            h4Var.f433960o = false;
            sa(o2.f434191f);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", linkOp.f434127d);
        if (str == null) {
            str = "";
        }
        jSONObject.put("result", str);
        jSONObject.put("MicType", i16);
        jSONObject.put("InviteType", i17);
        qa.L6(this, i4.f434031y, jSONObject.toString(), null, 4, null);
    }

    public final void sa(o2 o2Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        h4 h4Var = f433913i;
        for (int size = h4Var.f433956k.size() - 1; -1 < size; size--) {
            Object obj = h4Var.f433956k.get(size);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            h65.c cVar = (h65.c) obj;
            if (cVar.a(0) == o2Var) {
                Object objA = cVar.a(1);
                kotlin.jvm.internal.o.f(objA, "$2(...)");
                if (((Number) objA).longValue() > 0 && kotlin.jvm.internal.o.b(cVar.a(2), Boolean.FALSE)) {
                    Object objA2 = cVar.a(1);
                    kotlin.jvm.internal.o.f(objA2, "$2(...)");
                    long jLongValue = (jCurrentTimeMillis - ((Number) objA2).longValue()) / 1000;
                    if (jLongValue >= 0) {
                        h4Var.f433956k.set(size, h65.j.d(o2Var, Long.valueOf(jLongValue), Boolean.TRUE));
                        return;
                    }
                }
            }
        }
    }

    public void sb(BaseFinderFeed feed, long j16, String commentscene) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        u1 u1Var = feed.h() == 9 ? u1.f434589i : u1.f434590m;
        long itemId = feed.getItemId();
        jp1 liveInfo = feed.getFeedObject().getLiveInfo();
        aa(new t0(itemId, liveInfo != null ? liveInfo.getLong(0) : 0L, feed.getFeedObject().getUserName(), j16, feed.getFeedObject().getLiveInfo() != null ? r2.getInteger(1) : -1L, u1Var, commentscene, 0L, 0L, null, null, 0, null, null, null, null, feed.getFeedObject().getFeedObject(), 65408, null), null);
    }

    public void sd(String event, String paramsJson) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(paramsJson, "paramsJson");
        LiveRecordRelatedStruct liveRecordRelatedStruct = new LiveRecordRelatedStruct();
        liveRecordRelatedStruct.f55821d = liveRecordRelatedStruct.b("Event", event, true);
        liveRecordRelatedStruct.f55822e = liveRecordRelatedStruct.b("Params", wk5.i0.r(paramsJson, ",", ";", false), true);
        liveRecordRelatedStruct.k();
    }

    public void vb(u0 enterData) {
        String strLc;
        String strD;
        kotlin.jvm.internal.o.g(enterData, "enterData");
        long j16 = enterData.f434569d;
        String str = enterData.f434572g;
        ya(j16, str);
        h4 h4Var = f433913i;
        h4.o(h4Var, enterData.f434571f, enterData.f434578m.f434696d, null, 4, null);
        d dVar = f433914m;
        dVar.getClass();
        FinderLiveEntranceLogStruct finderLiveEntranceLogStruct = new FinderLiveEntranceLogStruct();
        ((h0) bv4.n0.c(h0.class)).Ba(finderLiveEntranceLogStruct, enterData.f434568c);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        long j17 = enterData.f434566a;
        finderLiveEntranceLogStruct.t(fx1.b.s(j17));
        long j18 = enterData.f434567b;
        finderLiveEntranceLogStruct.f54295e = j18;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        finderLiveEntranceLogStruct.u(fx1.b.s(j18));
        u1 u1Var = enterData.f434571f;
        finderLiveEntranceLogStruct.f54299i = u1Var.f434604d;
        finderLiveEntranceLogStruct.r(str);
        finderLiveEntranceLogStruct.f54301k = j16;
        finderLiveEntranceLogStruct.f54302l = enterData.f434573h;
        finderLiveEntranceLogStruct.f54303m = enterData.f434574i;
        finderLiveEntranceLogStruct.w(enterData.f434575j);
        finderLiveEntranceLogStruct.f54311u = finderLiveEntranceLogStruct.b("SnsFeedId", enterData.f434576k, true);
        finderLiveEntranceLogStruct.f54306p = enterData.f434570e;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        finderLiveEntranceLogStruct.q(fx1.b.d());
        String str2 = enterData.f434583r;
        if (str2.length() == 0) {
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            strLc = fx1.b.c();
        } else {
            strLc = nt0.b2.Q(str2) ? ((w6) ((f5) bv4.n0.c(f5.class))).lc(31, 2, 65) : com.tencent.mm.storage.d3.E4(str2) ? ((w6) ((f5) bv4.n0.c(f5.class))).lc(3, 2, 65) : com.tencent.mm.storage.d3.g4(str2) ? ((w6) ((f5) bv4.n0.c(f5.class))).lc(58, 2, 65) : ((w6) ((f5) bv4.n0.c(f5.class))).lc(2, 2, 65);
        }
        finderLiveEntranceLogStruct.s(strLc);
        finderLiveEntranceLogStruct.p(dVar.d(u1Var, dVar.a(wk5.i0.t(dVar.e(enterData.f434582q, str2), ",", ";", false, 4, null), "entrance_gmsg_id", enterData.f434584s)));
        if (!wk5.i0.w(str, "temp_", false)) {
            finderLiveEntranceLogStruct.v(dVar.c(j17, d8.b(finderLiveEntranceLogStruct.f54300j)));
        } else if (kotlin.jvm.internal.o.b(finderLiveEntranceLogStruct.f54300j, "temp_2")) {
            ((h0) bv4.n0.c(h0.class)).getClass();
            finderLiveEntranceLogStruct.v(h4Var.f433971z);
        } else {
            finderLiveEntranceLogStruct.v(enterData.f434579n);
        }
        finderLiveEntranceLogStruct.f54312v = enterData.f434577l;
        finderLiveEntranceLogStruct.f54313w = r12.f434696d;
        if (kotlin.jvm.internal.o.b(finderLiveEntranceLogStruct.f54300j, "61") || kotlin.jvm.internal.o.b(((mz.o) ((nz.s) bv4.n0.c(nz.s.class))).aa(), "123")) {
            if (TextUtils.isEmpty(ux1.o.f376772o)) {
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                strD = ay1.c.g().d();
            } else {
                strD = ux1.o.f376772o;
            }
            finderLiveEntranceLogStruct.f54314x = finderLiveEntranceLogStruct.b("SnsSessionID", strD, true);
        }
        finderLiveEntranceLogStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.Audience21053Report", "report21053OnClickOnShare, struct=\nfeedId=" + finderLiveEntranceLogStruct.f54296f + "\nliveId=" + finderLiveEntranceLogStruct.f54310t + "\nuserName=" + finderLiveEntranceLogStruct.f54294d + "\nisPrivate=" + finderLiveEntranceLogStruct.f54308r + "\nsessionID=" + finderLiveEntranceLogStruct.f54297g + "\nactionTS=" + finderLiveEntranceLogStruct.f54298h + "\naction=" + finderLiveEntranceLogStruct.f54299i + "\ncommentScene=" + finderLiveEntranceLogStruct.f54300j + "\nindex=" + finderLiveEntranceLogStruct.f54301k + "\nenterStatus=" + finderLiveEntranceLogStruct.f54302l + "\ncontextId=" + finderLiveEntranceLogStruct.f54305o + "\nonlineNum=" + finderLiveEntranceLogStruct.f54306p + "\nclickTabContextId=" + finderLiveEntranceLogStruct.f54307q + "\nsessionBuffer=" + finderLiveEntranceLogStruct.f54309s + "\nshareType=" + finderLiveEntranceLogStruct.f54303m + "\nshareUserName=" + finderLiveEntranceLogStruct.f54304n + "\nenterSessionId=" + finderLiveEntranceLogStruct.f54312v + "\nenterIconType=" + finderLiveEntranceLogStruct.f54313w + "\nsnsSessionID=" + finderLiveEntranceLogStruct.f54314x + "\nchnl_extra=" + finderLiveEntranceLogStruct.f54315y + "\nsnsFeedId=" + finderLiveEntranceLogStruct.f54311u, null);
    }

    public final void xd(String str) {
        qa.L6(this, i4.f434012p0, str, null, 4, null);
    }

    public final void ya(long j16, String commentscene) {
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
        ex1.a.f(commentscene);
        h4 h4Var = f433913i;
        h4Var.getClass();
        h4Var.f433939a = commentscene;
        h4Var.f433941b = j16;
    }

    public void yc(c3 action) {
        kotlin.jvm.internal.o.g(action, "action");
        int iOrdinal = action.ordinal();
        h4 h4Var = f433913i;
        if (iOrdinal == 0) {
            this.f433919f = false;
        } else if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                this.f433919f = true;
                n3 n3Var = n3.f434161f;
                h4Var.getClass();
                h4Var.f433944c0 = n3Var;
            }
        } else if (this.f433919f) {
            this.f433919f = false;
            return;
        }
        FinderLiveNearbyStartLiveLogStruct finderLiveNearbyStartLiveLogStruct = new FinderLiveNearbyStartLiveLogStruct();
        finderLiveNearbyStartLiveLogStruct.f54354e = System.currentTimeMillis();
        finderLiveNearbyStartLiveLogStruct.f54355f = action.f433779d;
        finderLiveNearbyStartLiveLogStruct.f54353d = h4Var.f433942b0.f433833d;
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderLiveNearbyStartLiveLogStruct.f54358i = finderLiveNearbyStartLiveLogStruct.b("Session_Id", strYa, true);
        ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).getClass();
        qh2.x xVar = qh2.x.f337126a;
        finderLiveNearbyStartLiveLogStruct.f54356g = finderLiveNearbyStartLiveLogStruct.b("ContextID", qh2.x.f337127b, true);
        ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).getClass();
        finderLiveNearbyStartLiveLogStruct.f54357h = finderLiveNearbyStartLiveLogStruct.b("ClickTabContextId", qh2.x.f337131f, true);
        finderLiveNearbyStartLiveLogStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveReport", "report21631: actionTS=" + finderLiveNearbyStartLiveLogStruct.f54354e + ", pageType=" + finderLiveNearbyStartLiveLogStruct.f54353d + ", action=" + finderLiveNearbyStartLiveLogStruct.f54355f + ", clickid=0, session_Id=" + finderLiveNearbyStartLiveLogStruct.f54358i + ", contextID=" + finderLiveNearbyStartLiveLogStruct.f54356g + ", clickTabContextId=" + finderLiveNearbyStartLiveLogStruct.f54357h, null);
    }
}
