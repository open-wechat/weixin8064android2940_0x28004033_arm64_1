package zg2;

import ah0.v;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.finder.assist.g4;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.qg;
import d05.u;
import dz0.qa;
import dz0.w6;
import f12.a1;
import f12.j2;
import g32.i4;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import md2.j4;
import oh5.f0;
import ph5.b0;
import pp2.o7;
import pp2.z8;
import rg0.j1;
import to2.c0;
import tq4.pg;
import wq4.a02;
import wq4.ac2;
import wq4.al2;
import wq4.hu;
import wq4.i52;
import wq4.ig1;
import wq4.jg1;
import wq4.kd;
import wq4.li1;
import wq4.mi1;
import wq4.n10;
import wq4.nk2;
import wq4.o22;
import wq4.oh5;
import wq4.p22;
import wq4.rq0;
import wq4.rv1;
import wq4.y22;
import wq4.y71;
import wq4.zb2;

/* loaded from: classes9.dex */
public class b extends qp2.j {

    /* renamed from: t */
    public final a f444658t;

    /* renamed from: u */
    public final int f444659u;

    /* renamed from: v */
    public String f444660v;

    /* renamed from: w */
    public int f444661w;

    /* renamed from: x */
    public boolean f444662x;

    /* renamed from: y */
    public final zb2 f444663y;

    public /* synthetic */ b(a aVar, al2 al2Var, c65.b bVar, int i16, kotlin.jvm.internal.i iVar) {
        this(aVar, (i16 & 2) != 0 ? null : al2Var, (i16 & 4) != 0 ? null : bVar);
    }

    public final boolean A() {
        int i16 = this.f444658t.f444642a;
        return i16 == 1 || i16 == 0 || i16 == 3 || i16 == 11 || i16 == 10 || i16 == 9 || i16 == 12 || i16 == 14 || i16 == 15 || i16 == 21;
    }

    @Override // qp2.j, com.tencent.mm.modelbase.i
    public ma5.g j() {
        f0 f0Var;
        StringBuilder sb6 = new StringBuilder("cgi real run, pullType: ");
        a aVar = this.f444658t;
        sb6.append(aVar.f444642a);
        sb6.append(" tabId=");
        int i16 = this.f444659u;
        sb6.append(i16);
        m2.j("Finder.CgiFinderNavLiveStream", sb6.toString(), null);
        qh2.d dVar = qh2.d.f337028a;
        int i17 = aVar.f444642a;
        String strA = dVar.a(i17, i16);
        if (dVar.c(i17, i16)) {
            qh2.a aVarB = dVar.b(i17, i16);
            if (aVarB != null) {
                m2.j("FinderLiveNewSquareReporter", "startCgi: tabType=" + i16 + ", pullType=" + i17, null);
                aVarB.f337004c = SystemClock.elapsedRealtime();
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.j("FinderLiveNewSquareReporter", "startCgi setOutSideStartCgiTsMap tabType=" + i16 + ", pullType=" + i17, null);
                qh2.d.f337034g.put(dVar.a(i17, i16), Long.valueOf(SystemClock.elapsedRealtime()));
            }
        } else {
            m2.j("FinderLiveNewSquareReporter", "startCgi: remove data, type=" + i16 + " key=" + strA, null);
            qh2.d.f337033f.remove(strA);
        }
        int i18 = aVar.f444642a;
        if (i18 == 21 || i18 == 10 || i18 == 9) {
            qh2.o.f337059a.c(qh2.b.f337023e, i18, this.f444661w == 1);
        }
        return super.j();
    }

    @Override // qp2.j
    public List p() {
        return b0.c(new oh5.l("pull_type", String.valueOf(this.f444663y.getInteger(7))));
    }

    @Override // qp2.j, iq1.m
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public String getF116354h() {
        a aVar = this.f444658t;
        int i16 = aVar.f444642a;
        if (i16 == 1 || i16 == 21 || i16 == 24 || i16 == 9 || i16 == 10) {
            i16 = 0;
        }
        return super.getKey() + '+' + i16 + '+' + aVar.f444654m + '+' + aVar.f444643b;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        FinderContact finderContact;
        String username;
        rv1 rv1Var;
        v0 reqResp;
        pg respObj;
        ac2 resp = (ac2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        StringBuilder sb6 = new StringBuilder("onCgiEnd: errType");
        sb6.append(i16);
        sb6.append(", errCode=");
        sb6.append(i17);
        sb6.append(" pullType: ");
        a aVar = this.f444658t;
        sb6.append(aVar.f444642a);
        m2.j("Finder.CgiFinderNavLiveStream", sb6.toString(), null);
        qh2.d dVar = qh2.d.f337028a;
        com.tencent.mm.protobuf.g byteString = resp.getByteString(4);
        hu profile = (n1Var == null || (reqResp = n1Var.getReqResp()) == null || (respObj = reqResp.getRespObj()) == null) ? null : respObj.getProfile();
        int i18 = aVar.f444642a;
        int i19 = this.f444659u;
        qh2.a aVarB = dVar.b(i18, i19);
        if (aVarB != null) {
            StringBuilder sb7 = new StringBuilder("onCgiBack: pullType=");
            sb7.append(i18);
            sb7.append(", tabType=");
            sb7.append(i19);
            sb7.append(", preloadType=");
            int i26 = aVar.f444651j;
            sb7.append(i26);
            m2.j("FinderLiveNewSquareReporter", sb7.toString(), null);
            aVarB.f337005d = SystemClock.elapsedRealtime();
            aVarB.f337011j = byteString;
            aVarB.f337022u = profile;
            aVarB.f337013l = i26;
        }
        if (i16 == 0 && i17 == 0) {
            LinkedList list = resp.getList(1);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    LinkedList linkedList = ((p22) it.next()).f407000h;
                    if (linkedList != null) {
                        Iterator it5 = linkedList.iterator();
                        while (it5.hasNext()) {
                            y22 y22Var = (y22) ((o22) it5.next()).getCustom(4);
                            if (y22Var != null && (finderContact = (FinderContact) y22Var.getCustom(1)) != null && (username = finderContact.getUsername()) != null) {
                                if (!(username.length() > 0)) {
                                    username = null;
                                }
                                if (username != null && (rv1Var = (rv1) y22Var.getCustom(0)) != null) {
                                    qa qaVar = (qa) n0.c(qa.class);
                                    String string = rv1Var.getString(4);
                                    if (string == null) {
                                        string = "";
                                    }
                                    ((a1) qaVar).da(username, string, rv1Var);
                                }
                            }
                        }
                    }
                }
            }
            com.tencent.mm.protobuf.g byteString2 = resp.getByteString(20);
            if (byteString2 != null) {
                bh2.k.f15926g = byteString2;
                m2.j("NewSquarePreloadUtil", "moreLiveObjectsBuffer: update buffer, value=" + byteString2, null);
                j1.u().d().x(y2.USERINFO_FINDER_NEARBY_MORE_LIVE_OBJECTS_BUFFER_STRING, x8.l(byteString2.f181696a));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a userRequest, al2 al2Var, c65.b bVar) {
        int i16;
        y71 y71Var;
        ig1 ig1Var;
        LinkedList list;
        i52 i52Var;
        int i17;
        super(al2Var, bVar);
        kotlin.jvm.internal.o.g(userRequest, "userRequest");
        this.f444658t = userRequest;
        this.f444659u = 10000;
        this.f444660v = "";
        zb2 zb2Var = new zb2();
        this.f444663y = zb2Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        i4 i4Var = i4.f235504a;
        rq0 rq0VarA = i4Var.a(7312);
        int i18 = userRequest.f444647f;
        rq0VarA.set(1, Integer.valueOf(i18));
        zb2Var.set(1, rq0VarA);
        zb2Var.set(2, userRequest.f444644c);
        oh5.l lVarC3 = ((c0) u.f207372a.e(w6.class).a(c0.class)).C3();
        zb2Var.set(3, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        zb2Var.set(4, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        zb2Var.set(5, i4Var.m());
        int i19 = userRequest.f444642a;
        zb2Var.set(7, Integer.valueOf(i19));
        zb2Var.set(15, "");
        j4 j4Var = j4.f304079a;
        zb2Var.set(16, j4Var.b());
        mi1 mi1Var = new mi1();
        bh2.k kVar = bh2.k.f15920a;
        mi1Var.set(2, Integer.valueOf(bh2.k.f15931l));
        mi1Var.set(3, Integer.valueOf(bh2.k.f15932m));
        mi1Var.set(4, Integer.valueOf(bh2.k.f15933n));
        int i26 = userRequest.f444651j;
        mi1Var.set(5, Integer.valueOf(i26));
        mi1Var.set(6, Float.valueOf(userRequest.f444652k));
        int i27 = userRequest.f444647f;
        if (i27 == 9500001 || i27 == 9500002 || i27 == 9500004 || i27 == 9500003) {
            m2.j("Finder.CgiFinderNavLiveStream", "buildRedDotRequest return for in operation game.", null);
            i16 = i26;
        } else {
            if (A()) {
                z8 z8VarKe = ((w6) n0.c(w6.class)).ke();
                nk2 nk2VarS = z8VarKe.S("NearbyLiveTab");
                this.f444662x = nk2VarS != null;
                boolean z16 = userRequest.f444657p;
                int i28 = userRequest.f444642a;
                i16 = i26;
                if (z16 && (i28 == 10 || i28 == 9)) {
                    mi1Var.set(0, Boolean.TRUE);
                    li1 li1VarD = kVar.d();
                    mi1Var.set(1, li1VarD != null ? li1VarD.getByteString(9) : null);
                }
                zb2Var.set(12, new y71());
                if (!z16 && (y71Var = (y71) zb2Var.getCustom(12)) != null) {
                    if (nk2VarS != null) {
                        this.f444661w = nk2VarS.getInteger(13);
                        this.f444660v = z8VarKe.U0("NearbyLiveTab");
                        y71Var.set(0, Long.valueOf(nk2VarS.getLong(3)));
                        y71Var.set(1, nk2VarS.getString(8));
                        y71Var.set(2, nk2VarS.getByteString(7));
                        if (g12.g.f235098a.b()) {
                            y71Var.set(3, "FinderLiveEntrance");
                        } else {
                            y71Var.set(3, "NearbyEntrance");
                        }
                        if (i28 == 10 || i28 == 9) {
                            mi1Var.set(0, Boolean.TRUE);
                            li1 li1Var = (li1) nk2VarS.getCustom(30);
                            mi1Var.set(1, li1Var != null ? li1Var.getByteString(5) : null);
                        }
                    }
                    StringBuilder sb6 = new StringBuilder("[buildRedDotRequest] pullType:");
                    sb6.append(i28);
                    sb6.append(" isRedDotRequest=");
                    sb6.append(this.f444662x);
                    sb6.append(" tab_tips_path=");
                    sb6.append(y71Var.getString(3));
                    sb6.append("  tabTipsByPassInfo=");
                    sb6.append(y71Var.getByteString(2) != null);
                    sb6.append(" objectId=");
                    sb6.append(v.t(y71Var.getLong(0)));
                    sb6.append(' ');
                    m2.j("Finder.CgiFinderNavLiveStream", sb6.toString(), null);
                }
            } else {
                i16 = i26;
            }
            zb2Var.set(22, mi1Var);
            m2.j("Finder.CgiFinderNavLiveStream", "preloadInfo: total_preload_cnt=" + mi1Var.getInteger(2) + ", total_fail_preload_cnt=" + mi1Var.getInteger(3) + ", total_effective_preload_cnt=" + mi1Var.getInteger(4) + ", is_preload_request=" + mi1Var.getBoolean(0) + ", preload_type=" + mi1Var.getInteger(5) + ", client_predict_score=" + mi1Var.getFloat(6), null);
            StringBuilder sb7 = new StringBuilder("resetPreloadCnt total_preload_cnt: ");
            sb7.append(bh2.k.f15931l);
            sb7.append(" total_fail_preload_cnt: ");
            sb7.append(bh2.k.f15932m);
            sb7.append(" total_effective_preload_cnt: ");
            sb7.append(bh2.k.f15933n);
            m2.j("NewSquarePreloadUtil", sb7.toString(), null);
            bh2.k.f15931l = 0;
            bh2.k.f15932m = 0;
            bh2.k.f15933n = 0;
        }
        if (A()) {
            n10 n10Var = new n10();
            g4 g4Var = g4.f96694a;
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            cg2.a aVar = cg2.a.f23645a;
            Resources resources = a3.f181960a.getResources();
            com.tencent.mm.ui.pg pgVarA = qg.a(a3.f181960a);
            System.nanoTime();
            boolean z17 = oj.y() || oj.Q() || oj.A();
            String str = z.f182616a;
            int i29 = pgVarA.f196354a;
            if (!z17 && i29 > (i17 = pgVarA.f196355b)) {
                i29 = i17;
            }
            n10Var.set(0, Integer.valueOf(g4Var.d(context, ((((i29 - lk.a(a3.f181960a, 36)) / 2) - resources.getDimensionPixelSize(R.dimen.c9)) - resources.getDimensionPixelSize(R.dimen.dv)) - resources.getDimensionPixelSize(R.dimen.bn), 12.0f)));
            zb2Var.set(26, n10Var);
            StringBuilder sb8 = new StringBuilder("buildClientSpecificConfig: pullType=");
            sb8.append(i19);
            sb8.append(", recommend_reason_len=");
            n10 n10Var2 = (n10) zb2Var.getCustom(26);
            sb8.append(n10Var2 != null ? Integer.valueOf(n10Var2.getInteger(0)) : null);
            m2.j("Finder.CgiFinderNavLiveStream", sb8.toString(), null);
        }
        zb2Var.set(11, 0);
        zb2Var.set(24, userRequest.f444645d);
        zb2Var.set(18, Long.valueOf(userRequest.f444648g));
        zb2Var.set(17, Integer.valueOf(userRequest.f444643b));
        zb2Var.getList(19).addAll(userRequest.f444646e);
        zb2Var.set(6, j4.d(j4Var, null, new LinkedList(((j2) ((o7) n0.c(o7.class))).aa("FinderNavLiveStream")), 1, null));
        zb2Var.set(21, userRequest.f444649h);
        zb2Var.set(20, userRequest.f444650i);
        zb2Var.set(23, userRequest.f444655n);
        zb2Var.set(25, userRequest.f444656o);
        lVar.f66574a = zb2Var;
        ac2 ac2Var = new ac2();
        ac2Var.set(0, new kd());
        kd kdVar = (kd) ac2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ac2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findernavlivestream";
        lVar.f66577d = 7312;
        i52 i52Var2 = userRequest.f444650i;
        int integer = i52Var2 != null ? i52Var2.getInteger(0) : 10000;
        this.f444659u = integer;
        k(lVar.a());
        StringBuilder sb9 = new StringBuilder("[CgiFinderNavLiveStream#init] commentScene=");
        sb9.append(i18);
        sb9.append(", from_comment_scene=");
        sb9.append(zb2Var.getString(24));
        sb9.append(", pullType=");
        sb9.append(i19);
        sb9.append(", preloadType=");
        sb9.append(i16);
        sb9.append(", longitude=");
        sb9.append(zb2Var.getFloat(3));
        sb9.append(" latitude=");
        sb9.append(zb2Var.getFloat(4));
        sb9.append(" lastBuffer:");
        sb9.append(zb2Var.getByteString(2));
        sb9.append(",liveTabId: ");
        i52 i52Var3 = (i52) zb2Var.getCustom(20);
        sb9.append(i52Var3 != null ? Integer.valueOf(i52Var3.getInteger(0)) : null);
        sb9.append(",tabId: ");
        sb9.append(integer);
        sb9.append(", subTabId: ");
        i52 i52Var4 = (i52) zb2Var.getCustom(20);
        sb9.append((i52Var4 == null || (list = i52Var4.getList(6)) == null || (i52Var = (i52) ph5.n0.Y(list, 0)) == null) ? null : Integer.valueOf(i52Var.getInteger(0)));
        sb9.append(",liveReportInfo: ");
        sb9.append((a02) zb2Var.getCustom(21));
        sb9.append(",speed=");
        jg1 jg1Var = (jg1) zb2Var.getCustom(16);
        sb9.append((jg1Var == null || (ig1Var = (ig1) jg1Var.getCustom(0)) == null) ? null : Integer.valueOf(ig1Var.getInteger(0)));
        sb9.append(", pre_navlive_more_live_objects_buffer=");
        sb9.append(zb2Var.getByteString(25));
        m2.j("Finder.CgiFinderNavLiveStream", sb9.toString(), null);
    }
}
