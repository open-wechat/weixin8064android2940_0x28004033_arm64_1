package yc2;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.Base64;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.autogen.mmdata.rpt.EnterFinderLiveFromRedDotReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderAudienceActionLogStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderAudienceHistoryLiveActionLogStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastPageInStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastPageOutStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveCdnUserEnterLiveTimeCostStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveNoticeLogStruct;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.live.plugin.pe0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import dz0.pa;
import dz0.w6;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import qb2.fd;
import qb2.i8;
import qb2.nc;
import wd2.e6;
import wq4.a72;
import zd2.c6;

@cv4.b
/* loaded from: classes3.dex */
public final class p0 extends bv4.w implements y00.w0 {
    public static boolean L1 = false;
    public static long M1 = 0;
    public static long N1 = 0;
    public static long O1 = 0;
    public static long P1 = 0;
    public static int Q1 = 0;
    public static int R1 = 0;
    public static long S1 = 0;
    public static String T1 = "";
    public static Object U1;
    public final ArrayList A;
    public boolean A1;
    public int B;
    public boolean B1;
    public int C;
    public t3 C1;
    public int D;
    public boolean D1;
    public int E;
    public boolean E1;
    public int F;
    public String F1;
    public int G;
    public boolean G1;
    public int H;
    public k4 H1;
    public int I;
    public boolean I1;

    /* renamed from: J */
    public boolean f434203J;
    public boolean J1;
    public JSONObject K;
    public final HashMap K1;
    public String L;
    public long M;
    public long N;
    public long P;
    public long Q;
    public boolean R;
    public final zd2.a S;
    public final zd2.a T;
    public final zd2.a U;
    public boolean V;
    public String W;
    public s1 X;
    public boolean Y;
    public k3 Z;

    /* renamed from: d */
    public long f434204d;

    /* renamed from: e */
    public long f434205e;

    /* renamed from: h */
    public long f434208h;

    /* renamed from: l1 */
    public long f434210l1;

    /* renamed from: m */
    public int f434211m;

    /* renamed from: n */
    public int f434212n;

    /* renamed from: o */
    public int f434213o;

    /* renamed from: p */
    public long f434214p;

    /* renamed from: p0 */
    public long f434215p0;

    /* renamed from: p1 */
    public int f434216p1;

    /* renamed from: q */
    public final ConcurrentHashMap f434217q;

    /* renamed from: q1 */
    public boolean f434218q1;

    /* renamed from: r */
    public Map f434219r;

    /* renamed from: r1 */
    public boolean f434220r1;

    /* renamed from: s */
    public String f434221s;

    /* renamed from: s1 */
    public int f434222s1;

    /* renamed from: t */
    public String f434223t;

    /* renamed from: t1 */
    public int f434224t1;

    /* renamed from: u */
    public int f434225u;

    /* renamed from: u1 */
    public final ArrayList f434226u1;

    /* renamed from: v */
    public int f434227v;

    /* renamed from: v1 */
    public boolean f434228v1;

    /* renamed from: w */
    public int f434229w;

    /* renamed from: w1 */
    public boolean f434230w1;

    /* renamed from: x */
    public int f434231x;

    /* renamed from: x0 */
    public long f434232x0;

    /* renamed from: x1 */
    public o2 f434233x1;

    /* renamed from: y */
    public int f434234y;

    /* renamed from: y0 */
    public long f434235y0;

    /* renamed from: y1 */
    public int f434236y1;

    /* renamed from: z */
    public int f434237z;

    /* renamed from: z1 */
    public String f434238z1;

    /* renamed from: f */
    public String f434206f = "";

    /* renamed from: g */
    public String f434207g = "";

    /* renamed from: i */
    public String f434209i = "";

    public p0() {
        m3 m3Var = m3.f434128e;
        this.f434217q = new ConcurrentHashMap();
        this.f434219r = new LinkedHashMap();
        this.f434221s = "";
        this.f434223t = "";
        this.A = new ArrayList();
        this.L = "";
        this.S = new zd2.a("multiVoice");
        this.T = new zd2.a("singleVoice");
        this.U = new zd2.a("ktvVoice");
        this.W = "";
        this.X = s1.f434493e;
        this.Z = k3.f434064f;
        this.f434226u1 = new ArrayList();
        this.f434233x1 = o2.f434190e;
        this.f434238z1 = "";
        this.C1 = t3.f434550e;
        this.F1 = "";
        this.H1 = k4.f434068f;
        this.K1 = new HashMap();
    }

    public static void He(p0 p0Var, int i16, Map map, int i17, Object obj) throws JSONException {
        Set<Map.Entry> setEntrySet;
        Map map2 = (i17 & 2) != 0 ? null : map;
        p0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        if (map2 != null && (setEntrySet = map2.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "reportInputAction: " + jSONObject, null);
        Ma(p0Var, q3.P2, strR, 0L, null, null, null, null, null, 252, null);
    }

    public static /* synthetic */ void Jc(p0 p0Var, y3 y3Var, Boolean bool, pe0 pe0Var, int i16, Object obj) throws JSONException {
        if ((i16 & 2) != 0) {
            bool = null;
        }
        if ((i16 & 4) != 0) {
            pe0Var = pe0.f107836f;
        }
        p0Var.yc(y3Var, bool, pe0Var);
    }

    public static void Ma(p0 p0Var, q3 action, String str, long j16, String str2, String str3, String str4, String str5, String str6, int i16, Object obj) {
        long j17 = (i16 & 4) != 0 ? -1L : j16;
        String str7 = (i16 & 8) != 0 ? null : str2;
        String str8 = (i16 & 16) != 0 ? "" : str3;
        String str9 = (i16 & 32) != 0 ? "" : str4;
        String str10 = (i16 & 64) != 0 ? null : str5;
        String contextId = (i16 & 128) != 0 ? "" : str6;
        p0Var.getClass();
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        if (p0Var.X != s1.f434494f || action == q3.Q2 || action == q3.D1) {
            p0Var.fa(action, str, j17, str7, str8, str9, str10, contextId);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "report21084, LIVE_STOPPED, do need to report !", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void Md(yc2.p0 r12, yc2.c4 r13, java.lang.String r14, java.lang.String r15, int r16, org.json.JSONObject r17, int r18, java.lang.Object r19) {
        /*
            r0 = r12
            r1 = r13
            r2 = r18 & 4
            java.lang.String r3 = ""
            if (r2 == 0) goto La
            r2 = r3
            goto Lb
        La:
            r2 = r15
        Lb:
            r4 = r18 & 8
            r5 = 0
            if (r4 == 0) goto L12
            r4 = r5
            goto L14
        L12:
            r4 = r16
        L14:
            r6 = r18 & 16
            r7 = 0
            if (r6 == 0) goto L1b
            r6 = r7
            goto L1d
        L1b:
            r6 = r17
        L1d:
            r12.getClass()
            java.lang.String r8 = "type"
            kotlin.jvm.internal.o.g(r13, r8)
            java.lang.String r9 = "comment"
            kotlin.jvm.internal.o.g(r2, r9)
            int r9 = r13.ordinal()
            if (r9 == 0) goto L72
            r5 = 7
            r10 = 1
            if (r9 == r5) goto L6f
            r5 = 2
            if (r9 == r5) goto L6a
            r2 = 3
            if (r9 == r2) goto L5b
            r2 = 4
            if (r9 == r2) goto L55
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "reportLettery ERROR: "
            r2.<init>(r5)
            java.lang.String r5 = r13.name()
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            java.lang.String r5 = "HABBYGE-MALI.HellLiveVisitorReoprter"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r2, r7)
            goto L76
        L55:
            int r2 = r0.f434216p1
            int r2 = r2 + r10
            r0.f434216p1 = r2
            goto L76
        L5b:
            boolean r2 = r0.E1
            if (r2 == 0) goto La7
            java.lang.String r2 = r0.F1
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto La7
            java.lang.String r2 = r0.F1
            goto L77
        L6a:
            r0.E1 = r10
            r0.F1 = r2
            goto L76
        L6f:
            r0.f434218q1 = r10
            goto L76
        L72:
            r0.E1 = r5
            r0.F1 = r3
        L76:
            r2 = r14
        L77:
            if (r6 != 0) goto L7e
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
        L7e:
            int r1 = r1.f433795d
            r6.put(r8, r1)
            if (r2 != 0) goto L86
            goto L87
        L86:
            r3 = r2
        L87:
            java.lang.String r1 = "result"
            r6.put(r1, r3)
            if (r4 == 0) goto L93
            java.lang.String r1 = "ui_type"
            r6.put(r1, r4)
        L93:
            yc2.q3 r1 = yc2.q3.f434398y
            java.lang.String r2 = r6.toString()
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 252(0xfc, float:3.53E-43)
            r11 = 0
            r0 = r12
            Ma(r0, r1, r2, r3, r5, r6, r7, r8, r9, r10, r11)
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yc2.p0.Md(yc2.p0, yc2.c4, java.lang.String, java.lang.String, int, org.json.JSONObject, int, java.lang.Object):void");
    }

    public static void Pa(p0 p0Var, q3 action, String str, long j16, String str2, String str3, String str4, String str5, String str6, int i16, Object obj) throws JSONException {
        long j17 = (i16 & 4) != 0 ? -1L : j16;
        String str7 = (i16 & 8) != 0 ? null : str2;
        String str8 = (i16 & 16) != 0 ? "" : str3;
        String str9 = (i16 & 32) != 0 ? "" : str4;
        String str10 = (i16 & 64) != 0 ? null : str5;
        String contextId = (i16 & 128) != 0 ? "" : str6;
        p0Var.getClass();
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        p0Var.fa(action, str, j17, str7, str8, str9, str10, contextId);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(44:370|(2:372|(2:374|(4:376|(1:378)(1:379)|380|(1:382)(1:383))(2:384|385))(1:386))(0)|387|(2:390|(6:683|392|(2:395|393)|695|(1:399)|400))|404|(1:406)(1:407)|408|(2:425|(3:427|(1:(1:430)(1:431))(1:432)|433))(2:415|(3:417|(1:(1:420)(1:421))(1:422)|423)(1:424))|434|(1:441)(1:440)|442|(1:448)(1:447)|(1:450)|451|(8:453|(1:455)|456|(1:458)(1:459)|460|(1:462)(1:463)|(1:468)(1:467)|(1:473))|474|(7:680|475|(1:477)(1:478)|(1:480)(4:481|482|681|483)|484|485|689)|(1:487)(63:488|(1:490)|495|505|685|506|507|691|508|(8:510|(1:512)(1:513)|(1:515)(1:516)|517|(1:523)(1:522)|(1:525)|526|527)|528|534|(10:536|(1:538)|664|(1:666)(1:667)|(1:670)|671|(1:673)(1:674)|(1:676)|677|678)(1:539)|540|(1:546)(1:545)|(1:548)|549|(1:551)|552|(1:556)|557|(1:562)(1:561)|563|(4:567|(2:568|(3:570|(1:572)(1:573)|(2:697|575)(1:576))(2:696|577))|578|(1:582))|583|687|584|(1:586)(1:588)|(1:591)|592|(1:594)(1:595)|596|(1:599)|600|(1:603)|604|(2:606|(3:608|(1:611)|612))(2:613|(3:615|(1:618)|619))|620|(1:622)|623|(1:625)(1:626)|627|(1:629)|630|(1:632)|633|(1:639)(1:638)|(1:641)(1:642)|643|(1:645)|646|(1:648)(6:649|(4:652|(3:699|654|702)(1:701)|700|650)|698|655|(1:657)|658)|659|(1:661)(1:662)|663|664|(0)(0)|(0)|671|(0)(0)|(0)|677|678)|491|492|693|493|494|495|505|685|506|507|691|508|(0)|528|534|(0)(0)|540|(9:542|546|(0)|549|(0)|552|(2:554|556)|557|(27:559|562|563|(5:565|567|(3:568|(0)(0)|576)|578|(2:580|582))|583|687|584|(0)(0)|(0)|592|(0)(0)|596|(0)|600|(0)|604|(0)(0)|620|(0)|623|(0)(0)|627|(0)|630|(0)|633|(10:635|639|(0)(0)|643|(0)|646|(0)(0)|659|(0)(0)|663)(0))(0))(0)|664|(0)(0)|(0)|671|(0)(0)|(0)|677|678) */
    /* JADX WARN: Can't wrap try/catch for region: R(63:488|(1:490)|495|505|685|506|507|691|508|(8:510|(1:512)(1:513)|(1:515)(1:516)|517|(1:523)(1:522)|(1:525)|526|527)|528|534|(10:536|(1:538)|664|(1:666)(1:667)|(1:670)|671|(1:673)(1:674)|(1:676)|677|678)(1:539)|540|(1:546)(1:545)|(1:548)|549|(1:551)|552|(1:556)|557|(1:562)(1:561)|563|(4:567|(2:568|(3:570|(1:572)(1:573)|(2:697|575)(1:576))(2:696|577))|578|(1:582))|583|687|584|(1:586)(1:588)|(1:591)|592|(1:594)(1:595)|596|(1:599)|600|(1:603)|604|(2:606|(3:608|(1:611)|612))(2:613|(3:615|(1:618)|619))|620|(1:622)|623|(1:625)(1:626)|627|(1:629)|630|(1:632)|633|(1:639)(1:638)|(1:641)(1:642)|643|(1:645)|646|(1:648)(6:649|(4:652|(3:699|654|702)(1:701)|700|650)|698|655|(1:657)|658)|659|(1:661)(1:662)|663|664|(0)(0)|(0)|671|(0)(0)|(0)|677|678) */
    /* JADX WARN: Code restructure failed: missing block: B:496:0x0393, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:529:0x0424, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:531:0x0426, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:533:0x0428, code lost:
    
        r2 = null;
        com.tencent.mm.sdk.platformtools.m2.j(r6, "appendLikeUserName err: " + r0.getMessage(), null);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:386:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x03d0 A[Catch: Exception -> 0x0424, TryCatch #6 {Exception -> 0x0424, blocks: (B:508:0x03ca, B:510:0x03d0, B:515:0x03db, B:517:0x03ea, B:519:0x0407, B:525:0x0413, B:526:0x0416, B:516:0x03e1), top: B:691:0x03ca }] */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x0611 A[Catch: all -> 0x061b, TRY_LEAVE, TryCatch #4 {all -> 0x061b, blocks: (B:584:0x0604, B:586:0x0611), top: B:687:0x0604 }] */
    /* JADX WARN: Removed duplicated region for block: B:588:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x0735  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:629:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:639:0x0788  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:648:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x0846  */
    /* JADX WARN: Removed duplicated region for block: B:661:0x08b6  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x08c0  */
    /* JADX WARN: Removed duplicated region for block: B:666:0x0abd  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x0ac1  */
    /* JADX WARN: Removed duplicated region for block: B:670:0x0ac5  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x0ad3  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x0ad5  */
    /* JADX WARN: Removed duplicated region for block: B:676:0x0add  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x05a9 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void Qe(yc2.p0 r31, android.content.Context r32, yc2.t3 r33, android.os.Bundle r34, boolean r35, java.lang.String r36, int r37, java.lang.Object r38) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2820
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yc2.p0.Qe(yc2.p0, android.content.Context, yc2.t3, android.os.Bundle, boolean, java.lang.String, int, java.lang.Object):void");
    }

    public static void Vc(p0 p0Var, int i16, Integer num, Integer num2, Boolean bool, Integer num3, int i17, Object obj) throws JSONException {
        Integer num4 = (i17 & 2) != 0 ? null : num;
        Integer num5 = (i17 & 4) != 0 ? null : num2;
        Boolean bool2 = (i17 & 8) != 0 ? null : bool;
        Integer num6 = (i17 & 16) != 0 ? null : num3;
        p0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        if (num4 != null) {
            jSONObject.put("audio_switch", num4.intValue());
        }
        if (num5 != null) {
            jSONObject.put("pause_status", num5.intValue());
        }
        if (num6 != null) {
            jSONObject.put("enter_mode", num6.intValue());
        }
        if (bool2 != null) {
            jSONObject.put("pop_window_type", bool2.booleanValue() ? 1 : 2);
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "reportFloatWindow21084 json:" + jSONObject, null);
        Ma(p0Var, q3.Y1, strR, 0L, null, null, null, null, null, 252, null);
    }

    public static /* synthetic */ void Xd(p0 p0Var, a4 a4Var, o2 o2Var, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            o2Var = o2.f434190e;
        }
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        p0Var.Wd(a4Var, o2Var, i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:265:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void Zb(yc2.p0 r18, yc2.u3 r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, int r25, long r26, org.json.JSONObject r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, boolean r32, java.lang.String r33, int r34, java.lang.Object r35) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 738
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yc2.p0.Zb(yc2.p0, yc2.u3, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, long, org.json.JSONObject, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, int, java.lang.Object):void");
    }

    public static void hb(p0 p0Var, int i16, String str, int i17, Object obj) {
        String str2 = (i17 & 2) != 0 ? null : str;
        p0Var.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("button_type", i16);
            if (str2 != null) {
                jSONObject.put("theme_content", str2);
            }
            Ma(p0Var, q3.f434370p0, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        } catch (Throwable unused) {
        }
    }

    public static void hc(p0 p0Var, u3 action, qd2.k0 item, String str, Map map, int i16, Object obj) throws JSONException {
        String str2 = (i16 & 4) != 0 ? null : str;
        Map map2 = (i16 & 8) != 0 ? null : map;
        p0Var.getClass();
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(item, "item");
        JSONObject jSONObject = new JSONObject();
        String str3 = item.f335600x;
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("couponid", str3);
        jSONObject.put("style", item.f335598v.getInteger(3));
        String str4 = item.f335602z;
        if (str4 == null) {
            str4 = "";
        }
        jSONObject.put("discount", str4);
        String str5 = item.F;
        jSONObject.put("condi", str5 != null ? str5 : "");
        jSONObject.put("c_type", item.f335601y);
        jSONObject.put("condi_type", item.f335598v.getInteger(14) != 1 ? 0 : 1);
        jSONObject.put("task_type", item.f335598v.getInteger(29));
        if (str2 == null) {
            str2 = "0";
        }
        jSONObject.put("click_result", str2);
        jSONObject.put("click_button_action", item.f335598v.getInteger(21));
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        Zb(p0Var, action, null, "", null, null, null, 0, 0L, jSONObject, null, null, null, false, null, 16120, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "reportCommerceCouponAction json:" + jSONObject, null);
    }

    public static /* synthetic */ void jd(p0 p0Var, int i16, String str, int i17, int i18, Object obj) throws JSONException {
        if ((i18 & 2) != 0) {
            str = "";
        }
        if ((i18 & 4) != 0) {
            i17 = 0;
        }
        p0Var.dd(i16, str, i17);
    }

    public static /* synthetic */ void sd(p0 p0Var, int i16, int i17, String str, String str2, int i18, Object obj) throws JSONException {
        if ((i18 & 2) != 0) {
            i17 = -1;
        }
        if ((i18 & 4) != 0) {
            str = null;
        }
        if ((i18 & 8) != 0) {
            str2 = null;
        }
        p0Var.ld(i16, i17, str, str2);
    }

    public void Ad(m4 type, String str, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(type, "type");
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iOrdinal = type.ordinal();
        if (iOrdinal == 2) {
            ux1.o.f376770m = String.valueOf(this.f434214p);
            ux1.o.f376771n = jCurrentTimeMillis;
            this.f434236y1 += i16;
        } else if (iOrdinal == 3 || iOrdinal == 5) {
            ux1.o.f376770m = String.valueOf(this.f434214p);
            ux1.o.f376771n = jCurrentTimeMillis;
        } else if (iOrdinal == 6) {
            if (i16 != 0 || this.G1) {
                return;
            } else {
                this.G1 = true;
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", type.f434150d);
        jSONObject.put("giftid", str);
        jSONObject.put("num", i16);
        Ma(this, q3.f434402z, jSONObject.toString(), jCurrentTimeMillis, null, null, null, null, null, 248, null);
    }

    public final void Af(JSONObject chnlExtra) {
        kotlin.jvm.internal.o.g(chnlExtra, "chnlExtra");
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "updateVisitorBaseChnlExtra chnlExtra: " + chnlExtra + " liveVisitorBaseChnlExtra: " + this.K, null);
        JSONObject jSONObject = this.K;
        if (jSONObject == null) {
            this.K = chnlExtra;
        } else {
            this.K = Fa(chnlExtra, jSONObject);
        }
    }

    public final void Ba(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "#markMicLaunched " + j16, null);
        FinderLiveCdnUserEnterLiveTimeCostStruct finderLiveCdnUserEnterLiveTimeCostStructGa = ga(j16);
        finderLiveCdnUserEnterLiveTimeCostStructGa.f54262e = j16;
        finderLiveCdnUserEnterLiveTimeCostStructGa.f54269l = kc.c();
    }

    public final void Ca(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "#markPlayerConnect " + j16, null);
        FinderLiveCdnUserEnterLiveTimeCostStruct finderLiveCdnUserEnterLiveTimeCostStructGa = ga(j16);
        finderLiveCdnUserEnterLiveTimeCostStructGa.f54262e = j16;
        if (finderLiveCdnUserEnterLiveTimeCostStructGa.f54265h == 0) {
            finderLiveCdnUserEnterLiveTimeCostStructGa.f54265h = kc.c();
        }
    }

    public void Cd(m4 type, String str, int i16, String str2, String str3, String str4) {
        kotlin.jvm.internal.o.g(type, "type");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", type.f434150d);
        jSONObject.put("giftid", str);
        jSONObject.put("num", i16);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iOrdinal = type.ordinal();
        if (iOrdinal == 0) {
            if (str2 != null) {
                jSONObject.put("animate_url", str2);
            }
            if (str4 != null) {
                jSONObject.put("icon_url", str4);
            }
            if (str3 != null) {
                jSONObject.put("back_url", str3);
            }
        } else if (iOrdinal == 2) {
            ux1.o.f376770m = String.valueOf(this.f434214p);
            ux1.o.f376771n = jCurrentTimeMillis;
            this.f434236y1 += i16;
        } else if (iOrdinal == 3 || iOrdinal == 5) {
            ux1.o.f376770m = String.valueOf(this.f434214p);
            ux1.o.f376771n = jCurrentTimeMillis;
        } else if (iOrdinal != 6) {
            if (iOrdinal == 16) {
                if (str4 != null) {
                    jSONObject.put("icon_url", str4);
                }
                if (str3 != null) {
                    jSONObject.put("back_url", str3);
                }
            } else if (iOrdinal == 17 && str2 != null) {
                jSONObject.put("animate_url", str2);
            }
        } else if (i16 != 0 || this.G1) {
            return;
        } else {
            this.G1 = true;
        }
        Ma(this, q3.f434402z, jSONObject.toString(), jCurrentTimeMillis, null, null, null, null, null, 248, null);
    }

    public final void Ce(int i16) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("service_type", i16);
        jSONObject.put("commerceAction", 1015);
        Ma(this, q3.f434379s, String.valueOf(jSONObject), 0L, null, null, null, null, null, 252, null);
    }

    public final void Db(j1 result, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(result, "result");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", result.f434046d);
        jSONObject.put("screen_type", i16);
        Ma(this, q3.F, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void Ed(c2 type, String giftId) throws JSONException {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(giftId, "giftId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", type.f433774d);
        jSONObject.put("giftid", giftId);
        Ma(this, q3.S, String.valueOf(jSONObject), 0L, null, null, null, null, null, 252, null);
    }

    public final JSONObject Fa(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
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

    public final void Fd(v1 action, long j16, long j17, int i16) {
        String strS;
        String strS2;
        kotlin.jvm.internal.o.g(action, "action");
        FinderAudienceHistoryLiveActionLogStruct finderAudienceHistoryLiveActionLogStruct = new FinderAudienceHistoryLiveActionLogStruct();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        finderAudienceHistoryLiveActionLogStruct.f53666d = finderAudienceHistoryLiveActionLogStruct.b("contextid", strC, true);
        finderAudienceHistoryLiveActionLogStruct.f53667e = action.f434638d;
        if (j16 == -1) {
            strS = String.valueOf(j16);
        } else {
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            strS = fx1.b.s(j16);
        }
        finderAudienceHistoryLiveActionLogStruct.f53668f = finderAudienceHistoryLiveActionLogStruct.b("liveid", strS, true);
        if (j17 == -1) {
            strS2 = String.valueOf(j17);
        } else {
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            strS2 = fx1.b.s(j17);
        }
        finderAudienceHistoryLiveActionLogStruct.f53669g = finderAudienceHistoryLiveActionLogStruct.b("feedid", strS2, true);
        finderAudienceHistoryLiveActionLogStruct.f53670h = finderAudienceHistoryLiveActionLogStruct.b(oa.b.INDEX, String.valueOf(i16), true);
        finderAudienceHistoryLiveActionLogStruct.f53671i = System.currentTimeMillis();
        finderAudienceHistoryLiveActionLogStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "report23432, action=" + finderAudienceHistoryLiveActionLogStruct.f53667e + ", liveid=" + finderAudienceHistoryLiveActionLogStruct.f53668f + ", feedid=" + finderAudienceHistoryLiveActionLogStruct.f53669g + ", index=" + finderAudienceHistoryLiveActionLogStruct.f53670h + ", actionts_new=" + finderAudienceHistoryLiveActionLogStruct.f53671i + ", contextid=" + finderAudienceHistoryLiveActionLogStruct.f53666d, null);
    }

    public final void Fe(JSONObject action) throws JSONException {
        kotlin.jvm.internal.o.g(action, "action");
        tb2.e eVar = tb2.e.f363001m;
        if (eVar != null) {
            int iQ3 = ((zd2.v0) eVar.a(zd2.v0.class)).Q3();
            if (iQ3 == 1) {
                action.put("house_manager_identity", "2");
            } else if (iQ3 == 2) {
                action.put("house_manager_identity", "3");
            } else if (iQ3 == 3) {
                action.put("house_manager_identity", "1");
            }
        }
        String string = action.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        Ma(this, q3.f434392w1, wk5.i0.r(string, ",", ";", false), 0L, null, null, null, null, null, 252, null);
    }

    public final void Hb(q3 action, int i16, long j16) throws JSONException {
        kotlin.jvm.internal.o.g(action, "action");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", j16);
        Ma(this, action, String.valueOf(i16), 0L, jSONObject.toString(), null, null, null, null, 244, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Ia(String str, String str2, String str3, Integer num, boolean z16, String str4, Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", URLEncoder.encode(str == null ? "" : str, rv.f32703b));
        jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, URLEncoder.encode(str2 == null ? "" : str2, rv.f32703b));
        if (str3 != null) {
            jSONObject.put("grade", URLEncoder.encode(str3, rv.f32703b));
        }
        int i16 = 1;
        if (num != null && num.intValue() == 20035) {
            jSONObject.put("comment_type", URLEncoder.encode("2", rv.f32703b));
        } else if (num != null && num.intValue() == 1000066) {
            jSONObject.put("comment_type", URLEncoder.encode("1", rv.f32703b));
        } else {
            zd2.b2 b2Var = (zd2.b2) nc.f334681a.i(zd2.b2.class);
            if ((b2Var != null && b2Var.f443599u) == true) {
                jSONObject.put("comment_type", URLEncoder.encode("3", rv.f32703b));
            } else if (num != null && num.intValue() == 20124) {
                jSONObject.put("comment_type", URLEncoder.encode("4", rv.f32703b));
            } else {
                jSONObject.put("comment_type", URLEncoder.encode("0", rv.f32703b));
            }
        }
        if (z16) {
            jSONObject.put("is_group_box", "1");
        } else {
            jSONObject.put("is_group_box", "0");
        }
        jSONObject.put("group_box_number", str4);
        jSONObject.put("has_emoji", md2.k4.f304092a.t1(str != null ? str : "") ? 1 : 0);
        if ((num == null || num.intValue() != 20034) && (num == null || num.intValue() != 20032)) {
            i16 = 0;
        }
        jSONObject.put("has_at", i16);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "reportSendMsg: " + jSONObject, null);
        Ma(this, q3.f434351f, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public void Ie(boolean z16, boolean z17) {
        if (z16) {
            if (z17) {
                bv4.m mVarC = bv4.n0.c(qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa.j5((qa) mVarC, q1.f434318s2, null, null, null, null, null, false, 126, null);
                return;
            } else {
                bv4.m mVarC2 = bv4.n0.c(qa.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                qa.j5((qa) mVarC2, q1.f434321t2, null, null, null, null, null, false, 126, null);
                return;
            }
        }
        if (z17) {
            bv4.m mVarC3 = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            qa.w4((qa) mVarC3, r1.f434438l2, null, null, null, null, null, false, 126, null);
        } else {
            bv4.m mVarC4 = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
            qa.w4((qa) mVarC4, r1.f434440m2, null, null, null, null, null, false, 126, null);
        }
    }

    public final void Jb(k1 action) {
        kotlin.jvm.internal.o.g(action, "action");
        Ma(this, q3.f434367o, String.valueOf(action.f434061d), 0L, null, null, null, null, null, 252, null);
        if (action != k1.f434058f) {
            this.B++;
        }
    }

    public final void Jd(int i16, int i17, Map map) throws JSONException {
        Set<Map.Entry> setEntrySet;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("element", i17);
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "reportInputAction: " + jSONObject, null);
        Ma(this, q3.f434390v2, strR, 0L, null, null, null, null, null, 252, null);
    }

    public final void Je(Integer num, int i16, j3 event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (md2.k4.f304092a.A1()) {
            return;
        }
        boolean z16 = true;
        k3 k3Var = (i16 == 1 || i16 != 2) ? k3.f434063e : k3.f434064f;
        this.Z = k3Var;
        if (this.B1) {
            this.B1 = false;
            return;
        }
        if (num != null && num.intValue() == 0) {
            int iOrdinal = event.ordinal();
            if (iOrdinal == 0) {
                z16 = false;
            } else if (iOrdinal != 1 && iOrdinal != 2) {
                throw new oh5.j();
            }
            if (z16) {
                Ma(this, q3.f434388v, "", 0L, null, null, null, null, null, 252, null);
            }
        }
    }

    public final void Ka(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "onLiveMicModeChange liveMode: " + i16 + " liveSubMode: " + i17, null);
        if (i16 == 2) {
            zd2.a aVar = this.U;
            zd2.a aVar2 = this.S;
            zd2.a aVar3 = this.T;
            if (i17 == 1) {
                aVar3.c();
                zd2.a.b(aVar2, false, 1, null);
                zd2.a.b(aVar, false, 1, null);
            } else if (i17 == 2) {
                aVar2.c();
                zd2.a.b(aVar3, false, 1, null);
                zd2.a.b(aVar, false, 1, null);
            } else {
                if (i17 != 8) {
                    return;
                }
                aVar.c();
                zd2.a.b(aVar2, false, 1, null);
                zd2.a.b(aVar3, false, 1, null);
            }
        }
    }

    public final void Kd(boolean z16, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(URLDecoder.decode(str, ProtocolPackage.ServerEncoding));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("actionType", z16 ? 2 : 1);
        jSONObject2.put("WxaGameReportInfo", jSONObject);
        Ma(this, q3.K, URLEncoder.encode(jSONObject2.toString(), ProtocolPackage.ServerEncoding), 0L, null, null, null, null, null, 252, null);
    }

    public final void Ke(int i16, String str, Integer num, Integer num2, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        if (str != null) {
            jSONObject.put("user_username", str);
        }
        if (num != null) {
            jSONObject.put("user_identity", num.intValue());
        }
        if (num2 != null) {
            jSONObject.put("before_user_identity", num2.intValue());
        }
        if (str2 != null) {
            jSONObject.put("before_user_username", str2);
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        Ma(this, q3.Z1, wk5.i0.r(string, ",", ";", false), 0L, null, null, null, null, null, 252, null);
    }

    public final void Ld(boolean z16, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("exposeClick", z16 ? 2 : 1);
        jSONObject.put("bizuin", str == null ? "" : str);
        jSONObject.put("bizusername", str2 != null ? str2 : "");
        Ma(this, q3.I, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void Mb(int i16, int i17, String boxId, String likeComment) {
        kotlin.jvm.internal.o.g(boxId, "boxId");
        kotlin.jvm.internal.o.g(likeComment, "likeComment");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_group_box", i17);
        jSONObject.put("group_box_number", boxId);
        jSONObject.put("like_comment", likeComment);
        q3 q3Var = q3.L;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append(';');
        sb6.append(jSONObject);
        Ma(this, q3Var, sb6.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void Mc(boolean z16, w1 floatType) {
        kotlin.jvm.internal.o.g(floatType, "floatType");
        w1 w1Var = w1.f434652f;
        if (floatType == w1Var) {
            this.f434218q1 = false;
        }
        long jC = kc.c();
        if (z16) {
            if (this.R) {
                return;
            }
            long j16 = this.M;
            if (j16 > 0) {
                long j17 = jC - j16;
                long j18 = this.P;
                if (j17 <= 0) {
                    j17 = 0;
                }
                this.P = j18 + j17;
                this.M = 0L;
            }
            this.N = jC;
            this.R = true;
            this.f434229w++;
        } else {
            if (!this.R) {
                return;
            }
            long j19 = this.N;
            if (j19 > 0) {
                long j26 = jC - j19;
                long j27 = this.Q;
                if (j26 <= 0) {
                    j26 = 0;
                }
                this.Q = j27 + j26;
                this.N = 0L;
            }
            this.M = jC;
            this.R = false;
        }
        if (floatType == w1.f434651e) {
            ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
            if (ex1.a.f224473p) {
                floatType = w1.f434656m;
            } else if (this.V) {
                floatType = w1.f434655i;
                this.V = false;
            } else {
                floatType = w1.f434654h;
            }
        } else if (floatType == w1Var) {
            this.V = false;
        }
        if (this.Y) {
            floatType = w1.f434657n;
            this.Y = false;
        }
        Ma(this, q3.f434363m, String.valueOf(floatType.f434660d), 0L, null, null, null, null, null, 252, null);
    }

    public void Na(long j16, long j17, String anchorFinderUsername, String commentScene, int i16, String str, String str2) {
        Resources resources;
        Configuration configuration;
        kotlin.jvm.internal.o.g(anchorFinderUsername, "anchorFinderUsername");
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        long jCurrentTimeMillis = System.currentTimeMillis();
        FinderAudienceActionLogStruct finderAudienceActionLogStruct = new FinderAudienceActionLogStruct();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        finderAudienceActionLogStruct.f53643d = finderAudienceActionLogStruct.b("LiveID", fx1.b.s(j16), true);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        finderAudienceActionLogStruct.f53644e = finderAudienceActionLogStruct.b("FeedID", fx1.b.s(j17), true);
        finderAudienceActionLogStruct.f53645f = finderAudienceActionLogStruct.b("UserName", this.f434206f, true);
        finderAudienceActionLogStruct.f53647h = finderAudienceActionLogStruct.b("CommentScene", commentScene, true);
        finderAudienceActionLogStruct.f53648i = this.f434212n;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        finderAudienceActionLogStruct.f53649j = finderAudienceActionLogStruct.b("ContextId", fx1.b.c(), true);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        if (strD == null) {
            strD = "";
        }
        finderAudienceActionLogStruct.f53650k = finderAudienceActionLogStruct.b("ClickTabContextId", strD, true);
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderAudienceActionLogStruct.f53651l = finderAudienceActionLogStruct.b("SessionID", strYa, true);
        finderAudienceActionLogStruct.D = finderAudienceActionLogStruct.b("chnl_extra", str2 != null ? wk5.i0.r(str2, ",", ";", false) : null, true);
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        Context context = k0Var != null ? k0Var.getContext() : null;
        finderAudienceActionLogStruct.f53663x = context != null && (resources = context.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2 ? 2L : 1L;
        finderAudienceActionLogStruct.f53659t = jCurrentTimeMillis;
        finderAudienceActionLogStruct.f53660u = i16;
        finderAudienceActionLogStruct.f53661v = finderAudienceActionLogStruct.b("ActionResult", str != null ? wk5.i0.r(str, ",", ";", false) : "", true);
        ((h0) bv4.n0.c(h0.class)).getClass();
        finderAudienceActionLogStruct.f53662w = h0.f433913i.e(finderAudienceActionLogStruct.f53647h, this.f434211m);
        finderAudienceActionLogStruct.f53663x = this.Z.f434066d;
        finderAudienceActionLogStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "report21084FromOutside, liveId=" + finderAudienceActionLogStruct.f53643d + ", feedId=" + finderAudienceActionLogStruct.f53644e + ", username=" + finderAudienceActionLogStruct.f53645f + ", topic=" + finderAudienceActionLogStruct.f53646g + ", commentScene=" + finderAudienceActionLogStruct.f53647h + ", isPrivate=" + finderAudienceActionLogStruct.f53648i + ", contextId=" + finderAudienceActionLogStruct.f53649j + ", clickTabContextId=" + finderAudienceActionLogStruct.f53650k + ", sessionId=" + finderAudienceActionLogStruct.f53651l + ", sessionBuffer=" + finderAudienceActionLogStruct.f53652m + ", shopPermit=" + finderAudienceActionLogStruct.f53653n + ", enterSessionId=" + finderAudienceActionLogStruct.f53654o + ", liveTime=" + finderAudienceActionLogStruct.f53655p + ", floatDuration=" + finderAudienceActionLogStruct.f53657r + ", fullDuration=" + finderAudienceActionLogStruct.f53656q + ", enterStatus=" + finderAudienceActionLogStruct.f53658s + ", actionTS=" + finderAudienceActionLogStruct.f53659t + ", action=" + finderAudienceActionLogStruct.f53660u + ", enterIconType=" + finderAudienceActionLogStruct.f53662w + ", pageType=" + finderAudienceActionLogStruct.f53663x + ", adData=" + finderAudienceActionLogStruct.f53664y + ", scenenote=" + finderAudienceActionLogStruct.f53665z + ", identityType=" + finderAudienceActionLogStruct.A + ", request_id=" + finderAudienceActionLogStruct.B + ", actionStyle=" + finderAudienceActionLogStruct.F + ", actionResult=" + finderAudienceActionLogStruct.f53661v + ", couponId=" + finderAudienceActionLogStruct.G + ", chnlExtra=" + finderAudienceActionLogStruct.D, null);
    }

    public final void Nc(boolean z16, int i16, long j16, int i17, int i18, long j17) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_type", i16);
        nc ncVar = nc.f334681a;
        Integer num = nc.B;
        jSONObject.put("enter_mode", num != null ? num.intValue() : 0);
        jSONObject.put("windows_type", i17);
        jSONObject.put("liveid_type", i18);
        if (i16 == 2 || i16 == 3) {
            jSONObject.put("stay_time", j16);
            jSONObject.put("watch_time", j17 > 0 ? j17 : 0L);
        }
        StringBuilder sb6 = new StringBuilder("reportFloatMode 21084, enterMode=");
        sb6.append(nc.B);
        sb6.append(" action:");
        sb6.append(z16 ? q3.f434371p1 : q3.f434361l1);
        sb6.append(", chnlExtra:");
        sb6.append(jSONObject);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", sb6.toString(), null);
        Ma(this, z16 ? q3.f434371p1 : q3.f434361l1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void Oe(int i16, i8 locMsg) throws JSONException {
        kotlin.jvm.internal.o.g(locMsg, "locMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        JSONObject jSONObject2 = new JSONObject();
        a72 a72Var = locMsg.f334488k;
        jSONObject2.put("city", a72Var.getString(2));
        jSONObject2.put("poiName", a72Var.getString(3));
        jSONObject2.put("poiAddress", a72Var.getString(4));
        jSONObject2.put("poiClassifyId", a72Var.getString(5));
        jSONObject.put(oa.b.LOCATION, jSONObject2);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "reportInputAction: " + jSONObject, null);
        Ma(this, q3.f434401y2, strR, 0L, null, null, null, null, null, 252, null);
    }

    public final void Qb(int i16, fd fdVar) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        if (fdVar != null) {
            if (fdVar.getType() == 20124) {
                md2.k4.f304092a.P(jSONObject, fdVar);
            } else {
                jSONObject.put("source_type", 2);
            }
        }
        Ma(this, q3.L, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void Qd(int i16, String qualificatId) throws JSONException {
        kotlin.jvm.internal.o.g(qualificatId, "qualificatId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("qualificat_id", qualificatId);
        Ma(this, q3.W1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public void Ra(n4 action, String str, long j16, int i16, String str2, String str3, Long l16, String str4, String str5, String str6, String str7, String str8, String str9, long j17, int i17, String str10) {
        byte[] bytes;
        kotlin.jvm.internal.o.g(action, "action");
        if (n4.f434176i == action) {
            ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
            ex1.a.f224469l = true;
        }
        FinderLiveNoticeLogStruct finderLiveNoticeLogStruct = new FinderLiveNoticeLogStruct();
        finderLiveNoticeLogStruct.f54359d = finderLiveNoticeLogStruct.b("FinderUsrName", str == null ? "" : str, true);
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderLiveNoticeLogStruct.f54360e = finderLiveNoticeLogStruct.b("FinderSessionId", strYa, true);
        finderLiveNoticeLogStruct.f54361f = System.currentTimeMillis();
        finderLiveNoticeLogStruct.f54362g = action.f434183d;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        finderLiveNoticeLogStruct.f54363h = finderLiveNoticeLogStruct.b("EnterLiveId", fx1.b.s(j16), true);
        finderLiveNoticeLogStruct.f54364i = i16;
        finderLiveNoticeLogStruct.f54375t = finderLiveNoticeLogStruct.b("sessionBuffer", str10, true);
        finderLiveNoticeLogStruct.f54365j = finderLiveNoticeLogStruct.b("commentscene", str2 == null ? "" : str2, true);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        finderLiveNoticeLogStruct.f54366k = finderLiveNoticeLogStruct.b("contextid", strC, true);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        if (strD == null) {
            strD = "";
        }
        finderLiveNoticeLogStruct.f54367l = finderLiveNoticeLogStruct.b("ClickTabContextId", strD, true);
        finderLiveNoticeLogStruct.f54368m = finderLiveNoticeLogStruct.b("AdData", wk5.i0.t(ux1.o.f376758a.b(finderLiveNoticeLogStruct.f54359d), ",", ";", false, 4, null), true);
        String str11 = this.f434238z1;
        finderLiveNoticeLogStruct.f54369n = finderLiveNoticeLogStruct.b("Scenenote", str11 != null ? wk5.i0.r(str11, ",", ";", false) : "", true);
        if (str3 != null) {
            if (str3.length() > 0) {
                finderLiveNoticeLogStruct.f54370o = finderLiveNoticeLogStruct.b("ForcePushId", str3, true);
            }
        }
        String strE = sf2.m2.f355463f.a().e(j17, str9);
        finderLiveNoticeLogStruct.f54371p = l16 != null ? l16.longValue() : 0L;
        finderLiveNoticeLogStruct.f54372q = finderLiveNoticeLogStruct.b("NotificationId", str5 == null ? "" : str5, true);
        finderLiveNoticeLogStruct.f54373r = finderLiveNoticeLogStruct.b("ReportContent", str4 == null ? "" : str4, true);
        if (str6 != null) {
            bytes = str6.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        } else {
            bytes = null;
        }
        finderLiveNoticeLogStruct.f54376u = finderLiveNoticeLogStruct.b("Description", Base64.encodeToString(bytes, 0), true);
        finderLiveNoticeLogStruct.f54377v = finderLiveNoticeLogStruct.b("Scene", str7 != null ? wk5.i0.r(str7, ",", ";", false) : "", true);
        finderLiveNoticeLogStruct.f54379x = finderLiveNoticeLogStruct.b("NoticeID", str8, true);
        finderLiveNoticeLogStruct.f54378w = finderLiveNoticeLogStruct.b("chnlExtra", strE != null ? wk5.i0.r(strE, ",", ";", false) : null, true);
        finderLiveNoticeLogStruct.k();
        StringBuilder sb6 = new StringBuilder("report21158, finderUsrName=");
        sb6.append(finderLiveNoticeLogStruct.f54359d);
        sb6.append(", finderSessionId=");
        sb6.append(finderLiveNoticeLogStruct.f54360e);
        sb6.append(", actionTimeMs=");
        sb6.append(finderLiveNoticeLogStruct.f54361f);
        sb6.append(", actionType=");
        sb6.append(finderLiveNoticeLogStruct.f54362g);
        sb6.append(", enterLiveId=");
        sb6.append(finderLiveNoticeLogStruct.f54363h);
        sb6.append(", enterStatus=");
        sb6.append(finderLiveNoticeLogStruct.f54364i);
        sb6.append(", commentscene=");
        sb6.append(finderLiveNoticeLogStruct.f54365j);
        sb6.append(", contextid=");
        sb6.append(finderLiveNoticeLogStruct.f54366k);
        sb6.append(", adData=");
        sb6.append(finderLiveNoticeLogStruct.f54368m);
        sb6.append(", scenenote=");
        sb6.append(finderLiveNoticeLogStruct.f54369n);
        sb6.append(", scene=");
        sb6.append(finderLiveNoticeLogStruct.f54377v);
        sb6.append(", clickTabContextId=");
        sb6.append(finderLiveNoticeLogStruct.f54367l);
        sb6.append(", forcePushId=");
        String str12 = finderLiveNoticeLogStruct.f54370o;
        sb6.append(str12 != null ? str12 : "");
        sb6.append(",clickTabContextId=");
        sb6.append(finderLiveNoticeLogStruct.f54367l);
        sb6.append(",notificationId=");
        sb6.append(finderLiveNoticeLogStruct.f54372q);
        sb6.append(",reportContent=");
        sb6.append(finderLiveNoticeLogStruct.f54373r);
        sb6.append(",noticetype=");
        sb6.append(finderLiveNoticeLogStruct.f54371p);
        sb6.append(",chnlExtra=");
        sb6.append(finderLiveNoticeLogStruct.f54378w);
        sb6.append(",description=");
        sb6.append(finderLiveNoticeLogStruct.f54376u);
        sb6.append(", noticeId=");
        sb6.append(finderLiveNoticeLogStruct.f54379x);
        sb6.append(", sessionBuffer=");
        sb6.append(finderLiveNoticeLogStruct.f54375t);
        sb6.append(", ");
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", sb6.toString(), null);
    }

    public final void Rb(int i16, Integer num) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        if (num != null) {
            num.intValue();
            jSONObject.put("notice_type", num.intValue());
        }
        jSONObject.put("user_identity", k12.b.f285577e.u1().getInteger(4));
        Ma(this, q3.L, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void Rd(int i16, boolean z16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("emojinum", "1");
        jSONObject.put("is_expo_head_portrait", z16 ? "1" : "0");
        Ma(this, q3.f434353g, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        this.f434227v++;
    }

    public final void Re(s3 action) {
        kotlin.jvm.internal.o.g(action, "action");
        Ma(this, q3.f434385u, String.valueOf(action.f434506d), 0L, null, null, null, null, null, 252, null);
    }

    public final void Sa(int i16, String feedId, String liveId) throws JSONException {
        kotlin.jvm.internal.o.g(feedId, "feedId");
        kotlin.jvm.internal.o.g(liveId, "liveId");
        ((dz0.d2) ((pa) bv4.n0.c(pa.class))).getClass();
        ra raVarI0 = ((w6) bv4.n0.c(w6.class)).ke().I0("FinderLiveEntrance");
        EnterFinderLiveFromRedDotReportStruct enterFinderLiveFromRedDotReportStruct = new EnterFinderLiveFromRedDotReportStruct();
        enterFinderLiveFromRedDotReportStruct.f53330d = 1L;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        enterFinderLiveFromRedDotReportStruct.f53336j = enterFinderLiveFromRedDotReportStruct.b("ContextId", strC, true);
        enterFinderLiveFromRedDotReportStruct.f53331e = i16;
        enterFinderLiveFromRedDotReportStruct.f53332f = enterFinderLiveFromRedDotReportStruct.b("FeedID", feedId, true);
        enterFinderLiveFromRedDotReportStruct.f53333g = enterFinderLiveFromRedDotReportStruct.b("LiveID", liveId, true);
        enterFinderLiveFromRedDotReportStruct.f53334h = enterFinderLiveFromRedDotReportStruct.b("RedDotTipsID", raVarI0 != null ? raVarI0.field_tipsId : null, true);
        if (raVarI0 != null) {
            JSONObject jSONObjectG = ah0.b0.g(raVarI0.c1());
            jSONObjectG.put("object_id", ah0.v.t(raVarI0.c1().getLong(0)));
            String string = jSONObjectG.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            enterFinderLiveFromRedDotReportStruct.f53337k = enterFinderLiveFromRedDotReportStruct.b("ReportExtInfo", wk5.i0.r(string, ",", ";", false), true);
        }
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        enterFinderLiveFromRedDotReportStruct.f53335i = enterFinderLiveFromRedDotReportStruct.b("SessionID", strYa != null ? strYa : "", true);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "report " + enterFinderLiveFromRedDotReportStruct.n(), null);
        enterFinderLiveFromRedDotReportStruct.k();
    }

    public final void Ta(r3 action, int i16, String str) throws JSONException {
        kotlin.jvm.internal.o.g(action, "action");
        JSONObject jSONObject = new JSONObject();
        int iOrdinal = action.ordinal();
        if (iOrdinal == 0) {
            jSONObject.put("type", 1);
        } else if (iOrdinal == 1) {
            jSONObject.put("type", 2);
            jSONObject.put("username_type", i16);
            jSONObject.put(gl.d4.COL_USERNAME, str);
        } else if (iOrdinal == 2) {
            jSONObject.put("type", 3);
            jSONObject.put("username_type", i16);
            jSONObject.put(gl.d4.COL_USERNAME, str);
        } else if (iOrdinal == 3) {
            jSONObject.put("type", 4);
            jSONObject.put("username_type", i16);
            jSONObject.put(gl.d4.COL_USERNAME, str);
        }
        Ma(this, q3.O1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public void Te(l4 type, k4 src, boolean z16, int i16) {
        String strValueOf;
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(src, "src");
        if (md2.k4.f304092a.A1()) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("reportRedPacket, type=");
        int i17 = type.f434095d;
        sb6.append(i17);
        sb6.append(", src");
        int i18 = src.f434071d;
        sb6.append(i18);
        sb6.append(", inLive=");
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.s("HABBYGE-MALI.HellLiveVisitorReoprter", sb6.toString(), null);
        switch (type.ordinal()) {
            case 3:
                this.I1 = z16;
                if (!z16) {
                    return;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                if (!this.I1) {
                    return;
                }
                break;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i17);
        if (src == k4.f434067e) {
            strValueOf = String.valueOf(this.H1.f434071d);
        } else {
            this.H1 = src;
            strValueOf = String.valueOf(i18);
        }
        jSONObject.put(oa.b.SOURCE, strValueOf);
        if (i16 != 0) {
            jSONObject.put("ui_type", i16);
        }
        Ma(this, q3.D, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void Wc(x1 action, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(action, "action");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("focus_types", z16 ? 2 : 1);
        Ma(this, q3.B, String.valueOf(action.f434685d), 0L, jSONObject.toString(), null, null, null, null, 244, null);
    }

    public final void Wd(a4 action, o2 linkeType, int i16) {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(linkeType, "linkeType");
        int iOrdinal = action.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal == 2 || iOrdinal == 3) {
                    this.f434222s1++;
                } else {
                    ArrayList arrayList = this.f434226u1;
                    if (iOrdinal == 4) {
                        this.f434230w1 = true;
                        this.f434224t1++;
                        if (linkeType != o2.f434190e) {
                            this.f434233x1 = linkeType;
                        }
                        arrayList.add(h65.j.d(this.f434233x1, Long.valueOf(System.currentTimeMillis()), Boolean.FALSE));
                    } else if (iOrdinal == 7 || iOrdinal == 8) {
                        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "reportLinkMic, action=" + action.name() + ", gLinkMicTimeList=" + arrayList.size() + ", activeCloselinkMic=" + this.f434228v1, null);
                        this.f434230w1 = false;
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (-1 >= size) {
                                break;
                            }
                            Object obj = arrayList.get(size);
                            kotlin.jvm.internal.o.f(obj, "get(...)");
                            h65.c cVar = (h65.c) obj;
                            Object objA = cVar.a(0);
                            int iOrdinal2 = action.ordinal();
                            if (objA == (iOrdinal2 != 7 ? iOrdinal2 != 8 ? o2.f434190e : o2.f434192g : o2.f434191f)) {
                                Object objA2 = cVar.a(1);
                                kotlin.jvm.internal.o.f(objA2, "$2(...)");
                                if (((Number) objA2).longValue() > 0 && kotlin.jvm.internal.o.b(cVar.a(2), Boolean.FALSE)) {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    Object objA3 = cVar.a(1);
                                    kotlin.jvm.internal.o.f(objA3, "$2(...)");
                                    long jLongValue = (jCurrentTimeMillis - ((Number) objA3).longValue()) / 1000;
                                    if (jLongValue >= 0) {
                                        arrayList.set(size, h65.j.d(cVar.a(0), Long.valueOf(jLongValue), Boolean.TRUE));
                                        break;
                                    }
                                }
                            }
                            size--;
                        }
                        if (!this.f434228v1) {
                            return;
                        } else {
                            this.f434228v1 = false;
                        }
                    } else if (iOrdinal == 9) {
                        if (i16 != 0 || this.D1) {
                            return;
                        } else {
                            this.D1 = true;
                        }
                    }
                }
            } else if (this.f434230w1) {
                return;
            }
            Ma(this, q3.A, String.valueOf(action.f433755d), 0L, null, null, null, null, null, 252, null);
        }
    }

    public final void Xe(String str, String str2, String str3, Integer num, boolean z16, String groupId, Map map) throws JSONException {
        kotlin.jvm.internal.o.g(groupId, "groupId");
        Ia(str, str2, str3, num, z16, groupId, map);
        this.f434225u++;
    }

    public void Ye(String str, o4 type, Map actionResult) throws JSONException {
        int i16;
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(actionResult, "actionResult");
        JSONObject jSONObject = new JSONObject();
        if (!ym5.l.e(str)) {
            jSONObject.put(gl.d4.COL_USERNAME, str);
        }
        jSONObject.put("type", type.f434200d);
        try {
            for (String str2 : actionResult.keySet()) {
                jSONObject.put(str2, (String) actionResult.get(str2));
            }
        } catch (Throwable unused) {
        }
        boolean z16 = false;
        String strAa = nt0.b2.Q(str) ? aa(this.L, "is_enterprise", 1) : aa(this.L, "is_enterprise", 0);
        if (type == o4.f434198g) {
            ux1.i iVar = ux1.o.f376758a;
            ux1.o.f376763f = null;
        }
        Ma(this, q3.f434365n, jSONObject.toString(), 0L, null, null, strAa, null, null, 220, null);
        if (type != o4.f434196e) {
            if (type == o4.f434197f) {
                this.f434231x++;
                return;
            }
            return;
        }
        if (str != null) {
            i16 = 1;
            if (wk5.n0.y(str, "@chatroom", false)) {
                z16 = true;
            }
        } else {
            i16 = 1;
        }
        if (z16) {
            this.f434237z += i16;
        } else {
            this.f434234y += i16;
        }
    }

    public final void Zd(int i16, String activeId) throws JSONException {
        kotlin.jvm.internal.o.g(activeId, "activeId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("active_id", activeId);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        Ma(this, q3.f434403z1, wk5.i0.r(string, ",", ";", false), 0L, null, null, null, null, null, 252, null);
    }

    public final void Ze(String userId, int i16, String boxId) throws JSONException {
        kotlin.jvm.internal.o.g(userId, "userId");
        kotlin.jvm.internal.o.g(boxId, "boxId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("user_id", userId);
        jSONObject.put("is_group_box", i16);
        jSONObject.put("group_box_number", boxId);
        Ma(this, q3.S2, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final String aa(String str, String key, Object obj) throws JSONException {
        kotlin.jvm.internal.o.g(key, "key");
        if (str == null) {
            return "";
        }
        try {
            JSONObject jSONObject = str.length() == 0 ? new JSONObject() : new JSONObject(wk5.i0.r(str, ";", ",", false));
            jSONObject.put(key, obj);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return wk5.i0.r(string, ",", ";", false);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "append ChatFields err: " + e16.getMessage(), null);
            return str;
        }
    }

    public final void ae(q1 elementClickId, String username, long j16, String str) {
        kotlin.jvm.internal.o.g(elementClickId, "elementClickId");
        kotlin.jvm.internal.o.g(username, "username");
        HashMap map = new HashMap();
        map.put("finder_username", username);
        map.put("liveId", String.valueOf(j16));
        map.put("highlight_txt", str == null ? "" : str);
        bv4.m mVarC = bv4.n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        qa.j5(qaVar, elementClickId, map, strC == null ? "" : strC, "1002", null, null, false, 112, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "#reportLiveEndLiveDataDetailV2Click report23059, elementExposeId=" + elementClickId.f434342d + ", liveid = " + ((String) map.get("liveid")), null);
    }

    public final void cb(int i16) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("button_type", i16);
            Ma(this, q3.Y, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        } catch (Throwable unused) {
        }
    }

    public final void cf(boolean z16, int i16) {
        int i17;
        h3 h3Var;
        this.B1 = true;
        if (z16) {
            i17 = i16;
        } else {
            this.A1 = true;
            if (i16 == 0) {
                i17 = 2;
            } else {
                if (i16 != 1) {
                    com.tencent.mm.sdk.platformtools.m2.e("HABBYGE-MALI.HellLiveVisitorReoprter", "reportSwitchScreen err:screenAction=" + i16, null);
                    return;
                }
                i17 = 1;
            }
        }
        if (i17 != 1) {
            if (i17 != 2) {
                com.tencent.mm.sdk.platformtools.m2.e("HABBYGE-MALI.HellLiveVisitorReoprter", "reportSwitchScreen err:isAuto=" + z16 + ",screenAction=" + i16, null);
                return;
            }
            if (!z16) {
                this.f434215p0++;
                h3Var = h3.f433932e;
            } else if (this.A1) {
                this.A1 = false;
                return;
            } else {
                this.f434232x0++;
                h3Var = h3.f433933f;
            }
        } else if (!z16) {
            this.f434235y0++;
            h3Var = h3.f433934g;
        } else if (this.A1) {
            this.A1 = false;
            return;
        } else {
            this.f434210l1++;
            h3Var = h3.f433935h;
        }
        if (h3Var == h3.f433935h || h3Var == h3.f433934g) {
            this.Z = k3.f434064f;
        } else {
            h3 h3Var2 = h3.f433933f;
            if (h3Var == h3Var2 || h3Var == h3Var2) {
                this.Z = k3.f434063e;
            }
        }
        Ma(this, q3.f434391w, String.valueOf(h3Var.f433937d), 0L, null, null, null, null, null, 252, null);
        k3 k3Var = this.Z;
        k3 k3Var2 = k3.f434063e;
        if (k3Var == k3Var2) {
            this.Z = k3.f434064f;
        } else if (k3Var == k3.f434064f) {
            this.Z = k3Var2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map da(android.os.Bundle r6) {
        /*
            r5 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1 = 0
            if (r6 == 0) goto L15
            java.util.Set r2 = r6.keySet()     // Catch: java.lang.Exception -> L13
            if (r2 == 0) goto L15
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Exception -> L13
            goto L16
        L13:
            r6 = move-exception
            goto L33
        L15:
            r2 = r1
        L16:
            if (r2 == 0) goto L4a
        L18:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Exception -> L13
            if (r3 == 0) goto L4a
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Exception -> L13
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L13
            kotlin.jvm.internal.o.d(r3)     // Catch: java.lang.Exception -> L13
            java.lang.Object r4 = r6.get(r3)     // Catch: java.lang.Exception -> L13
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch: java.lang.Exception -> L13
            r0.put(r3, r4)     // Catch: java.lang.Exception -> L13
            goto L18
        L33:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "buildActionResult err:"
            r2.<init>(r3)
            java.lang.String r6 = r6.getMessage()
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            java.lang.String r2 = "HABBYGE-MALI.HellLiveVisitorReoprter"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r6, r1)
        L4a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: yc2.p0.da(android.os.Bundle):java.util.Map");
    }

    public final void dd(int i16, String appid, int i17) throws JSONException {
        kotlin.jvm.internal.o.g(appid, "appid");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        if (i16 == 5 || i16 == 6 || i16 == 7) {
            jSONObject.put("appid", appid);
        }
        if (i16 == 6) {
            jSONObject.put("error", i17);
        }
        Ma(this, q3.f434374q1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "reportGameRank 21084 type:" + i16 + ", appid:" + appid + ", error:" + i17, null);
    }

    public final void de(r1 elementExposeId, String username, long j16, String str) {
        kotlin.jvm.internal.o.g(elementExposeId, "elementExposeId");
        kotlin.jvm.internal.o.g(username, "username");
        HashMap map = new HashMap();
        map.put("finder_username", username);
        map.put("liveId", String.valueOf(j16));
        map.put("highlight_txt", str == null ? "" : str);
        bv4.m mVarC = bv4.n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        qa.w4(qaVar, elementExposeId, map, strC == null ? "" : strC, "1002", null, null, false, 112, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "#reportLiveEndLiveDataDetailV2Exposed report23057, elementExposeId=" + elementExposeId.f434481d + ", liveid = " + ((String) map.get("liveId")), null);
    }

    public final void df(int i16) {
        Ma(this, q3.G, String.valueOf(i16), 0L, null, null, null, null, null, 252, null);
    }

    public final void ef(int i16, int i17) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("bubble_type", i17);
        Ma(this, q3.S1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void fa(q3 q3Var, String str, long j16, String str2, String str3, String str4, String str5, String str6) throws JSONException {
        String str7;
        String str8;
        long j17;
        JSONObject jSONObject;
        String strC;
        q3 q3Var2;
        boolean z16;
        String str9;
        Resources resources;
        Configuration configuration;
        String string;
        ArrayList arrayList;
        Object next;
        tb2.e eVar;
        Integer numValueOf;
        Intent intent;
        String str10 = str == null ? "" : str;
        long jCurrentTimeMillis = j16 <= 0 ? System.currentTimeMillis() : j16;
        FinderAudienceActionLogStruct finderAudienceActionLogStruct = new FinderAudienceActionLogStruct();
        nz.r rVar = (nz.r) bv4.n0.c(nz.r.class);
        long j18 = this.f434205e;
        ((mz.m) rVar).getClass();
        finderAudienceActionLogStruct.f53643d = finderAudienceActionLogStruct.b("LiveID", fx1.b.s(j18), true);
        nz.r rVar2 = (nz.r) bv4.n0.c(nz.r.class);
        long j19 = this.f434208h;
        ((mz.m) rVar2).getClass();
        finderAudienceActionLogStruct.f53644e = finderAudienceActionLogStruct.b("FeedID", fx1.b.s(j19), true);
        finderAudienceActionLogStruct.f53645f = finderAudienceActionLogStruct.b("UserName", this.f434206f, true);
        finderAudienceActionLogStruct.f53646g = finderAudienceActionLogStruct.b("Topic", URLEncoder.encode(this.f434207g, rv.f32703b), true);
        finderAudienceActionLogStruct.E = finderAudienceActionLogStruct.b("ClickSubTabContextId", this.f434223t, true);
        String str11 = this.f434209i;
        m1 m1Var = m1.f434097d;
        if (kotlin.jvm.internal.o.b(str11, "temp_6") && kotlin.jvm.internal.o.b(((mz.o) ((nz.s) bv4.n0.c(nz.s.class))).aa(), "111")) {
            this.f434209i = "temp_7";
        }
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "FinderLiveCommentScene get " + this.f434209i + " when report21084", null);
        String str12 = this.f434209i;
        if (!(str3 == null || str3.length() == 0)) {
            str12 = str3;
        }
        String strAa = str4 == null || str4.length() == 0 ? this.L : str4;
        e6 e6VarA = q0.a();
        if (e6VarA != null) {
            if (e6VarA.f390861p) {
                strAa = aa(strAa, "enter_immerse_type", "194");
            }
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
            Context context = k0Var != null ? k0Var.getContext() : null;
            MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            if (mMActivity == null || (intent = mMActivity.getIntent()) == null) {
                str7 = "";
                numValueOf = null;
            } else {
                str7 = "";
                numValueOf = Integer.valueOf(intent.getIntExtra("ScanScene", 0));
            }
            if (numValueOf == null || numValueOf.intValue() != 0) {
                strAa = aa(strAa, "scan_code_sence", String.valueOf(numValueOf));
            }
        } else {
            str7 = "";
        }
        tb2.e eVar2 = nc.E;
        String strAa2 = aa(strAa, "is_hide_identity", Integer.valueOf((eVar2 == null || !md2.k4.f304092a.e2(eVar2, null)) ? 0 : 1));
        xd2.n nVar = nc.D;
        if (nVar == null || (arrayList = nVar.f422709e) == null) {
            str8 = str10;
            j17 = jCurrentTimeMillis;
        } else {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str8 = str10;
                    j17 = jCurrentTimeMillis;
                    next = null;
                    break;
                }
                next = it.next();
                Iterator it5 = it;
                str8 = str10;
                j17 = jCurrentTimeMillis;
                if (((xd2.m) next).f422690d.f64540e == this.f434205e) {
                    break;
                }
                it = it5;
                str10 = str8;
                jCurrentTimeMillis = j17;
            }
            xd2.m mVar = (xd2.m) next;
            if (mVar != null && (eVar = mVar.f422691e) != null) {
                strAa2 = aa(strAa2, "is_trailer", Integer.valueOf(((c6) eVar.a(c6.class)).f443648i ? 1 : 0));
            }
        }
        try {
            jSONObject = new JSONObject(wk5.i0.r(strAa2, ";", ",", false));
        } catch (Throwable unused) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectFa = Fa(this.K, jSONObject);
        finderAudienceActionLogStruct.f53647h = finderAudienceActionLogStruct.b("CommentScene", str12, true);
        finderAudienceActionLogStruct.f53648i = this.f434212n;
        if (str6.length() == 0) {
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            strC = fx1.b.c();
            if (strC == null) {
                strC = str7;
            }
        } else {
            strC = str6;
        }
        finderAudienceActionLogStruct.f53649j = finderAudienceActionLogStruct.b("ContextId", strC, true);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        if (strD == null) {
            strD = str7;
        }
        finderAudienceActionLogStruct.f53650k = finderAudienceActionLogStruct.b("ClickTabContextId", strD, true);
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = str7;
        }
        finderAudienceActionLogStruct.f53651l = finderAudienceActionLogStruct.b("SessionID", strYa, true);
        finderAudienceActionLogStruct.D = finderAudienceActionLogStruct.b("chnl_extra", (jSONObjectFa == null || (string = jSONObjectFa.toString()) == null) ? str7 : wk5.i0.r(string, ",", ";", false), true);
        com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = nc.f334687d;
        Context context2 = k0Var2 != null ? k0Var2.getContext() : null;
        finderAudienceActionLogStruct.f53663x = context2 != null && (resources = context2.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2 ? 2L : 1L;
        finderAudienceActionLogStruct.f53652m = finderAudienceActionLogStruct.b("SessionBuffer", sa(this.f434208h, str12), true);
        tb2.e eVar3 = tb2.e.f363001m;
        boolean z17 = eVar3 != null ? ((c6) eVar3.a(c6.class)).f443648i : false;
        tb2.e eVar4 = tb2.e.f363001m;
        finderAudienceActionLogStruct.f53653n = ((z17 && (eVar4 != null ? ((c6) eVar4.a(c6.class)).A3() : false)) ? m3.f434130g : z17 ? m3.f434129f : m3.f434128e).f434132d;
        finderAudienceActionLogStruct.f53654o = ma(this.f434205e);
        q3 q3Var3 = q3.f434349e;
        if (q3Var == q3Var3 || q3Var == q3.Q2) {
            com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "LiveKeyReport1# report21084 action:" + q3Var + ", enterSessionId:" + finderAudienceActionLogStruct.f53654o, null);
        }
        long j26 = j17 - this.f434204d;
        if (j26 <= 0) {
            j26 = 0;
        }
        finderAudienceActionLogStruct.f53655p = j26;
        long j27 = this.P;
        long j28 = this.Q;
        if (this.R) {
            q3Var2 = q3Var3;
            long j29 = this.N;
            if (j29 > 0) {
                long j36 = j17 - j29;
                j28 += j36 > 0 ? j36 : 0L;
            }
        } else {
            q3Var2 = q3Var3;
            long j37 = this.M;
            if (j37 > 0) {
                long j38 = j17 - j37;
                j27 += j38 > 0 ? j38 : 0L;
            }
        }
        finderAudienceActionLogStruct.f53657r = j28;
        finderAudienceActionLogStruct.f53656q = j27;
        finderAudienceActionLogStruct.f53658s = this.X.f434499d;
        finderAudienceActionLogStruct.f53659t = j17;
        finderAudienceActionLogStruct.f53660u = q3Var.f434405d;
        finderAudienceActionLogStruct.f53661v = finderAudienceActionLogStruct.b("ActionResult", wk5.i0.r(str8, ",", ";", false), true);
        ((h0) bv4.n0.c(h0.class)).getClass();
        finderAudienceActionLogStruct.f53662w = h0.f433913i.e(finderAudienceActionLogStruct.f53647h, this.f434211m);
        finderAudienceActionLogStruct.f53663x = this.Z.f434066d;
        finderAudienceActionLogStruct.f53664y = finderAudienceActionLogStruct.b("AdData", wk5.i0.t(ux1.o.f376758a.b(this.f434206f), ",", ";", false, 4, null), true);
        String str13 = this.f434238z1;
        finderAudienceActionLogStruct.f53665z = finderAudienceActionLogStruct.b("Scenenote", str13 != null ? wk5.i0.r(str13, ",", ";", false) : str7, true);
        finderAudienceActionLogStruct.A = k12.b.f285577e.u1().getInteger(4);
        if (str5 == null) {
            tb2.e eVar5 = tb2.e.f363001m;
            if (eVar5 == null || (str9 = ((zd2.v0) eVar5.a(zd2.v0.class)).E3) == null) {
                str9 = str7;
            }
            z16 = true;
            finderAudienceActionLogStruct.B = finderAudienceActionLogStruct.b("request_id", str9, true);
        } else {
            z16 = true;
            finderAudienceActionLogStruct.B = finderAudienceActionLogStruct.b("request_id", str5, true);
        }
        String str14 = str7;
        finderAudienceActionLogStruct.G = finderAudienceActionLogStruct.b("CouponId", str14, z16);
        if (str2 != null) {
            finderAudienceActionLogStruct.F = finderAudienceActionLogStruct.b("ActionStyle", wk5.i0.r(str2, ",", ";", false), z16);
        }
        finderAudienceActionLogStruct.H = finderAudienceActionLogStruct.b("switch_extra", ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Md(), z16);
        tb2.e eVar6 = tb2.e.f363001m;
        finderAudienceActionLogStruct.I = eVar6 != null && ((zd2.d) eVar6.a(zd2.d.class)).A3() == z16 ? 1L : 2L;
        finderAudienceActionLogStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "report21084, liveId=" + finderAudienceActionLogStruct.f53643d + ", feedId=" + finderAudienceActionLogStruct.f53644e + ", username=" + finderAudienceActionLogStruct.f53645f + ", topic=" + finderAudienceActionLogStruct.f53646g + ", commentScene=" + finderAudienceActionLogStruct.f53647h + ", isPrivate=" + finderAudienceActionLogStruct.f53648i + ", contextId=" + finderAudienceActionLogStruct.f53649j + ", clickTabContextId=" + finderAudienceActionLogStruct.f53650k + ", sessionId=" + finderAudienceActionLogStruct.f53651l + ", sessionBuffer=" + finderAudienceActionLogStruct.f53652m + ", shopPermit=" + finderAudienceActionLogStruct.f53653n + ", enterSessionId=" + finderAudienceActionLogStruct.f53654o + ", liveTime=" + finderAudienceActionLogStruct.f53655p + ", floatDuration=" + finderAudienceActionLogStruct.f53657r + ", fullDuration=" + finderAudienceActionLogStruct.f53656q + ", enterStatus=" + finderAudienceActionLogStruct.f53658s + ", actionTS=" + finderAudienceActionLogStruct.f53659t + ", action=" + finderAudienceActionLogStruct.f53660u + ", enterIconType=" + finderAudienceActionLogStruct.f53662w + ", pageType=" + finderAudienceActionLogStruct.f53663x + ", adData=" + finderAudienceActionLogStruct.f53664y + ", scenenote=" + finderAudienceActionLogStruct.f53665z + ", identityType=" + finderAudienceActionLogStruct.A + ", request_id=" + finderAudienceActionLogStruct.B + ", actionStyle=" + finderAudienceActionLogStruct.F + ", actionResult=" + finderAudienceActionLogStruct.f53661v + ", couponId=" + finderAudienceActionLogStruct.G + ", chnlExtra=" + finderAudienceActionLogStruct.D, null);
        if (q3Var == q3Var2) {
            oh5.l[] lVarArr = new oh5.l[12];
            String str15 = finderAudienceActionLogStruct.f53643d;
            if (str15 == null) {
                str15 = str14;
            }
            lVarArr[0] = new oh5.l("live_id", str15);
            String str16 = finderAudienceActionLogStruct.f53644e;
            if (str16 == null) {
                str16 = str14;
            }
            lVarArr[1] = new oh5.l("feed_id", str16);
            String str17 = finderAudienceActionLogStruct.f53645f;
            if (str17 == null) {
                str17 = str14;
            }
            lVarArr[2] = new oh5.l("finder_username", str17);
            String str18 = finderAudienceActionLogStruct.f53647h;
            if (str18 == null) {
                str18 = str14;
            }
            lVarArr[3] = new oh5.l("comment_scene", str18);
            String str19 = finderAudienceActionLogStruct.f53649j;
            if (str19 == null) {
                str19 = str14;
            }
            lVarArr[4] = new oh5.l("finder_context_id", str19);
            String str20 = finderAudienceActionLogStruct.f53650k;
            if (str20 == null) {
                str20 = str14;
            }
            lVarArr[5] = new oh5.l("finder_tab_context_id", str20);
            String str21 = finderAudienceActionLogStruct.f53651l;
            if (str21 == null) {
                str21 = str14;
            }
            lVarArr[6] = new oh5.l("behaviour_session_id", str21);
            String str22 = finderAudienceActionLogStruct.f53652m;
            lVarArr[7] = new oh5.l("session_buffer", str22 == null ? str14 : str22);
            lVarArr[8] = new oh5.l("enter_session_id", Long.valueOf(finderAudienceActionLogStruct.f53654o));
            lVarArr[9] = new oh5.l("live_state", Long.valueOf(finderAudienceActionLogStruct.f53658s));
            lVarArr[10] = new oh5.l("live_enter_icon_type", Long.valueOf(finderAudienceActionLogStruct.f53662w));
            lVarArr[11] = new oh5.l("role_type", Long.valueOf(finderAudienceActionLogStruct.A));
            this.f434219r = ph5.c1.k(lVarArr);
        }
    }

    public final FinderLiveCdnUserEnterLiveTimeCostStruct ga(long j16) {
        HashMap map = this.K1;
        FinderLiveCdnUserEnterLiveTimeCostStruct finderLiveCdnUserEnterLiveTimeCostStruct = (FinderLiveCdnUserEnterLiveTimeCostStruct) map.get(Long.valueOf(j16));
        if (finderLiveCdnUserEnterLiveTimeCostStruct != null) {
            return finderLiveCdnUserEnterLiveTimeCostStruct;
        }
        FinderLiveCdnUserEnterLiveTimeCostStruct finderLiveCdnUserEnterLiveTimeCostStruct2 = new FinderLiveCdnUserEnterLiveTimeCostStruct();
        finderLiveCdnUserEnterLiveTimeCostStruct2.f54262e = j16;
        map.put(Long.valueOf(j16), finderLiveCdnUserEnterLiveTimeCostStruct2);
        return finderLiveCdnUserEnterLiveTimeCostStruct2;
    }

    public final void gc(u3 action, List itemList, String tlsMessage) throws JSONException {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(itemList, "itemList");
        kotlin.jvm.internal.o.g(tlsMessage, "tlsMessage");
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder();
        StringBuilder sb8 = new StringBuilder();
        StringBuilder sb9 = new StringBuilder();
        StringBuilder sb10 = new StringBuilder();
        StringBuilder sb11 = new StringBuilder();
        Iterator it = itemList.iterator();
        while (it.hasNext()) {
            qd2.k0 k0Var = (qd2.k0) it.next();
            String str = k0Var.f335600x;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            sb6.append(str);
            sb6.append(";");
            sb7.append(k0Var.f335598v.getInteger(3));
            sb7.append(";");
            String str3 = k0Var.f335602z;
            if (str3 == null) {
                str3 = "";
            }
            sb8.append(str3);
            sb8.append(";");
            String str4 = k0Var.F;
            if (str4 != null) {
                str2 = str4;
            }
            sb9.append(str2);
            sb9.append(";");
            sb10.append(k0Var.f335601y);
            sb10.append(";");
            sb11.append(k0Var.f335598v.getInteger(21));
            sb11.append(";");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("couponid", wk5.n0.V(sb6, ";").toString());
        jSONObject.put("style", wk5.n0.V(sb7, ";").toString());
        jSONObject.put("discount", wk5.n0.V(sb8, ";").toString());
        jSONObject.put("condi", wk5.n0.V(sb9, ";").toString());
        jSONObject.put("c_type", wk5.n0.V(sb10, ";").toString());
        jSONObject.put("click_button_action", wk5.n0.V(sb11, ";").toString());
        jSONObject.put("tls_message", tlsMessage);
        Zb(this, action, null, "", null, null, null, 0, 0L, jSONObject, null, null, null, false, null, 16120, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "reportCommerceCouponAction json:" + jSONObject, null);
    }

    public final void ge(q1 elementClickId, String username, long j16, HashMap map) {
        kotlin.jvm.internal.o.g(elementClickId, "elementClickId");
        kotlin.jvm.internal.o.g(username, "username");
        if (map == null) {
            map = new HashMap();
        }
        map.put("finder_username", username);
        map.put("liveId", String.valueOf(j16));
        bv4.m mVarC = bv4.n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        qa.j5(qaVar, elementClickId, map, strC, "1002", null, null, false, 112, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "#reportLiveEndMilestoneCardItemClick report23059, elementClickId=" + elementClickId.f434342d + ", liveid = " + ((String) map.get("liveId")), null);
    }

    public final void gf(String actionResult) {
        kotlin.jvm.internal.o.g(actionResult, "actionResult");
        Ma(this, q3.f434395x0, actionResult, 0L, null, null, null, null, null, 252, null);
    }

    public final void ic(u3 action, JSONObject jSONObject, JSONObject jSONObject2, String str) throws JSONException {
        kotlin.jvm.internal.o.g(action, "action");
        if (jSONObject != null) {
            jSONObject.put("commerceAction", action.f434632d);
        }
        Ma(this, q3.f434379s, jSONObject != null ? jSONObject.toString() : null, 0L, jSONObject2 != null ? jSONObject2.toString() : null, null, null, str, null, 180, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "fxxkshopreport reportCommerceReplayAction, requestId:" + str + ", actionResult:" + jSONObject, null);
    }

    public final void je(r1 elementExposeId, String username, long j16, HashMap map) {
        kotlin.jvm.internal.o.g(elementExposeId, "elementExposeId");
        kotlin.jvm.internal.o.g(username, "username");
        if (map == null) {
            map = new HashMap();
        }
        map.put("finder_username", username);
        map.put("liveId", String.valueOf(j16));
        bv4.m mVarC = bv4.n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        qa.w4(qaVar, elementExposeId, map, strC, "1002", null, null, false, 112, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "#reportLiveEndMilestoneCardItemExposed report23057, elementExposeId=" + elementExposeId.f434481d + ", liveid = " + ((String) map.get("liveId")), null);
    }

    public final void ke(String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        HashMap map = new HashMap();
        map.put("page_id", "1002");
        map.put(gl.d4.COL_USERNAME, userName);
        bv4.m mVarC = bv4.n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, q1.E1, map, null, null, null, null, false, 124, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "report23059, page_id = " + ((String) map.get("page_id")) + ", username = " + ((String) map.get(gl.d4.COL_USERNAME)), null);
    }

    public final void lb(int i16, int i17, int i18) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("model_type", i16);
            jSONObject.put("click_type", i17);
            jSONObject.put("card_index", i18);
            Ma(this, q3.Z, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        } catch (Throwable unused) {
        }
    }

    public final void lc(String str, n1 source) throws JSONException {
        kotlin.jvm.internal.o.g(source, "source");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(gl.d4.COL_USERNAME, str == null ? "" : str);
        jSONObject.put(oa.b.SOURCE, source.f434155d);
        Ma(this, q3.f434355h, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        this.E++;
    }

    public final void ld(int i16, int i17, String str, String str2) throws JSONException {
        q3 q3Var = q3.E;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        if (i17 > 0) {
            jSONObject.put("money", i17);
        }
        boolean z16 = false;
        if (str != null) {
            if (str.length() > 0) {
                z16 = true;
            }
        }
        if (z16) {
            jSONObject.put("errmsg", str);
        }
        Ma(this, q3Var, jSONObject.toString(), 0L, null, null, str2, null, null, 220, null);
    }

    public final void le(String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        HashMap map = new HashMap();
        map.put("page_id", "1002");
        map.put(gl.d4.COL_USERNAME, userName);
        bv4.m mVarC = bv4.n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.w4((qa) mVarC, r1.f434476y1, map, null, null, null, null, false, 124, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "report23057, page_id = " + ((String) map.get("page_id")) + ", username = " + ((String) map.get(gl.d4.COL_USERNAME)), null);
    }

    public final long ma(long j16) {
        ConcurrentHashMap concurrentHashMap = this.f434217q;
        Long l16 = (Long) concurrentHashMap.get(Long.valueOf(j16));
        if (l16 != null) {
            return l16.longValue();
        }
        long jC = kc.c();
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "LiveKeyReport1# getEnterSessionId not exist, add new, liveId:" + ah0.v.t(j16) + ", enterSessionId:" + jC, null);
        concurrentHashMap.put(Long.valueOf(j16), Long.valueOf(jC));
        return jC;
    }

    public final void mc(int i16, int i17, int i18, String productId) throws JSONException {
        String string;
        kotlin.jvm.internal.o.g(productId, "productId");
        JSONObject jSONObject = new JSONObject();
        if (i17 > 0) {
            jSONObject.put("type", i17);
        }
        jSONObject.put("barrage_type", i18);
        if (productId.length() > 0) {
            jSONObject.put("gift_id", productId);
        }
        if (i16 > 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(i16);
            sb6.append(';');
            sb6.append(jSONObject);
            string = sb6.toString();
        } else {
            string = jSONObject.toString();
            kotlin.jvm.internal.o.d(string);
        }
        Ma(this, q3.L1, string, 0L, null, null, null, null, null, 252, null);
    }

    public final void mf(String pagId, String pgUdfKv) {
        kotlin.jvm.internal.o.g(pagId, "pagId");
        kotlin.jvm.internal.o.g(pgUdfKv, "pgUdfKv");
        FinderBroadcastPageInStruct finderBroadcastPageInStruct = new FinderBroadcastPageInStruct();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        finderBroadcastPageInStruct.q(strC);
        finderBroadcastPageInStruct.r(pagId);
        finderBroadcastPageInStruct.s(wk5.i0.r(pgUdfKv, ",", ";", false));
        finderBroadcastPageInStruct.p(pagId);
        finderBroadcastPageInStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "report22946, contextid = " + finderBroadcastPageInStruct.f53714i + ", page_id = " + finderBroadcastPageInStruct.f53710e + ", commentScene = " + finderBroadcastPageInStruct.f53719n + ", struct.pg_udf_kv = " + finderBroadcastPageInStruct.f53717l, null);
    }

    public final void ob(int i16, List list, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(oa.b.METHOD, i16);
            JSONArray jSONArray = new JSONArray();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
            }
            jSONObject.put("user_list", jSONArray);
            if (str == null || str.length() == 0) {
                jSONObject.put("is_group_box", "0");
            } else {
                jSONObject.put("is_group_box", "1");
                jSONObject.put("group_box_number", str);
            }
            Ma(this, q3.R2, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        } catch (Throwable unused) {
        }
    }

    public final void pe() {
        HashMap map = new HashMap();
        map.put("page_id", "1002");
        bv4.m mVarC = bv4.n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.w4((qa) mVarC, r1.A1, map, null, null, null, null, false, 124, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "#reportLiveEndRecommendLiveMoreExposed report23057, page_id = " + ((String) map.get("page_id")) + '}', null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void qc(java.lang.String r6, long r7) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.String r0 = "hashCode"
            kotlin.jvm.internal.o.g(r6, r0)
            wd2.e6 r0 = yc2.q0.a()
            r1 = 0
            if (r0 == 0) goto L12
            boolean r0 = r0.f390861p
            r2 = 1
            if (r0 != r2) goto L12
            goto L13
        L12:
            r2 = r1
        L13:
            com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastPageInStruct r0 = new com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastPageInStruct
            r0.<init>()
            java.lang.Class<nz.r> r3 = nz.r.class
            bv4.m r3 = bv4.n0.c(r3)
            nz.r r3 = (nz.r) r3
            mz.m r3 = (mz.m) r3
            r3.getClass()
            java.lang.String r3 = fx1.b.c()
            java.lang.String r4 = ""
            if (r3 != 0) goto L2e
            r3 = r4
        L2e:
            r0.q(r3)
            java.lang.String r3 = "1002"
            r0.r(r3)
            if (r2 == 0) goto L3b
            java.lang.String r4 = "194"
            goto L4e
        L3b:
            java.lang.Class<nz.q> r3 = nz.q.class
            bv4.m r3 = bv4.n0.c(r3)
            nz.q r3 = (nz.q) r3
            mz.m r3 = (mz.m) r3
            r3.getClass()
            java.lang.String r3 = ex1.a.f224471n
            if (r3 != 0) goto L4d
            goto L4e
        L4d:
            r4 = r3
        L4e:
            r0.p(r4)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r4 = "is_scan"
            r3.put(r4, r2)
            java.lang.String r7 = ah0.v.t(r7)
            java.lang.String r8 = "liveid"
            r3.put(r8, r7)
            java.lang.String r7 = r3.toString()
            java.lang.String r8 = "toString(...)"
            kotlin.jvm.internal.o.f(r7, r8)
            java.lang.String r8 = ","
            java.lang.String r2 = ";"
            java.lang.String r7 = wk5.i0.r(r7, r8, r2, r1)
            r0.s(r7)
            yc2.z0 r7 = yc2.z0.f434729a
            yc2.y0 r8 = new yc2.y0
            r8.<init>(r6, r0)
            r7.b(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yc2.p0.qc(java.lang.String, long):void");
    }

    public final void rd(String actionResult) {
        kotlin.jvm.internal.o.g(actionResult, "actionResult");
        Ma(this, q3.E, actionResult, 0L, null, null, null, null, null, 252, null);
    }

    public final void rf(String pagId, String pgUdfKv) {
        kotlin.jvm.internal.o.g(pagId, "pagId");
        kotlin.jvm.internal.o.g(pgUdfKv, "pgUdfKv");
        FinderBroadcastPageOutStruct finderBroadcastPageOutStruct = new FinderBroadcastPageOutStruct();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        finderBroadcastPageOutStruct.q(strC);
        finderBroadcastPageOutStruct.r(pagId);
        finderBroadcastPageOutStruct.s(wk5.i0.r(pgUdfKv, ",", ";", false));
        finderBroadcastPageOutStruct.p(pagId);
        finderBroadcastPageOutStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "report22946, contextid = " + finderBroadcastPageOutStruct.f53726i + ", page_id = " + finderBroadcastPageOutStruct.f53722e + ", commentScene = " + finderBroadcastPageOutStruct.f53730m + ", struct.pg_udf_kv = " + finderBroadcastPageOutStruct.f53729l, null);
    }

    public final String sa(long j16, String mScene) {
        String strBa;
        kotlin.jvm.internal.o.g(mScene, "mScene");
        if (x8.K0(mScene) || wk5.n0.y(mScene, "temp", false)) {
            strBa = "";
        } else {
            strBa = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Ba(j16, Integer.parseInt(mScene));
        }
        if (x8.K0(strBa)) {
            strBa = this.f434221s;
            StringBuilder sb6 = new StringBuilder("getSessionBuf error ");
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            sb6.append(fx1.b.s(j16));
            sb6.append(" feedId:");
            nz.r rVar = (nz.r) bv4.n0.c(nz.r.class);
            long j17 = this.f434208h;
            ((mz.m) rVar).getClass();
            sb6.append(fx1.b.s(j17));
            sb6.append(" mScene:");
            sb6.append(mScene);
            sb6.append(" result");
            sb6.append(strBa.length());
            com.tencent.mm.sdk.platformtools.m2.s("HABBYGE-MALI.HellLiveVisitorReoprter", sb6.toString(), null);
        }
        return wk5.i0.r(strBa, ",", ";", false);
    }

    public final void sb(boolean z16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("jump_type", z16 ? "mmbiz_profile" : "findervideo_profile");
        Ma(this, q3.T, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void se(q1 elementId, String finderUsrName, String liveId, String lotteryId, int i16) {
        kotlin.jvm.internal.o.g(elementId, "elementId");
        kotlin.jvm.internal.o.g(finderUsrName, "finderUsrName");
        kotlin.jvm.internal.o.g(liveId, "liveId");
        kotlin.jvm.internal.o.g(lotteryId, "lotteryId");
        HashMap map = new HashMap();
        map.put("finder_username", finderUsrName);
        map.put("liveId", liveId);
        map.put("lottery_id", lotteryId);
        map.put("source_type", String.valueOf(i16));
        bv4.m mVarC = bv4.n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, elementId, map, null, null, null, null, false, 124, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "report23059, LotteryPrivateClicked reportMap = " + map, null);
    }

    public final void vb(JSONObject json) {
        kotlin.jvm.internal.o.g(json, "json");
        String string = json.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        Ma(this, q3.f434380s1, wk5.i0.r(string, ",", ";", false), 0L, null, null, null, null, null, 252, null);
    }

    public final void we(r1 elementId, String finderUsrName, String liveId, String lotteryId, int i16) {
        kotlin.jvm.internal.o.g(elementId, "elementId");
        kotlin.jvm.internal.o.g(finderUsrName, "finderUsrName");
        kotlin.jvm.internal.o.g(liveId, "liveId");
        kotlin.jvm.internal.o.g(lotteryId, "lotteryId");
        HashMap map = new HashMap();
        map.put("finder_username", finderUsrName);
        map.put("liveId", liveId);
        map.put("lottery_id", lotteryId);
        map.put("source_type", String.valueOf(i16));
        bv4.m mVarC = bv4.n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.w4((qa) mVarC, elementId, map, null, null, null, null, false, 124, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "report23057, LotteryPrivateExposed reportMap = " + map, null);
    }

    public final void xd(a2 type, com.tencent.mm.protobuf.g gVar, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(type, "type");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", type.f433733d);
        String strI = gVar != null ? gVar.i() : null;
        if (strI == null) {
            strI = "";
        }
        jSONObject.put("extra_info", strI);
        if (i16 != 0) {
            jSONObject.put("ui_type", i16);
        }
        Ma(this, q3.U, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void xf(int i16, int i17, int i18, String audienceFinderUsername) {
        int i19;
        kotlin.jvm.internal.o.g(audienceFinderUsername, "audienceFinderUsername");
        lf0.g gVar = new lf0.g();
        int i26 = 3;
        boolean z16 = false;
        if (i18 == 0 || i18 == 1) {
            g2[] g2VarArr = g2.f433898d;
            i19 = 3;
        } else if (i18 == 2) {
            g2[] g2VarArr2 = g2.f433898d;
            i19 = 2;
        } else if (i18 != 3) {
            i19 = 0;
        } else {
            g2[] g2VarArr3 = g2.f433898d;
            i19 = 1;
        }
        if (i17 == 1) {
            f2[] f2VarArr = f2.f433862d;
            i26 = 1;
        } else if (i17 == 2) {
            f2[] f2VarArr2 = f2.f433862d;
            i26 = 2;
        } else if (i17 != 3) {
            i26 = 0;
        } else {
            f2[] f2VarArr3 = f2.f433862d;
        }
        gVar.s("result", Integer.valueOf(i16));
        gVar.s("type", Integer.valueOf(i19));
        gVar.s(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(i26));
        if (!(audienceFinderUsername.length() == 0)) {
            gVar.s("audience_finder_username", audienceFinderUsername);
            nc ncVar = nc.f334681a;
            ei0.v0 v0Var = nc.f334685c;
            if (v0Var != null && v0Var.V()) {
                z16 = true;
            }
            gVar.s("operate_role", Integer.valueOf(z16 ? 2 : 1));
            zd2.v0 v0Var2 = (zd2.v0) ncVar.i(zd2.v0.class);
            gVar.s("to_operate_role", Integer.valueOf(kotlin.jvm.internal.o.b(v0Var2 != null ? v0Var2.f444185n : null, audienceFinderUsername) ? 1 : 2));
        }
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        Ma(this, q3.N, string, 0L, null, null, null, null, null, 252, null);
    }

    public final void ya(long j16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "#markHasMicInfo " + j16, null);
        FinderLiveCdnUserEnterLiveTimeCostStruct finderLiveCdnUserEnterLiveTimeCostStructGa = ga(j16);
        finderLiveCdnUserEnterLiveTimeCostStructGa.f54262e = j16;
        finderLiveCdnUserEnterLiveTimeCostStructGa.f54268k = i16;
    }

    public final void yc(y3 type, Boolean bool, pe0 fromScene) throws JSONException {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(fromScene, "fromScene");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", type.f434720d);
        if (bool != null) {
            jSONObject.put("ispaid", !bool.booleanValue() ? 1 : 0);
        }
        jSONObject.put("isgift", fromScene != pe0.f107837g ? 0 : 1);
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, fromScene.f107842d);
        Ma(this, q3.Q, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void zf(t3 value) {
        kotlin.jvm.internal.o.g(value, "value");
        if (value == t3.f434550e || this.C1 != t3.f434553h) {
            com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "setquitLiveType " + value, null);
            this.C1 = value;
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "setquitLiveType " + value + ", but CloseTypeKickedOut", null);
    }
}
