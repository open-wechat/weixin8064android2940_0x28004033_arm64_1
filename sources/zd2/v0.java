package zd2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.app.MMCrashReportContents;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import com.tencent.trtc.TRTCCloudDef;
import dz0.ra;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.regex.Pattern;
import qb2.fd;
import qb2.nc;
import qb2.vc;
import wq4.a71;
import wq4.a72;
import wq4.ay1;
import wq4.ay2;
import wq4.az2;
import wq4.cr1;
import wq4.cs1;
import wq4.cz3;
import wq4.dk1;
import wq4.du0;
import wq4.gc1;
import wq4.gk1;
import wq4.hk1;
import wq4.hu1;
import wq4.hx3;
import wq4.ih1;
import wq4.ik1;
import wq4.iz3;
import wq4.ji1;
import wq4.jp1;
import wq4.jy2;
import wq4.k00;
import wq4.k91;
import wq4.kp1;
import wq4.ku1;
import wq4.ku2;
import wq4.ky2;
import wq4.l35;
import wq4.n62;
import wq4.na4;
import wq4.nv1;
import wq4.oj1;
import wq4.ok1;
import wq4.or0;
import wq4.os0;
import wq4.ox2;
import wq4.oz5;
import wq4.pa1;
import wq4.ps;
import wq4.qs3;
import wq4.qx2;
import wq4.rv1;
import wq4.rz3;
import wq4.sg1;
import wq4.tf1;
import wq4.th1;
import wq4.tx2;
import wq4.ua;
import wq4.ux1;
import wq4.x61;
import wq4.xz3;
import wq4.y61;
import wq4.z61;
import wq4.zx2;
import x52.nl;

/* loaded from: classes3.dex */
public final class v0 extends e {

    /* renamed from: j6 */
    public static final p0 f444116j6 = new p0(null);
    public final boolean A;
    public final LiveMutableData A1;
    public final androidx.lifecycle.j0 A2;
    public boolean A3;
    public Bitmap A4;
    public boolean A5;
    public boolean B;
    public volatile long B1;
    public boolean B2;
    public int B3;
    public b32.s1 B4;
    public boolean B5;
    public boolean C;
    public boolean C1;
    public ok1 C2;
    public boolean C3;
    public boolean C4;
    public int C5;
    public boolean D;
    public boolean D1;
    public boolean D2;
    public boolean D3;
    public LinkedList D4;
    public final LiveMutableData D5;
    public boolean E;
    public boolean E1;
    public boolean E2;
    public String E3;
    public Point E4;
    public kp1 E5;
    public boolean F;
    public boolean F1;
    public boolean F2;
    public final rj.l F3;
    public boolean F4;
    public boolean F5;
    public boolean G;
    public int G1;
    public dk1 G2;
    public final List G3;
    public boolean G4;
    public final HashMap G5;
    public boolean H;
    public long H1;
    public final LiveMutableData H2;
    public final List H3;
    public final kotlinx.coroutines.flow.i2 H4;
    public boolean H5;
    public boolean I;
    public int I1;
    public gc1 I2;
    public k91 I3;
    public boolean I4;
    public boolean I5;

    /* renamed from: J */
    public boolean f444117J;
    public int J1;
    public long J2;
    public int J3;
    public long J4;
    public FinderJumpInfo J5;
    public boolean K;
    public int K1;
    public long K2;
    public LinkedList K3;
    public int K4;
    public pa1 K5;
    public boolean L;
    public String L1;
    public boolean L2;
    public long L3;
    public int L4;
    public boolean L5;
    public oz5 M;
    public String M1;
    public FinderJumpInfo M2;
    public String M3;
    public cr1 M4;
    public cz3 M5;
    public LinkedList N;
    public boolean N1;
    public boolean N2;
    public Integer N3;
    public String N4;
    public Integer N5;
    public fd O1;
    public boolean O2;
    public boolean O3;
    public boolean O4;
    public n62 O5;
    public boolean P;
    public final kotlinx.coroutines.flow.i2 P1;
    public boolean P2;
    public String P3;
    public boolean P4;
    public boolean P5;
    public boolean Q;
    public long Q1;
    public ua Q2;
    public boolean Q3;
    public String Q4;
    public boolean Q5;
    public final kotlinx.coroutines.flow.i2 R;
    public final ConcurrentHashMap R1;
    public String R2;
    public a72 R3;
    public int R4;
    public final androidx.lifecycle.j0 R5;
    public boolean S;
    public final ConcurrentHashMap S1;
    public String S2;
    public cs1 S3;
    public boolean S4;
    public hk1 S5;
    public boolean T;
    public boolean T1;
    public String T2;
    public final LiveMutableData T3;
    public boolean T4;
    public FinderJumpInfo T5;
    public ux1 U;
    public os0 U1;
    public final LinkedList U2;
    public xd2.y U3;
    public String U4;
    public ik1 U5;
    public boolean V;
    public int V1;
    public final ArrayList V2;
    public final List V3;
    public rv1 V4;
    public az2 V5;
    public FinderJumpInfo W;
    public int W1;
    public FinderJumpInfo W2;
    public final List W3;
    public rv1 W4;
    public final androidx.lifecycle.j0 W5;
    public FinderJumpInfo X;
    public int X1;
    public final ConcurrentLinkedQueue X2;
    public int X3;
    public FinderJumpInfo X4;
    public String X5;
    public FinderJumpInfo Y;
    public int Y1;
    public boolean Y2;
    public final List Y3;
    public x61 Y4;
    public long Y5;
    public int Z;
    public int Z1;
    public boolean Z2;
    public ArrayList Z3;
    public final LinkedList Z4;
    public long Z5;

    /* renamed from: a2 */
    public final kotlinx.coroutines.flow.i2 f444118a2;

    /* renamed from: a3 */
    public ay2 f444119a3;

    /* renamed from: a4 */
    public final ConcurrentHashMap f444120a4;

    /* renamed from: a5 */
    public final LinkedList f444121a5;

    /* renamed from: a6 */
    public long f444122a6;

    /* renamed from: b2 */
    public boolean f444123b2;

    /* renamed from: b3 */
    public boolean f444124b3;

    /* renamed from: b4 */
    public final ConcurrentHashMap f444125b4;

    /* renamed from: b5 */
    public String f444126b5;

    /* renamed from: b6 */
    public long f444127b6;

    /* renamed from: c2 */
    public boolean f444128c2;

    /* renamed from: c3 */
    public androidx.lifecycle.j0 f444129c3;

    /* renamed from: c4 */
    public sg1 f444130c4;

    /* renamed from: c5 */
    public final HashMap f444131c5;

    /* renamed from: c6 */
    public nv1 f444132c6;

    /* renamed from: d2 */
    public Boolean f444133d2;

    /* renamed from: d3 */
    public androidx.lifecycle.j0 f444134d3;

    /* renamed from: d4 */
    public final PriorityBlockingQueue f444135d4;

    /* renamed from: d5 */
    public String f444136d5;

    /* renamed from: d6 */
    public String f444137d6;

    /* renamed from: e2 */
    public xd2.i f444138e2;

    /* renamed from: e3 */
    public int f444139e3;

    /* renamed from: e4 */
    public final ConcurrentHashMap f444140e4;

    /* renamed from: e5 */
    public String f444141e5;

    /* renamed from: e6 */
    public final o82.b f444142e6;

    /* renamed from: f */
    public final String f444143f;

    /* renamed from: f2 */
    public long f444144f2;

    /* renamed from: f3 */
    public boolean f444145f3;

    /* renamed from: f4 */
    public String f444146f4;

    /* renamed from: f5 */
    public int f444147f5;

    /* renamed from: f6 */
    public int f444148f6;

    /* renamed from: g */
    public final ld2.j1 f444149g;

    /* renamed from: g2 */
    public String f444150g2;

    /* renamed from: g3 */
    public boolean f444151g3;

    /* renamed from: g4 */
    public String f444152g4;

    /* renamed from: g5 */
    public String f444153g5;

    /* renamed from: g6 */
    public z61 f444154g6;

    /* renamed from: h */
    public LinkedList f444155h;

    /* renamed from: h2 */
    public int f444156h2;

    /* renamed from: h3 */
    public boolean f444157h3;

    /* renamed from: h4 */
    public String f444158h4;

    /* renamed from: h5 */
    public String f444159h5;

    /* renamed from: h6 */
    public LinkedList f444160h6;

    /* renamed from: i */
    public y61 f444161i;

    /* renamed from: i2 */
    public int f444162i2;

    /* renamed from: i3 */
    public long f444163i3;

    /* renamed from: i4 */
    public int f444164i4;

    /* renamed from: i5 */
    public String f444165i5;

    /* renamed from: i6 */
    public long f444166i6;

    /* renamed from: j2 */
    public int f444167j2;

    /* renamed from: j3 */
    public final LiveMutableData f444168j3;

    /* renamed from: j4 */
    public int f444169j4;

    /* renamed from: j5 */
    public boolean f444170j5;

    /* renamed from: k2 */
    public String f444171k2;

    /* renamed from: k3 */
    public boolean f444172k3;

    /* renamed from: k4 */
    public final Rect f444173k4;

    /* renamed from: k5 */
    public oh5.l f444174k5;

    /* renamed from: l1 */
    public final List f444175l1;

    /* renamed from: l2 */
    public long f444176l2;

    /* renamed from: l3 */
    public boolean f444177l3;

    /* renamed from: l4 */
    public int f444178l4;

    /* renamed from: l5 */
    public int f444179l5;

    /* renamed from: m */
    public FinderObject f444180m;

    /* renamed from: m2 */
    public int f444181m2;

    /* renamed from: m3 */
    public boolean f444182m3;

    /* renamed from: m4 */
    public int f444183m4;

    /* renamed from: m5 */
    public boolean f444184m5;

    /* renamed from: n */
    public String f444185n;

    /* renamed from: n2 */
    public boolean f444186n2;

    /* renamed from: n3 */
    public boolean f444187n3;

    /* renamed from: n4 */
    public boolean f444188n4;

    /* renamed from: n5 */
    public final kotlinx.coroutines.flow.i2 f444189n5;

    /* renamed from: o */
    public long f444190o;

    /* renamed from: o2 */
    public final rj.l f444191o2;

    /* renamed from: o3 */
    public boolean f444192o3;

    /* renamed from: o4 */
    public String f444193o4;

    /* renamed from: o5 */
    public boolean f444194o5;

    /* renamed from: p */
    public int f444195p;

    /* renamed from: p0 */
    public int f444196p0;

    /* renamed from: p1 */
    public iz3 f444197p1;

    /* renamed from: p2 */
    public int f444198p2;

    /* renamed from: p3 */
    public boolean f444199p3;

    /* renamed from: p4 */
    public int f444200p4;

    /* renamed from: p5 */
    public boolean f444201p5;

    /* renamed from: q */
    public int f444202q;

    /* renamed from: q1 */
    public int f444203q1;

    /* renamed from: q2 */
    public boolean f444204q2;

    /* renamed from: q3 */
    public boolean f444205q3;

    /* renamed from: q4 */
    public boolean f444206q4;

    /* renamed from: q5 */
    public boolean f444207q5;

    /* renamed from: r */
    public long f444208r;

    /* renamed from: r1 */
    public final LiveMutableData f444209r1;

    /* renamed from: r2 */
    public boolean f444210r2;

    /* renamed from: r3 */
    public boolean f444211r3;

    /* renamed from: r4 */
    public final List f444212r4;

    /* renamed from: r5 */
    public boolean f444213r5;

    /* renamed from: s */
    public boolean f444214s;

    /* renamed from: s1 */
    public String f444215s1;

    /* renamed from: s2 */
    public gk1 f444216s2;

    /* renamed from: s3 */
    public boolean f444217s3;

    /* renamed from: s4 */
    public final List f444218s4;

    /* renamed from: s5 */
    public boolean f444219s5;

    /* renamed from: t */
    public String f444220t;

    /* renamed from: t1 */
    public final List f444221t1;

    /* renamed from: t2 */
    public String f444222t2;

    /* renamed from: t3 */
    public final n0 f444223t3;

    /* renamed from: t4 */
    public final List f444224t4;

    /* renamed from: t5 */
    public final kotlinx.coroutines.flow.i2 f444225t5;

    /* renamed from: u */
    public boolean f444226u;

    /* renamed from: u1 */
    public boolean f444227u1;

    /* renamed from: u2 */
    public String f444228u2;

    /* renamed from: u3 */
    public o0 f444229u3;

    /* renamed from: u4 */
    public xd2.m0 f444230u4;

    /* renamed from: u5 */
    public kotlinx.coroutines.q2 f444231u5;

    /* renamed from: v */
    public boolean f444232v;

    /* renamed from: v1 */
    public FinderJumpInfo f444233v1;

    /* renamed from: v2 */
    public int f444234v2;

    /* renamed from: v3 */
    public Boolean f444235v3;

    /* renamed from: v4 */
    public qb2.p f444236v4;

    /* renamed from: v5 */
    public final kotlinx.coroutines.flow.i2 f444237v5;

    /* renamed from: w */
    public String f444238w;

    /* renamed from: w1 */
    public volatile boolean f444239w1;

    /* renamed from: w2 */
    public String f444240w2;

    /* renamed from: w3 */
    public int f444241w3;

    /* renamed from: w4 */
    public int f444242w4;

    /* renamed from: w5 */
    public String f444243w5;

    /* renamed from: x */
    public boolean f444244x;

    /* renamed from: x0 */
    public int f444245x0;

    /* renamed from: x1 */
    public boolean f444246x1;

    /* renamed from: x2 */
    public int f444247x2;

    /* renamed from: x3 */
    public boolean f444248x3;

    /* renamed from: x4 */
    public boolean f444249x4;

    /* renamed from: x5 */
    public ku2 f444250x5;

    /* renamed from: y */
    public boolean f444251y;

    /* renamed from: y0 */
    public int f444252y0;

    /* renamed from: y1 */
    public long f444253y1;

    /* renamed from: y2 */
    public boolean f444254y2;

    /* renamed from: y3 */
    public boolean f444255y3;

    /* renamed from: y4 */
    public int f444256y4;

    /* renamed from: y5 */
    public int f444257y5;

    /* renamed from: z */
    public boolean f444258z;

    /* renamed from: z1 */
    public long f444259z1;

    /* renamed from: z2 */
    public final androidx.lifecycle.j0 f444260z2;

    /* renamed from: z3 */
    public boolean f444261z3;

    /* renamed from: z4 */
    public final LiveMutableData f444262z4;

    /* renamed from: z5 */
    public int f444263z5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        String str = "LiveCommonSlice@" + hashCode();
        this.f444143f = str;
        ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
        this.f444149g = new ld2.e1();
        this.f444185n = "";
        this.f444202q = -1;
        this.f444214s = true;
        this.f444226u = true;
        this.f444232v = true;
        this.A = true;
        this.B = true;
        this.C = true;
        Boolean bool = Boolean.FALSE;
        this.R = kotlinx.coroutines.flow.h3.a(bool);
        this.f444252y0 = -1;
        this.f444175l1 = new ArrayList();
        this.f444209r1 = new LiveMutableData();
        this.f444221t1 = new ArrayList();
        this.A1 = new LiveMutableData();
        this.E1 = true;
        this.G1 = -1;
        this.H1 = -1L;
        this.P1 = kotlinx.coroutines.flow.h3.a(null);
        this.R1 = new ConcurrentHashMap();
        this.S1 = new ConcurrentHashMap();
        this.f444118a2 = kotlinx.coroutines.flow.h3.a(0);
        this.f444123b2 = true;
        this.f444128c2 = true;
        this.f444138e2 = new xd2.i(null, null, null);
        this.f444171k2 = "";
        this.f444181m2 = -1;
        this.f444191o2 = new rj.l(100);
        this.f444240w2 = "";
        this.f444260z2 = new androidx.lifecycle.j0(bool);
        this.A2 = new androidx.lifecycle.j0(bool);
        this.H2 = new LiveMutableData();
        this.J2 = -1L;
        this.K2 = -1L;
        this.S2 = "";
        this.T2 = "";
        this.U2 = new LinkedList();
        this.V2 = new ArrayList();
        this.X2 = new ConcurrentLinkedQueue();
        this.Z2 = true;
        this.f444139e3 = -1;
        this.f444157h3 = true;
        this.f444168j3 = new LiveMutableData();
        this.f444223t3 = new n0(false, null, null, 0, 0, 31, null);
        this.B3 = 2;
        this.C3 = true;
        this.D3 = true;
        this.E3 = "";
        this.F3 = new rj.l(1000);
        this.G3 = Collections.synchronizedList(new ArrayList());
        this.H3 = Collections.synchronizedList(new ArrayList());
        this.I3 = new k91();
        this.J3 = 4;
        this.K3 = new LinkedList();
        this.L3 = Long.MIN_VALUE;
        this.S3 = new cs1();
        this.T3 = new LiveMutableData();
        this.U3 = new xd2.y(null, null, 3, null);
        this.V3 = Collections.synchronizedList(new ArrayList());
        this.W3 = Collections.synchronizedList(new ArrayList());
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        kotlin.jvm.internal.o.f(listSynchronizedList, "synchronizedList(...)");
        this.Y3 = listSynchronizedList;
        new ArrayList();
        this.Z3 = new ArrayList();
        this.f444120a4 = new ConcurrentHashMap();
        this.f444125b4 = new ConcurrentHashMap();
        this.f444135d4 = new PriorityBlockingQueue();
        this.f444140e4 = new ConcurrentHashMap();
        this.f444173k4 = new Rect(0, 0, nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x, nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y);
        this.f444193o4 = "";
        this.f444206q4 = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_HAS_GET_REWARD_BOOLEAN_SYNC, false);
        this.f444212r4 = Collections.synchronizedList(new ArrayList());
        this.f444218s4 = Collections.synchronizedList(new ArrayList());
        this.f444224t4 = Collections.synchronizedList(new ArrayList());
        this.f444236v4 = new qb2.p();
        nl nlVar = nl.f420402a;
        this.f444242w4 = ((Number) ((o32.g) ((oh5.n) nl.B0).getValue()).p()).intValue();
        this.f444256y4 = -1;
        this.f444262z4 = new LiveMutableData();
        this.D4 = new LinkedList();
        this.F4 = true;
        this.H4 = kotlinx.coroutines.flow.h3.a(null);
        this.Z4 = new LinkedList();
        this.f444121a5 = new LinkedList();
        this.f444131c5 = new HashMap();
        this.f444153g5 = "";
        this.f444174k5 = new oh5.l(0, 0);
        this.f444189n5 = kotlinx.coroutines.flow.h3.a(Boolean.TRUE);
        this.f444225t5 = kotlinx.coroutines.flow.h3.a(new oh5.l(bool, null));
        this.f444237v5 = kotlinx.coroutines.flow.h3.a(bool);
        this.f444257y5 = ((Number) ((o32.g) ((oh5.n) nl.f420443f0).getValue()).p()).intValue();
        this.D5 = new LiveMutableData();
        this.G5 = new HashMap();
        this.R5 = new androidx.lifecycle.j0(bool);
        this.W5 = new androidx.lifecycle.j0("");
        this.f444137d6 = "";
        this.f444142e6 = new o82.b();
        com.tencent.mm.sdk.platformtools.m2.j(str, "LiveBuContext init ".concat(j00.o.f275256a.b()), null);
    }

    public static /* synthetic */ void X6(v0 v0Var, String str, String str2, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            str2 = "";
        }
        v0Var.W6(str, str2);
    }

    public final void A3(fd msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        String strT = msg.t();
        if (!(!(strT == null || strT.length() == 0))) {
            strT = null;
        }
        if (strT != null) {
            this.G3.add(msg.t());
        }
        String strE = msg.e();
        String str = (strE == null || strE.length() == 0) ^ true ? strE : null;
        if (str != null) {
            this.H3.add(str);
        }
    }

    public final void A4(long j16) {
        if (!this.f444145f3 || !this.f444157h3) {
            this.f444139e3 = 0;
            return;
        }
        boolean zY = ah0.v.y((int) j16, 128);
        if (zY != a4() && this.f444139e3 != -1) {
            tb2.e eVar = this.f443727d;
            if (eVar != null) {
                ku1 ku1Var = new ku1();
                ku1Var.set(3, 10001);
                ku1Var.set(2, !((v0) eVar.a(v0.class)).a4() ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dhs) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dho));
                vc vcVar = new vc(ku1Var);
                ((t4) eVar.a(t4.class)).f444085f.add(vcVar);
                com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "appendGiftTip:" + vcVar.f335030a.getString(2), null);
            }
            ld2.e1 e1Var = (ld2.e1) this.f444149g;
            synchronized (e1Var.f297596b) {
                com.tencent.mm.sdk.platformtools.m2.j(e1Var.f297605k, "clearGifts, list size:" + e1Var.f297595a.size(), null);
                e1Var.f297595a.clear();
            }
        }
        this.f444139e3 = zY ? 1 : 0;
    }

    public final void A5(boolean z16) {
        this.N1 = z16;
    }

    public final void A6(int i16) {
        this.f444198p2 = i16;
    }

    public final void B3(tb2.e eVar) throws Resources.NotFoundException {
        String string;
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "appendGameTeamModeTip:" + this.f444247x2, null);
        if (this.f444247x2 == 0 || eVar == null) {
            return;
        }
        ku1 ku1Var = new ku1();
        ku1Var.set(3, 10001);
        if (this.f444247x2 == 1) {
            string = ((x0) business(x0.class)).f444317q.getInteger(12) == 5 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.czm) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.czl);
        } else {
            if (((x0) business(x0.class)).f444317q.getInteger(12) == 5) {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.czo);
            } else if (this.f444247x2 == 9) {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.mks);
                kotlin.jvm.internal.o.d(string);
            } else {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.czn);
                kotlin.jvm.internal.o.d(string);
            }
        }
        ku1Var.set(2, string);
        ((t4) eVar.a(t4.class)).f444085f.add(new vc(ku1Var));
    }

    public final void B4() {
        Object next;
        String strD;
        LinkedList linkedListB = ld2.g2.f297647a.b();
        int integer = k12.b.f285577e.u1().getInteger(4);
        Iterator it = linkedListB.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((k91) next).getInteger(2) == integer) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        k91 k91Var = (k91) next;
        if (k91Var == null) {
            x4().set(2, 4);
            x4().set(0, nt0.w1.m());
            k91 k91VarX4 = x4();
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(nt0.w1.s());
            if (q0VarQ0 == null || (strD = q0VarQ0.d()) == null) {
                strD = "";
            }
            k91VarX4.set(1, strD);
        } else {
            this.I3 = k91Var;
            this.K3 = linkedListB;
            this.J3 = integer;
            this.L3 = k12.b.f285577e.u1().getLong(5);
        }
        String str = this.f444143f;
        StringBuilder sb6 = new StringBuilder("initVisitorRoleInfo local visitorRoleList:");
        StringBuilder sb7 = new StringBuilder("[printVisitorRoleInfo]initVisitorRoleInfo:curVisitorRoleType:" + integer + ";visitorRoleModifyTime:0;");
        synchronized (linkedListB) {
            int i16 = 0;
            for (Object obj : linkedListB) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                Object obj2 = (k91) obj;
                StringBuilder sb8 = new StringBuilder();
                sb8.append('[');
                sb8.append(i16);
                sb8.append(':');
                if (obj2 == null) {
                    obj2 = "";
                }
                sb8.append(ah0.b0.g(obj2));
                sb8.append(']');
                sb7.append(sb8.toString());
                i16 = i17;
            }
        }
        String string = sb7.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        sb6.append(",local VisitorRoleType:");
        sb6.append(integer);
        sb6.append(", local visitor role is empty:");
        sb6.append(k91Var == null);
        sb6.append(",visitor Role:");
        sb6.append(ah0.b0.g(x4()));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
    }

    public final void B5(boolean z16) {
        this.f444145f3 = z16;
    }

    public final void B6(boolean z16) {
        this.Z2 = z16;
    }

    public final int C3() {
        vh0.g gVar;
        vh0.i iVar = ((x0) business(x0.class)).f444319s;
        if (iVar == null || (gVar = iVar.f381704b) == null) {
            return 1;
        }
        return gVar.f381683c;
    }

    public final boolean C4() {
        return this.f444250x5 != null;
    }

    public final void C5(boolean z16) {
        this.f444217s3 = z16;
    }

    public final void C6(oz5 oz5Var) {
        this.M = oz5Var;
    }

    public final void D3(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        if (this.Z5 > 0) {
            I6(this.f444127b6 + (SystemClock.elapsedRealtime() - this.Z5));
            w6(0L);
        } else if (this.Y5 > 0) {
            H6(this.f444122a6 + (SystemClock.elapsedRealtime() - this.Y5));
            Q5(0L);
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, source + " calWatchTime,portraitUIMountTimeStamp:" + this.Z5 + ",horizontalUIMountTimeStamp:" + this.Y5 + '!', null);
    }

    public final boolean D4() {
        vh0.g gVar;
        vh0.i iVar = ((x0) business(x0.class)).f444319s;
        return x8.D0((iVar == null || (gVar = iVar.f381704b) == null) ? null : gVar.f381684d, k5());
    }

    public final void D5(boolean z16) {
        this.f444172k3 = z16;
    }

    public final void D6(int i16) {
        if (this.f444252y0 != i16) {
            Iterator it = this.f444221t1.iterator();
            while (it.hasNext()) {
                ((di5.a) it.next()).invoke();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "olympics set stream_status:" + i16, null);
        this.f444252y0 = i16;
    }

    public final boolean E3() {
        return this.f444258z || this.f444251y;
    }

    public final boolean E4() {
        return this.f444198p2 == 1;
    }

    public final void E5(boolean z16) {
        this.f444199p3 = z16;
    }

    public final void E6(int i16) {
        this.f444156h2 = i16;
    }

    public final void F3() {
        androidx.lifecycle.j0 j0VarK4;
        androidx.lifecycle.j0 j0VarK42;
        androidx.lifecycle.j0 j0VarL4 = L4();
        if (!(j0VarL4 != null ? kotlin.jvm.internal.o.b(j0VarL4.getValue(), Boolean.TRUE) : false)) {
            androidx.lifecycle.j0 j0VarK43 = K4();
            if ((j0VarK43 != null ? kotlin.jvm.internal.o.b(j0VarK43.getValue(), Boolean.FALSE) : false) || (j0VarK42 = K4()) == null) {
                return;
            }
            j0VarK42.postValue(Boolean.FALSE);
            return;
        }
        boolean zY = ah0.v.y(this.f444195p, 1048576);
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "#checkAndSetBeautySkinTurnOn isTurnOn=" + zY, null);
        androidx.lifecycle.j0 j0VarK44 = K4();
        if ((j0VarK44 != null ? kotlin.jvm.internal.o.b(j0VarK44.getValue(), Boolean.valueOf(zY)) : false) || (j0VarK4 = K4()) == null) {
            return;
        }
        j0VarK4.postValue(Boolean.valueOf(zY));
    }

    public final void F6(FinderJumpInfo finderJumpInfo) {
        this.f444233v1 = finderJumpInfo;
    }

    public final void G3(String tag, int i16) {
        kotlin.jvm.internal.o.g(tag, "tag");
        boolean zY = ah0.v.y(i16, 8192);
        ((kotlinx.coroutines.flow.g3) this.f444189n5).i(Boolean.valueOf(zY));
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, tag + ", checkFollowBtn canShowFollowBtn:" + zY, null);
    }

    public final void G5(boolean z16) {
        this.f444177l3 = z16;
    }

    public final void G6(int i16) {
        this.I1 = i16;
    }

    public final void H5(boolean z16) {
        this.O4 = z16;
    }

    public final void H6(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "set totalHorizontalWatchTime from " + this.f444122a6 + " to " + j16 + '!', null);
        this.f444122a6 = j16;
    }

    public final boolean I3() {
        if ((W4() || T4()) && ((x0) business(x0.class)).M3()) {
            return true;
        }
        if (P4()) {
            hu1 hu1Var = (hu1) ((kotlinx.coroutines.flow.g3) ((z0) business(z0.class)).f444362f).getValue();
            if (hu1Var != null && hu1Var.getInteger(0) == 3) {
                return true;
            }
        }
        return false;
    }

    public final void I5(boolean z16) {
        this.f444210r2 = z16;
    }

    public final void I6(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "set totalPortraitWatchTime from " + this.f444127b6 + " to " + j16 + '!', null);
        this.f444127b6 = j16;
    }

    public final void J3(String tag, int i16) {
        kotlin.jvm.internal.o.g(tag, "tag");
        this.f444258z = ah0.v.y(i16, TPMediaCodecProfileLevel.HEVCHighTierLevel62);
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, tag + ", checkMaskNickname flag:" + i16 + ", isVisitorNickNameShowMask:" + this.f444258z, null);
    }

    public final boolean J4() {
        return this.Q;
    }

    public final void J5(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "[LiveOrientation] forceChangeOrientation set " + z16, null);
        this.f444186n2 = z16;
    }

    public final void J6(int i16) {
        this.f444167j2 = i16;
    }

    public final void K3(String tag, int i16) {
        kotlin.jvm.internal.o.g(tag, "tag");
        this.f444213r5 = ah0.v.y(i16, 512);
        this.f444194o5 = ah0.v.y(i16, 64);
        this.f444201p5 = ah0.v.y(i16, 128);
        this.f444207q5 = ah0.v.y(i16, 256);
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, tag + ", checkHeatValueShow flag:" + i16 + ", canShowMemberList:" + this.f444194o5 + ", canShowMemberHeatValue:" + this.f444201p5 + ", canShowTotalRewardTitle:" + this.f444207q5 + " canSetFocusMicLayout: " + this.f444213r5, null);
    }

    public final androidx.lifecycle.j0 K4() {
        if (this.f444134d3 == null) {
            this.f444134d3 = new androidx.lifecycle.j0();
        }
        return this.f444134d3;
    }

    public final void K5(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "set fromQrcodeUrl " + this.f444137d6, null);
        this.f444137d6 = value;
    }

    public final void K6(int i16) {
        this.f444162i2 = i16;
    }

    public final void L3(int i16) {
        boolean zY = ah0.v.y(i16, 4096);
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "canShowPlayTogetherEntracne: " + zY, null);
        this.R5.postValue(Boolean.valueOf(zY));
    }

    public final androidx.lifecycle.j0 L4() {
        if (this.f444129c3 == null) {
            this.f444129c3 = new androidx.lifecycle.j0(Boolean.valueOf(ah0.v.y((int) b32.h.f11556a.e().field_liveSwitchFlag, 32768)));
        }
        return this.f444129c3;
    }

    public final void L5(boolean z16) {
        this.P4 = z16;
    }

    public final void L6(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "join live time:" + j16, null);
        this.f444176l2 = j16;
    }

    public final boolean M3(fd msg) {
        Object obj;
        Object next;
        kotlin.jvm.internal.o.g(msg, "msg");
        List list = this.G3;
        kotlin.jvm.internal.o.d(list);
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b((String) next, msg.t())) {
                    break;
                }
            }
        }
        if (next == null) {
            List list2 = this.H3;
            kotlin.jvm.internal.o.d(list2);
            synchronized (list2) {
                Iterator it5 = list2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next2 = it5.next();
                    if (kotlin.jvm.internal.o.b((String) next2, msg.e())) {
                        obj = next2;
                        break;
                    }
                }
            }
            if (obj == null) {
                return false;
            }
        }
        return true;
    }

    public final boolean M4() {
        return this.P4;
    }

    public final void M5(az2 az2Var) {
        this.V5 = az2Var;
    }

    public final boolean M6() {
        return this.f444156h2 == 1;
    }

    public final qb2.p N3() {
        return ((x0) business(x0.class)).M3() ? ((g2) business(g2.class)).f443791m : this.f444236v4;
    }

    public final boolean N4() {
        boolean zA7 = a7();
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "isLandscapeVideo validVideoSize:" + zA7, null);
        return zA7 && this.f444162i2 >= this.f444167j2;
    }

    public final void N6(hx3 anchorStatus, int i16) throws Resources.NotFoundException {
        long j16;
        Class cls;
        na4 na4Var;
        boolean z16;
        na4 na4Var2;
        long j17;
        int i17;
        Class cls2;
        String str;
        int i18;
        String str2;
        Class cls3;
        ky2 ky2Var;
        boolean z17;
        qx2 qx2Var;
        jy2 jy2Var;
        tb2.e eVar;
        Resources resources;
        int i19;
        Resources resources2;
        int i26;
        l35 l35Var;
        String string;
        th1 th1Var;
        kotlin.jvm.internal.o.g(anchorStatus, "anchorStatus");
        long j18 = anchorStatus.f401123e;
        StringBuilder sb6 = new StringBuilder("updateAnchorStatus mode:");
        sb6.append(i16);
        sb6.append(", anchorStatusFlag:");
        int i27 = (int) j18;
        sb6.append(i27);
        String string2 = sb6.toString();
        String str3 = this.f444143f;
        com.tencent.mm.sdk.platformtools.m2.j(str3, string2, null);
        F3();
        d4 d4Var = (d4) business(d4.class);
        boolean z18 = i16 != 2;
        na4 na4Var3 = anchorStatus.f401125g;
        boolean z19 = z18;
        boolean z26 = d4Var.f443701p1 != -1;
        boolean z27 = ((v0) d4Var.business(v0.class)).f444177l3;
        kotlinx.coroutines.flow.i2 i2Var = d4Var.G;
        tb2.e eVar2 = d4Var.f443727d;
        if (z27) {
            boolean zY = ah0.v.y(i27, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
            kotlinx.coroutines.flow.g3 g3Var = (kotlinx.coroutines.flow.g3) i2Var;
            j16 = j18;
            if (zY == ((Boolean) g3Var.getValue()).booleanValue() || !z26) {
                cls = v0.class;
                na4Var = na4Var3;
                z16 = false;
            } else {
                long j19 = d4Var.f443701p1;
                if (((Boolean) g3Var.getValue()).booleanValue() || eVar2 == null) {
                    cls = v0.class;
                    na4Var = na4Var3;
                } else {
                    ku1 ku1Var = new ku1();
                    na4Var = na4Var3;
                    cls = v0.class;
                    ku1Var.set(3, 10001);
                    ku1Var.set(2, d4Var.k4((int) j19, TPMediaCodecProfileLevel.HEVCMainTierLevel62) ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.mkp) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.mkk));
                    vc vcVar = new vc(ku1Var);
                    ((t4) eVar2.a(t4.class)).f444085f.add(vcVar);
                    com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "appendLinkMicTip:" + vcVar.f335030a.getString(2), null);
                }
                z16 = true;
            }
            g3Var.i(Boolean.valueOf(zY));
        } else {
            j16 = j18;
            cls = v0.class;
            na4Var = na4Var3;
            ((kotlinx.coroutines.flow.g3) i2Var).i(Boolean.FALSE);
            z16 = false;
        }
        boolean zY2 = ah0.v.y(i27, 134217728);
        if (zY2 != d4Var.F) {
            d4Var.F = zY2;
            if (!zY2 && (th1Var = d4Var.M3().f422736r) != null) {
                th1Var.set(18, null);
            }
        }
        if (((d4) d4Var.business(d4.class)).H && ((d4) d4Var.business(d4.class)).I) {
            boolean zY3 = ah0.v.y(i27, 64);
            if ((zY3 != (((d4) d4Var.business(d4.class)).E == 1) || z16) && ((d4) d4Var.business(d4.class)).E != -1 && z19 && z26) {
                long j26 = d4Var.f443701p1;
                if (ah0.v.y(i27, 64) && !((Boolean) ((kotlinx.coroutines.flow.g3) i2Var).getValue()).booleanValue() && eVar2 != null) {
                    ku1 ku1Var2 = new ku1();
                    ku1Var2.set(3, 10001);
                    ku1Var2.set(2, d4Var.k4((int) j26, 64) ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.mke) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dn4));
                    vc vcVar2 = new vc(ku1Var2);
                    ((t4) eVar2.a(t4.class)).f444085f.add(vcVar2);
                    com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "appendLinkMicTip:" + vcVar2.f335030a.getString(2), null);
                }
            }
            ((d4) d4Var.business(d4.class)).E = zY3 ? 1 : 0;
        } else {
            d4Var.B3();
            ((d4) d4Var.business(d4.class)).E = 0;
        }
        Class cls4 = cls;
        if (((v0) d4Var.business(cls4)).f444172k3) {
            boolean zY4 = ah0.v.y(i27, 16384);
            Object value = ((k4) d4Var.business(k4.class)).f443879m.getValue();
            Boolean bool = Boolean.TRUE;
            if (zY4 != kotlin.jvm.internal.o.b(value, bool) && z26) {
                long j27 = d4Var.f443701p1;
                if (!kotlin.jvm.internal.o.b(((k4) d4Var.business(k4.class)).f443879m.getValue(), bool)) {
                    d4Var.B3();
                    if (eVar2 != null) {
                        ku1 ku1Var3 = new ku1();
                        ku1Var3.set(3, 10001);
                        ku1Var3.set(2, d4Var.k4((int) j27, 16384) ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.mkd) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dnd));
                        vc vcVar3 = new vc(ku1Var3);
                        ((t4) eVar2.a(t4.class)).f444085f.add(vcVar3);
                        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "appendMicIntercomLinkMicTip:" + vcVar3.f335030a.getString(2), null);
                    }
                }
            }
            ((k4) d4Var.business(k4.class)).f443879m.postValue(Boolean.valueOf(zY4));
        } else {
            ((k4) d4Var.business(k4.class)).f443879m.postValue(Boolean.FALSE);
        }
        int i28 = (ah0.v.y(i27, TPMediaCodecProfileLevel.HEVCMainTierLevel62) || ah0.v.y(i27, 16384) || ah0.v.y(i27, 64)) ? 1 : 0;
        if (d4Var.D != i28) {
            d4Var.D = i28;
            if (i28 == 0 && z26) {
                d4Var.B3();
                if (eVar2 != null) {
                    ku1 ku1Var4 = new ku1();
                    ku1Var4.set(3, 10001);
                    ku1Var4.set(2, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.mkb));
                    vc vcVar4 = new vc(ku1Var4);
                    ((t4) eVar2.a(t4.class)).f444085f.add(vcVar4);
                    com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "appendLinkMicTip:" + vcVar4.f335030a.getString(2), null);
                }
            }
        }
        if (na4Var != null) {
            na4Var2 = na4Var;
            j17 = na4Var2.f405535d;
        } else {
            na4Var2 = na4Var;
            j17 = 0;
        }
        na4 na4Var4 = d4Var.T;
        if (j17 != na4Var4.f405535d) {
            na4Var4.f405535d = j17;
            if (!((v0) d4Var.business(cls4)).D4() && z19) {
                if (((x0) d4Var.business(x0.class)).R3()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "#appendMicSettingTip isScreenCastGameMode, ignore", null);
                } else if (eVar2 != null) {
                    na4 na4Var5 = ((d4) eVar2.a(d4.class)).T;
                    if (ah0.v.y((int) (na4Var5 != null ? na4Var5.f405535d : 0L), 2)) {
                        string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dvz);
                    } else {
                        na4 na4Var6 = ((d4) eVar2.a(d4.class)).T;
                        if (ah0.v.y((int) (na4Var6 != null ? na4Var6.f405535d : 0L), 1)) {
                            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dw0);
                        } else {
                            na4 na4Var7 = ((d4) eVar2.a(d4.class)).T;
                            if (ah0.v.y((int) (na4Var7 != null ? na4Var7.f405535d : 0L), 4)) {
                                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dvy);
                            } else {
                                na4 na4Var8 = ((d4) eVar2.a(d4.class)).T;
                                string = ah0.v.y((int) (na4Var8 != null ? na4Var8.f405535d : 0L), 128) ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.lzh) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dvx);
                            }
                        }
                    }
                    kotlin.jvm.internal.o.d(string);
                    if (!(string.length() == 0) && !kotlin.jvm.internal.o.b(d4Var.f443703q1, string)) {
                        ku1 ku1Var5 = new ku1();
                        ku1Var5.set(3, 10001);
                        ku1Var5.set(2, string);
                        ku1Var5.set(6, "MIC_SYS_MSG_ID");
                        vc vcVar5 = new vc(ku1Var5);
                        d4Var.f443703q1 = string;
                        ((t4) eVar2.a(t4.class)).f444085f.add(vcVar5);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "appendMicSettingTip:".concat(string), null);
                }
            }
        }
        na4 na4Var9 = d4Var.T;
        na4 na4Var10 = anchorStatus.f401125g;
        na4Var9.f405540i = na4Var10 != null ? na4Var10.f405540i : na4Var9.f405540i;
        l35 l35Var2 = na4Var10 != null ? na4Var10.f405538g : null;
        ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
        if (!nc.f334689e && (l35Var = d4Var.T.f405538g) != null && l35Var2 != null && d4Var.n4(l35Var, l35Var2)) {
            ku1 ku1Var6 = new ku1();
            ku1Var6.set(3, 10001);
            ku1Var6.set(2, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.mki));
            ((t4) d4Var.business(t4.class)).f444085f.add(new vc(ku1Var6));
        }
        d4Var.T.f405538g = l35Var2;
        long j28 = j16;
        if (d4Var.f443701p1 != j16) {
            d4Var.f443701p1 = j28;
            xi0.g gVar = xi0.k.f423962a;
            if (gVar != null) {
                gVar.onPayCloseCheck();
            }
        }
        StringBuilder sb7 = new StringBuilder("updateLiveMsg anchorStatusFlag:");
        sb7.append(j28);
        sb7.append(" micSetting:");
        sb7.append(na4Var2 != null ? Long.valueOf(na4Var2.f405535d) : null);
        sb7.append(",needAppendTips:");
        sb7.append(z19);
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", sb7.toString(), null);
        boolean z28 = !ah0.v.y(i27, 512);
        if (z28 != this.C) {
            i17 = i16;
            if (i17 != 2) {
                t4 t4Var = (t4) business(t4.class);
                if (z28) {
                    resources2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
                    i26 = R.string.dlz;
                } else {
                    resources2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
                    i26 = R.string.dly;
                }
                String string3 = resources2.getString(i26);
                kotlin.jvm.internal.o.d(string3);
                ku1 ku1Var7 = new ku1();
                ku1Var7.set(2, string3);
                ku1Var7.set(3, 10001);
                ((t4) t4Var.business(t4.class)).f444085f.add(new vc(ku1Var7));
            }
        } else {
            i17 = i16;
        }
        this.C = z28;
        boolean zY5 = ah0.v.y(i27, 8192);
        if (zY5 != this.f444251y && i17 != 2) {
            t4 t4Var2 = (t4) business(t4.class);
            String string4 = zY5 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d5w) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d5v);
            kotlin.jvm.internal.o.d(string4);
            ku1 ku1Var8 = new ku1();
            ku1Var8.set(2, string4);
            ku1Var8.set(3, 10001);
            ((t4) t4Var2.business(t4.class)).f444085f.add(new vc(ku1Var8));
        }
        this.f444251y = zY5;
        boolean z29 = !ah0.v.y(i27, 8);
        this.f444232v = z29;
        this.f444235v3 = Boolean.valueOf(z29);
        if (z29 == this.f444232v || i17 == 2) {
            cls2 = d4.class;
            str = "updateLiveMsg anchorStatusFlag:";
        } else {
            t4 t4Var3 = (t4) business(t4.class);
            if (z29) {
                resources = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
                i19 = R.string.d_i;
            } else {
                resources = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
                i19 = R.string.d_h;
            }
            Object string5 = resources.getString(i19);
            kotlin.jvm.internal.o.d(string5);
            ku1 ku1Var9 = new ku1();
            th1 th1Var2 = new th1();
            cls2 = d4.class;
            FinderContact finderContact = new FinderContact();
            finderContact.setUsername("");
            finderContact.setNickname("");
            finderContact.setHeadUrl("");
            str = "updateLiveMsg anchorStatusFlag:";
            th1Var2.set(0, finderContact);
            ku1Var9.set(8, th1Var2);
            ku1Var9.set(2, string5);
            ku1Var9.set(3, 10006);
            ((t4) t4Var3.business(t4.class)).f444085f.add(new vc(ku1Var9));
        }
        boolean z36 = !ah0.v.y(this.f444195p, 268435456);
        boolean z37 = !ah0.v.y(i27, 268435456);
        if (z36 != z37) {
            t4 t4Var4 = (t4) business(t4.class);
            Object string6 = z37 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.ni9) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.ni8);
            kotlin.jvm.internal.o.d(string6);
            ku1 ku1Var10 = new ku1();
            th1 th1Var3 = new th1();
            FinderContact finderContact2 = new FinderContact();
            finderContact2.setUsername("");
            finderContact2.setNickname("");
            finderContact2.setHeadUrl("");
            i18 = 0;
            th1Var3.set(0, finderContact2);
            ku1Var10.set(8, th1Var3);
            ku1Var10.set(2, string6);
            ku1Var10.set(3, 10006);
            ((t4) t4Var4.business(t4.class)).f444085f.add(new vc(ku1Var10));
        } else {
            i18 = 0;
        }
        this.C1 = ah0.v.y(i27, 32);
        boolean zY6 = ah0.v.y(i27, 16);
        ((c6) business(c6.class)).R3(zY6);
        ((e6) business(e6.class)).f443754i.postValue(Boolean.valueOf(ah0.v.y(i27, 32768)));
        A4(j28);
        boolean zY7 = ah0.v.y(i27, 256);
        if (zY7 == Y3() || this.f444256y4 == -1 || i17 == 2 || !((x0) business(x0.class)).P3() || (eVar = this.f443727d) == null) {
            str2 = str3;
        } else {
            ku1 ku1Var11 = new ku1();
            ku1Var11.set(3, 10001);
            ku1Var11.set(2, !((v0) eVar.a(cls4)).Y3() ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d82) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d83));
            vc vcVar6 = new vc(ku1Var11);
            ((t4) eVar.a(t4.class)).f444085f.add(vcVar6);
            str2 = str3;
            com.tencent.mm.sdk.platformtools.m2.j(str2, "appendAudioModeTip:" + vcVar6.f335030a.getString(2), null);
        }
        z5(zY7 ? 1 : 0);
        ox2 ox2Var = anchorStatus.f401124f;
        if (ox2Var != null) {
            int i29 = ox2Var != null ? ox2Var.f406867d : i18;
            int i36 = this.f444247x2;
            Integer numValueOf = (ox2Var == null || (jy2Var = ox2Var.f406868e) == null) ? null : Integer.valueOf(jy2Var.getInteger(1));
            ok1 ok1Var = this.C2;
            Integer numValueOf2 = (ok1Var == null || (qx2Var = (qx2) ok1Var.getCustom(7)) == null) ? null : Integer.valueOf(qx2Var.getInteger(11));
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                jy2 jy2VarF4 = f4();
                if (jy2VarF4 == null) {
                    cls3 = cls4;
                } else {
                    cls3 = cls4;
                    jy2VarF4.set(1, Integer.valueOf(iIntValue));
                }
                ok1 ok1Var2 = this.C2;
                qx2 qx2Var2 = ok1Var2 != null ? (qx2) ok1Var2.getCustom(7) : null;
                if (qx2Var2 != null) {
                    qx2Var2.set(11, Integer.valueOf(iIntValue));
                }
            } else {
                cls3 = cls4;
            }
            com.tencent.mm.sdk.platformtools.m2.j(str2, "change gameteam mode,from:" + i36 + ", to:" + i29 + " oldPayment:" + numValueOf2 + " newPayment:" + numValueOf, null);
            if (i36 != i29) {
                gk1 gk1Var = this.f444216s2;
                if (gk1Var == null) {
                    z17 = true;
                } else {
                    z17 = true;
                    gk1Var.set(1, Integer.valueOf(i29));
                }
                this.f444247x2 = i29;
                this.E2 = z17;
                if (((i36 == z17 || i36 == 0) ? false : z17) != ((i29 == z17 || i29 == 0) ? false : true) && i17 != 2) {
                    B3(this.f443727d);
                }
            } else if (i29 == 7) {
                this.E2 = true;
            }
            if (this.f444247x2 == 9) {
                ox2 ox2Var2 = anchorStatus.f401124f;
                boolean z38 = (ox2Var2 == null || (ky2Var = ox2Var2.f406869f) == null) ? false : ky2Var.f403597e;
                com.tencent.mm.sdk.platformtools.m2.j(str2, "change isFanClubIndulgence,from:" + this.f444254y2 + ", to:" + z38, null);
                O5(z38);
            }
        } else {
            cls3 = cls4;
        }
        ((c6) business(c6.class)).f443653p = !ah0.v.y(i27, 524288);
        n5(i27);
        com.tencent.mm.sdk.platformtools.m2.j(str2, str + j28 + ",enableLiveRoomComment:" + this.f444232v + ",liveBreakRule:" + this.C1 + ",shoppingAvailableStatus:" + zY6 + ", shoppingAvailable:" + ((c6) business(c6.class)).f443648i + ", enableLinkMic:" + ((d4) business(cls2)).U3() + ", enableGift:" + a4() + ",audioModeSwitch:" + this.C4 + " enableAudioMode:" + this.f444256y4 + "productListAvailable\uff1a" + ((c6) business(c6.class)).f443653p, null);
        ld2.g2.f297647a.f("updateAnchorStatus", ((v0) business(cls3)).f444195p);
    }

    public final String O3(String str) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "getAnchorStaticCoverUrl cur: " + str + " defaultCoverUrl: " + str, null);
        }
        return str;
    }

    public final boolean O4() {
        String str = "isLinkMicVideo videoWidth:" + this.f444162i2 + ",videoHeight:" + this.f444167j2;
        String str2 = this.f444143f;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        try {
            if (this.f444162i2 <= 0 || this.f444167j2 <= 0) {
                return false;
            }
            float fFloatValue = new BigDecimal(this.f444162i2 / this.f444167j2).setScale(1, 4).floatValue();
            if (!(fFloatValue == 1.1f)) {
                if (!(fFloatValue == 1.0f)) {
                    if (!(fFloatValue == 1.2f)) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s(str2, "ex:" + e16.getMessage(), null);
            return false;
        }
    }

    public final void O5(boolean z16) {
        if (z16 != this.f444254y2) {
            androidx.lifecycle.j0 j0Var = this.f444260z2;
            if (z16) {
                j0Var.postValue(Boolean.valueOf(((f2) business(f2.class)).f443768h));
            } else {
                j0Var.postValue(Boolean.FALSE);
            }
        }
        this.f444254y2 = z16;
    }

    public final void O6(ih1 ih1Var) {
        P6(ih1Var != null ? ih1Var.getList(0) : null, ih1Var != null ? ih1Var.getString(1) : null, ih1Var != null ? ih1Var.getInteger(2) : 0);
        ((l0) this.f443727d.a(l0.class)).B3(new i0(ih1Var != null ? ih1Var.getList(0) : null, ih1Var != null ? ih1Var.getString(1) : null, ih1Var != null ? ih1Var.getInteger(2) : 0), ih1Var != null ? ih1Var.getList(3) : null);
    }

    public final String P3() {
        return this.f444185n;
    }

    public final boolean P4() {
        return this.X1 == 4;
    }

    public final void P5(boolean z16) {
        StringBuilder sb6 = new StringBuilder("haveJoinLive:");
        sb6.append(z16);
        sb6.append(",liveId:");
        jp1 jp1Var = ((x0) business(x0.class)).f444317q;
        sb6.append(jp1Var != null ? Long.valueOf(jp1Var.getLong(0)) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, sb6.toString(), null);
        this.P = z16;
    }

    public final void P6(LinkedList linkedList, String str, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "updateCheerInfos. cheerInfos:" + linkedList + " iconBtnUrl:" + str + " enable:" + i16, null);
        StringBuffer stringBuffer = new StringBuffer(String.valueOf(this.f444223t3.f443950d));
        List list = this.f444223t3.f443948b;
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                k00 k00Var = (k00) it.next();
                stringBuffer.append(k00Var.getString(0));
                stringBuffer.append(k00Var.getInteger(1));
            }
        }
        StringBuffer stringBuffer2 = new StringBuffer(String.valueOf(i16));
        if (linkedList != null) {
            synchronized (linkedList) {
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    k00 k00Var2 = (k00) it5.next();
                    stringBuffer2.append(k00Var2.getString(0));
                    stringBuffer2.append(k00Var2.getInteger(1));
                }
            }
        }
        if (!x8.C0(stringBuffer, stringBuffer2)) {
            if (i16 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "updateCheerInfos. disable custom cheer info", null);
                this.f444223t3.f443948b.clear();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "updateCheerInfos. new cheerInfo:" + linkedList, null);
                this.f444223t3.f443948b.clear();
                if (!(linkedList == null || linkedList.isEmpty())) {
                    this.f444223t3.f443948b.addAll(linkedList);
                }
            }
            this.f444223t3.f443947a = true;
        } else {
            this.f444223t3.f443947a = false;
            com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "updateCheerInfos. skip by no differences", null);
        }
        n0 n0Var = this.f444223t3;
        n0Var.f443949c = str;
        n0Var.f443950d = i16;
    }

    public final int Q3() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "[getCacheVisitorRoleType] replaceRoleType = " + this.N3, null);
        Integer num = this.N3;
        return num != null ? num.intValue() : this.J3;
    }

    public final boolean Q4() {
        return this.X1 == 3;
    }

    public final void Q5(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "set horizontalUIMountTimeStamp from " + this.Y5 + " to " + j16 + '!', null);
        this.Y5 = j16;
    }

    public final void Q6(FinderJumpInfo finderJumpInfo) {
        this.X = finderJumpInfo;
    }

    public final boolean R3() {
        vh0.g gVar;
        rz3 rz3Var;
        LinkedList linkedList;
        vh0.i iVar = ((x0) business(x0.class)).f444319s;
        Object obj = null;
        if (iVar != null && (gVar = iVar.f381704b) != null && (rz3Var = gVar.f381695o) != null && (linkedList = rz3Var.f409431m) != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((ps) next).f407600o == 1) {
                    obj = next;
                    break;
                }
            }
            obj = (ps) obj;
        }
        return obj != null;
    }

    public final boolean R4() {
        return this.A3;
    }

    public final void R5(y61 y61Var) {
        this.f444161i = y61Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void R6() {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.v0.R6():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LinkedList S3() {
        LinkedList linkedList = this.f444155h;
        tf1 tf1Var = null;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                boolean z16 = false;
                if (((tf1) next).getInteger(0) == 5) {
                    z16 = true;
                }
                if (z16) {
                    tf1Var = next;
                    break;
                }
            }
            tf1Var = tf1Var;
        }
        if (tf1Var == null || kotlin.jvm.internal.o.b(tf1Var.getString(4), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dtg))) {
            return this.f444155h;
        }
        LinkedList linkedList2 = new LinkedList();
        linkedList2.add(tf1Var);
        return linkedList2;
    }

    public final boolean S4() {
        return this.f444261z3;
    }

    public final void S5(String str) {
        this.f444215s1 = str;
    }

    public final void S6(long j16) {
        String str = this.f444143f;
        com.tencent.mm.sdk.platformtools.m2.j(str, "updateFuncEnableAnchor switchFlag:" + j16, null);
        int i16 = (int) j16;
        ((d4) business(d4.class)).H = ah0.v.y(i16, 4);
        this.f444145f3 = ld2.g2.f297647a.d(j16);
        os0 os0Var = ((v0) business(v0.class)).U1;
        boolean z16 = os0Var != null ? os0Var.getBoolean(0) : true;
        boolean zY = ah0.v.y(i16, 16384);
        com.tencent.mm.sdk.platformtools.m2.j(str, "isWishEnable isBlueAccount " + z16 + " isWishFlagEnable: " + zY, null);
        this.f444124b3 = zY && z16;
        boolean zY2 = ah0.v.y(i16, 32768);
        com.tencent.mm.sdk.platformtools.m2.j(str, "#checkIsBeautySkinOptionEnable switchFlag=" + j16 + " isEnable" + zY2, null);
        androidx.lifecycle.j0 j0VarL4 = L4();
        if (j0VarL4 != null) {
            j0VarL4.postValue(Boolean.valueOf(zY2));
        }
        this.f444177l3 = ah0.v.y(i16, 131072);
        this.f444187n3 = ah0.v.y(i16, 524288);
        this.f444192o3 = ah0.v.y(i16, 1048576);
        this.f444172k3 = ah0.v.y(i16, 8192);
        this.C4 = ah0.v.y(i16, 8);
        ((d4) business(d4.class)).X = ah0.v.y(i16, 64);
        this.B = ah0.v.y(i16, 256);
        this.K = ah0.v.y(i16, 65536);
        this.L = ah0.v.y(i16, 262144);
        this.f444244x = ah0.v.y(i16, 4096);
        if (ah0.v.y(i16, 128) && di0.b.T1 == null) {
        }
        Pattern pattern = ah0.v.f3296a;
        this.L5 = ah0.v.y(i16, 2097152);
    }

    public final LiveMutableData T3() {
        return this.A1;
    }

    public final boolean T4() {
        return this.X1 == 1;
    }

    public final void T5(z61 z61Var) {
        Object objG;
        StringBuilder sb6 = new StringBuilder("set-joinLiveVisibleInfo = ");
        if (z61Var == null || (objG = ah0.b0.g(z61Var)) == null) {
            objG = "null";
        }
        sb6.append(objG);
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, sb6.toString(), null);
        this.f444154g6 = z61Var;
    }

    public final void T6(Integer num) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "join live enableComment:" + num, null);
        if (num != null) {
            num.intValue();
            if (num.intValue() == 1) {
                this.f444226u = true;
            } else if (num.intValue() == 0) {
                this.f444226u = false;
            }
        }
    }

    public final zx2 U3() {
        ay2 ay2Var;
        LinkedList list;
        ay2 ay2Var2 = (ay2) k12.b.f285577e.u1().e().getCustom(11);
        Object obj = null;
        String strL = x8.l(ay2Var2 != null ? ay2Var2.toByteArray() : null);
        if (x8.K0(strL)) {
            ay2Var = null;
        } else {
            ay2Var = new ay2();
            try {
                ay2Var.parseFrom(x8.h(strL));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                ay2Var = null;
            }
            if (ay2Var != null) {
                ld2.g2.f297647a.e(ay2Var, this.f444143f + "_getcur");
            }
        }
        String string = ay2Var != null ? ay2Var.getString(2) : null;
        if (string == null || ay2Var == null || (list = ay2Var.getList(0)) == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (kotlin.jvm.internal.o.b(((zx2) next).getString(0), string)) {
                obj = next;
                break;
            }
        }
        return (zx2) obj;
    }

    public final boolean U4() {
        return this.f444255y3;
    }

    public final void U5(ay2 ay2Var) {
        this.f444119a3 = ay2Var;
    }

    public final void U6(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "join live risk ctrl comment:" + i16 + ", " + str, null);
        if (i16 != 0) {
            this.f444214s = false;
            this.f444220t = str;
        }
    }

    public final long V3() {
        return this.f444259z1;
    }

    public final boolean V4() {
        return this.f444248x3;
    }

    public final void V6(cr1 info, boolean z16, di5.p callback) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(callback, "callback");
        ah0.v.V(new u0(this, info, z16, callback));
    }

    public final boolean W3() {
        return this.K;
    }

    public final boolean W4() {
        return this.X1 == 2;
    }

    public final void W5(ok1 ok1Var) {
        boolean z16 = false;
        if (ok1Var != null && ok1Var.getInteger(0) == 3) {
            z16 = true;
        }
        this.F2 = z16;
        StringBuilder sb6 = new StringBuilder("update lastGameTeamInfo ");
        sb6.append(ah0.b0.g(ok1Var == null ? "" : ok1Var));
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, sb6.toString(), null);
        this.C2 = ok1Var;
    }

    public final void W6(String desc, String str) {
        FinderObjectDesc objectDesc;
        kotlin.jvm.internal.o.g(desc, "desc");
        ((v0) business(v0.class)).L1 = desc;
        ((v0) business(v0.class)).M1 = str;
        FinderObject finderObject = ((v0) business(v0.class)).f444180m;
        ji1 liveDesc = null;
        FinderObjectDesc objectDesc2 = finderObject != null ? finderObject.getObjectDesc() : null;
        if (objectDesc2 != null) {
            objectDesc2.setDescription(desc);
        }
        FinderObject finderObject2 = ((v0) business(v0.class)).f444180m;
        if (finderObject2 != null && (objectDesc = finderObject2.getObjectDesc()) != null) {
            liveDesc = objectDesc.getLiveDesc();
        }
        if (liveDesc != null) {
            liveDesc.set(1, str);
        }
        R6();
    }

    public final boolean X3() {
        return this.f444192o3;
    }

    public final void X5(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "lastRotationFromSensor: " + i16, null);
        this.f444181m2 = i16;
    }

    public final boolean Y3() {
        return this.f444256y4 == 1;
    }

    public final kotlinx.coroutines.flow.i2 Y4() {
        return this.R;
    }

    public final void Y5(FinderObject finderObject) {
        jp1 liveInfo;
        jp1 liveInfo2;
        hu1 hu1Var;
        jp1 liveInfo3;
        or0 or0Var;
        jp1 liveInfo4;
        or0 or0Var2;
        jp1 liveInfo5;
        or0 or0Var3;
        jp1 liveInfo6;
        jp1 liveInfo7;
        hu1 hu1Var2;
        jp1 liveInfo8;
        jp1 liveInfo9;
        jp1 liveInfo10;
        or0 or0Var4;
        jp1 liveInfo11;
        this.f444180m = finderObject;
        StringBuilder sb6 = new StringBuilder("#liveFinderObject set liveInfo.live_flag=");
        String strI = null;
        sb6.append((finderObject == null || (liveInfo11 = finderObject.getLiveInfo()) == null) ? null : Integer.valueOf(liveInfo11.getInteger(37)));
        sb6.append(" liveInfo.biz_info.username=");
        boolean z16 = true;
        sb6.append((finderObject == null || (liveInfo10 = finderObject.getLiveInfo()) == null || (or0Var4 = (or0) liveInfo10.getCustom(40)) == null) ? null : or0Var4.getString(1));
        sb6.append(' ');
        qd2.a aVar = qd2.a.f335566a;
        sb6.append(aVar.l((finderObject == null || (liveInfo9 = finderObject.getLiveInfo()) == null) ? null : (ay1) liveInfo9.getCustom(28)));
        sb6.append(",objectId=");
        sb6.append(ah0.v.t(finderObject != null ? finderObject.getId() : 0L));
        sb6.append(", nonceId=");
        sb6.append(finderObject != null ? finderObject.getObjectNonceId() : null);
        sb6.append(", liveId=");
        sb6.append((finderObject == null || (liveInfo8 = finderObject.getLiveInfo()) == null) ? null : Long.valueOf(liveInfo8.getLong(0)));
        sb6.append(", liveMode: ");
        sb6.append((finderObject == null || (liveInfo7 = finderObject.getLiveInfo()) == null || (hu1Var2 = (hu1) liveInfo7.getCustom(73)) == null) ? null : Integer.valueOf(hu1Var2.getInteger(0)));
        String string = sb6.toString();
        String str = this.f444143f;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        if (ah0.v.y((finderObject == null || (liveInfo6 = finderObject.getLiveInfo()) == null) ? 0 : liveInfo6.getInteger(37), 64)) {
            ((d) business(d.class)).C3((finderObject == null || (liveInfo5 = finderObject.getLiveInfo()) == null || (or0Var3 = (or0) liveInfo5.getCustom(40)) == null) ? null : or0Var3.getString(1), (finderObject == null || (liveInfo4 = finderObject.getLiveInfo()) == null || (or0Var2 = (or0) liveInfo4.getCustom(40)) == null) ? null : or0Var2.getString(0), (finderObject == null || (liveInfo3 = finderObject.getLiveInfo()) == null || (or0Var = (or0) liveInfo3.getCustom(40)) == null) ? 0 : or0Var.getInteger(2));
        }
        if (finderObject != null && (liveInfo2 = finderObject.getLiveInfo()) != null && (hu1Var = (hu1) liveInfo2.getCustom(73)) != null) {
            ((x0) business(x0.class)).Y3(hu1Var);
        }
        if (finderObject != null && (liveInfo = finderObject.getLiveInfo()) != null) {
            strI = qd2.a.i(aVar, liveInfo, String.valueOf(str), false, 2, null);
        }
        if (strI != null && strI.length() != 0) {
            z16 = false;
        }
        if (z16) {
            R6();
        }
    }

    public final void Y6(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "updateLocalAnchorStatus anchorStatusFlag: " + j16, null);
        k12.b bVar = k12.b.f285577e;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        q12.c cVar = new q12.c(np2.c.e(context));
        du0 du0Var = cVar.field_liveInfo;
        if (du0Var != null) {
            du0Var.set(0, Long.valueOf(j16));
        }
        bVar.P2(cVar, q12.j.f332239u);
    }

    public final boolean Z4() {
        LinkedList linkedList = this.f444155h;
        Object obj = null;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((tf1) next).getInteger(0) == 10) {
                    obj = next;
                    break;
                }
            }
            obj = (tf1) obj;
        }
        return !(obj != null) && ((Boolean) ((kotlinx.coroutines.flow.g3) this.R).getValue()).booleanValue();
    }

    public final void Z5(boolean z16) {
        String str = this.f444143f;
        StringBuilder sb6 = new StringBuilder("liveFinish:");
        sb6.append(this.f444239w1);
        sb6.append(",value:");
        sb6.append(z16);
        sb6.append(",liveId:");
        jp1 jp1Var = ((x0) business(x0.class)).f444317q;
        sb6.append(jp1Var != null ? Long.valueOf(jp1Var.getLong(0)) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        this.f444239w1 = z16;
    }

    public final void Z6(long j16) {
        k12.b bVar = k12.b.f285577e;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        q12.c cVar = new q12.c(np2.c.e(context));
        du0 du0Var = cVar.field_liveInfo;
        if (du0Var != null) {
            du0Var.set(1, Integer.valueOf((int) j16));
        }
        bVar.P2(cVar, q12.j.f332239u);
        if (((x0) business(x0.class)).M3()) {
            ((g2) business(g2.class)).f443793o = ah0.v.y((int) j16, 16);
        } else {
            ((v0) business(v0.class)).f444227u1 = ah0.v.y((int) j16, 16);
        }
    }

    public final boolean a4() {
        return this.f444139e3 == 1;
    }

    public final boolean a5() {
        kotlin.jvm.internal.o.f(((d4) business(d4.class)).f443706s, "<get-anchorPkMicUserList>(...)");
        if (!r1.isEmpty()) {
            return true;
        }
        List list = ((d4) business(d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
        return list.isEmpty() ^ true;
    }

    public final void a6(long j16) {
        this.H1 = j16;
    }

    public final boolean a7() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "validVideoSize videoWidth:" + this.f444162i2 + ",videoHeight:" + this.f444167j2, null);
        return this.f444162i2 > 0 && this.f444167j2 > 0;
    }

    public final boolean b4() {
        return this.f444145f3;
    }

    public final void b6(dk1 dk1Var) {
        this.G2 = dk1Var;
    }

    public final boolean c4() {
        LinkedList linkedList = this.U3.f422782a;
        return !(linkedList == null || linkedList.isEmpty());
    }

    public final boolean c5() {
        return this.V1 == 1;
    }

    public final void c6(boolean z16) {
        if (this.f444123b2 != z16) {
            com.tencent.mm.sdk.platformtools.m2.o(this.f444143f, "liveMsgSwitch", new Object[0]);
        }
        this.f444123b2 = z16;
    }

    public final LiveMutableData d4() {
        return this.H2;
    }

    public final boolean d5() {
        vh0.g gVar;
        vh0.i iVar = ((x0) business(x0.class)).f444319s;
        return (iVar == null || (gVar = iVar.f381704b) == null || gVar.f381692l != 1) ? false : true;
    }

    public final void d6(boolean z16) {
        this.A3 = z16;
    }

    public final gk1 e4() {
        return this.f444216s2;
    }

    public final boolean e5() {
        nl nlVar = nl.f420402a;
        return (((Number) ((o32.g) ((oh5.n) nl.K3).getValue()).p()).intValue() == 1) && this.f444179l5 == 1;
    }

    public final jy2 f4() {
        tx2 tx2Var;
        LinkedList list;
        Object next;
        gk1 gk1Var = this.f444216s2;
        if (gk1Var == null || (tx2Var = (tx2) gk1Var.getCustom(0)) == null || (list = tx2Var.getList(0)) == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            boolean z16 = true;
            if (((qs3) next).getInteger(1) != 7) {
                z16 = false;
            }
            if (z16) {
                break;
            }
        }
        qs3 qs3Var = (qs3) next;
        if (qs3Var != null) {
            return (jy2) qs3Var.getCustom(2);
        }
        return null;
    }

    public final LinkedList f5() {
        LinkedList linkedList;
        LinkedList<xz3> linkedList2 = this.f444160h6;
        if (linkedList2 != null) {
            linkedList = null;
            for (xz3 xz3Var : linkedList2) {
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                kotlin.jvm.internal.o.g(xz3Var, "<this>");
                xz3 xz3Var2 = new xz3();
                xz3Var2.set(0, xz3Var.getString(0));
                xz3Var2.set(1, Long.valueOf(xz3Var.getLong(1)));
                linkedList.add(xz3Var2);
            }
        } else {
            linkedList = null;
        }
        this.f444160h6 = null;
        return linkedList;
    }

    public final int g4() {
        return this.f444247x2;
    }

    public final void g5(LinkedList remoteFastCommentInfoList, boolean z16) {
        kotlin.jvm.internal.o.g(remoteFastCommentInfoList, "remoteFastCommentInfoList");
        ah0.v.V(new s0(this, remoteFastCommentInfoList));
    }

    public final void g6(boolean z16) {
        this.f444261z3 = z16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String h4() {
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderObjectDesc objectDesc2;
        ji1 liveDesc;
        jp1 liveInfo;
        FinderObject finderObject = this.f444180m;
        boolean z16 = true;
        FinderMedia finderMedia = null;
        string = null;
        string = null;
        String string = null;
        finderMedia = null;
        finderMedia = null;
        if (((finderObject == null || (liveInfo = finderObject.getLiveInfo()) == null || liveInfo.getInteger(17) != 1) ? false : true) == true) {
            FinderObject finderObject2 = this.f444180m;
            if (finderObject2 != null && (objectDesc2 = finderObject2.getObjectDesc()) != null && (liveDesc = objectDesc2.getLiveDesc()) != null) {
                string = liveDesc.getString(0);
            }
            return string == null ? "" : string;
        }
        String str = this.f444171k2;
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            if (md2.j4.f304079a.E()) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "liveCoverUrl field:" + this.f444171k2, null);
            }
            return this.f444171k2;
        }
        FinderObject finderObject3 = this.f444180m;
        if (finderObject3 != null && (objectDesc = finderObject3.getObjectDesc()) != null && (media = objectDesc.getMedia()) != null) {
            finderMedia = (FinderMedia) ph5.n0.X(media);
        }
        if (finderMedia == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(finderMedia.getThumbUrl());
        String thumb_url_token = finderMedia.getThumb_url_token();
        boolean z17 = x8.f182599a;
        sb6.append(thumb_url_token != null ? thumb_url_token : "");
        return sb6.toString();
    }

    public final void h5(LinkedList liveMsgRedPacketInfoList, boolean z16) {
        kotlin.jvm.internal.o.g(liveMsgRedPacketInfoList, "liveMsgRedPacketInfoList");
        ah0.v.V(new t0(this, liveMsgRedPacketInfoList, z16));
    }

    public final void h6(boolean z16) {
        this.f444255y3 = z16;
    }

    public final FinderObject i4() {
        return this.f444180m;
    }

    public final void i5(xd2.p pVar) {
        Object next;
        if (pVar != null) {
            List list = ((d4) business(d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (x8.D0(pVar.f422719a, ((xd2.p) next).f422719a)) {
                            break;
                        }
                    }
                }
            }
            if (next == null) {
                pVar.f422744z = 0L;
                Map map = ((p2) business(p2.class)).A;
                String str = pVar.f422721c;
                if (str == null) {
                    str = "";
                }
                map.remove(str);
                ((d4) business(d4.class)).f443714w.add(pVar);
                com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "safeAddAudienceMicUser: " + pVar + ", size:" + ((d4) business(d4.class)).f443714w.size() + ' ' + j00.o.f275256a.b(), null);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "safeAddAudienceMicUser return, user = " + pVar, null);
    }

    public final void i6(boolean z16) {
        this.f444248x3 = z16;
    }

    public final int j4() {
        if (th0.q.Q1 != null) {
            return 1;
        }
        if (di0.b.T1 != null) {
            return 1;
        }
        return ((v0) business(v0.class)).Q ? 3 : 2;
    }

    public final int j5() {
        TRTCCloudDef.TRTCParams tRTCParams;
        vh0.i iVar = ((x0) business(x0.class)).f444319s;
        if (iVar == null || (tRTCParams = iVar.f381703a) == null) {
            return 0;
        }
        return tRTCParams.roomId;
    }

    public final void j6(iz3 iz3Var) {
        this.f444197p1 = iz3Var;
    }

    public final iz3 k4() {
        iz3 iz3Var = this.f444197p1;
        if (iz3Var != null) {
            return iz3Var;
        }
        b32.s1 s1VarB = b32.h.f11556a.b(this.f444185n);
        if (s1VarB != null) {
            return s1VarB.field_liveRoomImg;
        }
        return null;
    }

    public final String k5() {
        TRTCCloudDef.TRTCParams tRTCParams;
        vh0.i iVar = ((x0) business(x0.class)).f444319s;
        if (iVar == null || (tRTCParams = iVar.f381703a) == null) {
            return null;
        }
        return tRTCParams.userId;
    }

    public final void k6(boolean z16) {
        this.B = z16;
    }

    public final boolean l4() {
        return this.B;
    }

    public final void l5(FinderJumpInfo finderJumpInfo) {
        this.W = finderJumpInfo;
    }

    public final void l6(int i16) {
        this.X1 = i16;
        MMCrashReportContents.F.e(Boolean.valueOf(i16 == 3));
        MMBugReportContents.f50582k.f50788q.e(Boolean.valueOf(i16 == 3));
    }

    public final int m4() {
        if (md2.j4.f304079a.E()) {
            nl nlVar = nl.f420402a;
            oh5.g gVar = nl.f420401J;
            if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() != 0) {
                return ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue();
            }
        }
        return ((x0) business(x0.class)).M3() ? ((g2) business(g2.class)).f443789h.getInteger(1) : this.S3.getInteger(1);
    }

    public final void m5(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "setAnchorPauseStartTime:" + j16, null);
        this.J4 = j16;
    }

    public final Bitmap n4() {
        return this.A4;
    }

    public final void n5(int i16) {
        if (P4()) {
            this.f444202q = i16;
        }
        this.f444195p = i16;
        F3();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.rv1 o4() {
        /*
            r8 = this;
            wq4.rv1 r0 = r8.V4
            r1 = 0
            if (r0 == 0) goto L8e
            java.lang.Class<zd2.z0> r2 = zd2.z0.class
            androidx.lifecycle.c1 r2 = r8.business(r2)
            zd2.z0 r2 = (zd2.z0) r2
            kotlinx.coroutines.flow.i2 r2 = r2.f444372s
            r3 = 14
            int r4 = r0.getInteger(r3)
            r5 = 8
            r6 = 0
            r7 = 1
            if (r4 != r7) goto L2d
            r4 = r2
            kotlinx.coroutines.flow.g3 r4 = (kotlinx.coroutines.flow.g3) r4
            java.lang.Object r4 = r4.getValue()
            zd2.q6 r4 = (zd2.q6) r4
            int r4 = r4.f444032e
            if (r4 != r5) goto L2a
            r4 = r7
            goto L2b
        L2a:
            r4 = r6
        L2b:
            if (r4 == 0) goto L8c
        L2d:
            int r3 = r0.getInteger(r3)
            if (r3 != 0) goto L8d
            kotlinx.coroutines.flow.g3 r2 = (kotlinx.coroutines.flow.g3) r2
            java.lang.Object r3 = r2.getValue()
            zd2.q6 r3 = (zd2.q6) r3
            int r3 = r3.f444032e
            if (r3 != r5) goto L41
            r3 = r7
            goto L42
        L41:
            r3 = r6
        L42:
            if (r3 != 0) goto L8c
            java.lang.Object r3 = r2.getValue()
            zd2.q6 r3 = (zd2.q6) r3
            boolean r3 = r3.d()
            r4 = 10
            if (r3 == 0) goto L65
            com.tencent.mm.protobuf.f r3 = r0.getCustom(r4)
            wq4.xu4 r3 = (wq4.xu4) r3
            if (r3 == 0) goto L62
            boolean r3 = r3.getBoolean(r6)
            if (r3 != r7) goto L62
            r3 = r7
            goto L63
        L62:
            r3 = r6
        L63:
            if (r3 == 0) goto L8c
        L65:
            java.lang.Object r3 = r2.getValue()
            zd2.q6 r3 = (zd2.q6) r3
            boolean r3 = r3.d()
            if (r3 != 0) goto L82
            com.tencent.mm.protobuf.f r3 = r0.getCustom(r4)
            wq4.xu4 r3 = (wq4.xu4) r3
            if (r3 == 0) goto L80
            boolean r3 = r3.getBoolean(r6)
            if (r3 != r7) goto L80
            r6 = r7
        L80:
            if (r6 != 0) goto L8c
        L82:
            java.lang.Object r2 = r2.getValue()
            zd2.q6 r2 = (zd2.q6) r2
            int r2 = r2.f444033f
            if (r2 != r7) goto L8d
        L8c:
            r0 = r1
        L8d:
            r1 = r0
        L8e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.v0.o4():wq4.rv1");
    }

    public final void o5(FinderJumpInfo finderJumpInfo) {
        this.M2 = finderJumpInfo;
    }

    public final void o6(a72 a72Var) {
        this.R3 = a72Var;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "reset22", null);
        kotlinx.coroutines.q2 q2Var = this.f444231u5;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.O3 = false;
        this.I5 = false;
        this.f444215s1 = null;
        this.f444231u5 = null;
        this.M3 = null;
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_VISITOR_HARDCODE_ROLE_INT_SYNC, 0);
        this.N3 = null;
        this.f444219s5 = false;
        this.f444197p1 = null;
        q5(null);
        this.Z2 = true;
        ld2.e1 e1Var = (ld2.e1) this.f444149g;
        String str = e1Var.f297605k;
        StringBuilder sb6 = new StringBuilder("clear observer ");
        sb6.append(md2.j4.f304079a.E() ? com.tencent.mm.sdk.platformtools.c4.b(true) : "");
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        synchronized (e1Var.f297596b) {
            e1Var.f297595a.clear();
        }
        synchronized (e1Var.f297596b) {
            e1Var.f297601g.clear();
        }
        ((CopyOnWriteArraySet) e1Var.f297597c).clear();
        kotlinx.coroutines.l.d(e1Var.f297600f, null, null, new ld2.y0(e1Var, null), 3, null);
        this.P4 = false;
        this.f444161i = null;
        Y5(null);
        this.f444227u1 = false;
        this.f444185n = "";
        this.f444190o = 0L;
        n5(0);
        this.f444208r = 0L;
        this.f444214s = true;
        this.f444220t = null;
        this.f444226u = true;
        this.f444232v = true;
        this.f444244x = false;
        this.f444251y = false;
        this.f444258z = false;
        this.B = true;
        this.C = true;
        this.K = false;
        this.L = false;
        Z5(false);
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "liveManualClose set:false", null);
        this.f444246x1 = false;
        this.f444253y1 = 0L;
        this.C1 = false;
        this.D1 = false;
        this.E1 = true;
        this.F1 = false;
        kotlinx.coroutines.flow.i2 i2Var = this.R;
        Boolean bool = Boolean.FALSE;
        ((kotlinx.coroutines.flow.g3) i2Var).i(bool);
        this.S = false;
        this.G1 = -1;
        this.I1 = 0;
        this.J1 = 0;
        this.K1 = 0;
        this.L1 = null;
        this.M1 = null;
        this.R1.clear();
        this.S1.clear();
        this.f444120a4.clear();
        this.f444130c4 = null;
        this.f444125b4.clear();
        this.f444146f4 = null;
        this.f444152g4 = null;
        this.f444158h4 = null;
        this.f444135d4.clear();
        this.f444140e4.clear();
        this.H1 = -1L;
        this.f444198p2 = 0;
        this.D5.postValue(null);
        this.Z = 0;
        ((ArrayList) this.f444221t1).clear();
        D6(-1);
        ((ArrayList) this.f444175l1).clear();
        this.W1 = 0;
        l6(0);
        this.Y1 = 0;
        this.Z1 = 0;
        this.f444138e2 = new xd2.i(null, null, null);
        this.f444144f2 = 0L;
        this.f444150g2 = null;
        this.f444156h2 = 0;
        this.f444162i2 = 0;
        this.f444167j2 = 0;
        this.Q1 = 0L;
        this.f444171k2 = "";
        L6(0L);
        X5(-1);
        J5(false);
        this.f444216s2 = null;
        this.f444247x2 = 0;
        this.f444240w2 = "";
        this.B2 = false;
        W5(null);
        q6(false);
        this.E2 = false;
        this.G5.clear();
        this.G2 = null;
        this.I2 = null;
        this.J2 = 0L;
        this.K2 = 0L;
        this.L2 = false;
        this.M2 = null;
        this.N2 = false;
        this.f444119a3 = null;
        this.S2 = "";
        this.T2 = "";
        this.U2.clear();
        this.V2.clear();
        this.W2 = null;
        this.X2.clear();
        this.f444139e3 = -1;
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "set enableGift:false", null);
        this.f444145f3 = false;
        this.f444124b3 = false;
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "set enableVisitorGiftSwitch:false", null);
        this.f444151g3 = false;
        this.f444157h3 = true;
        t5(0L);
        this.f444235v3 = null;
        this.f444177l3 = false;
        this.f444187n3 = false;
        this.f444192o3 = false;
        this.M = null;
        this.f444182m3 = false;
        this.f444172k3 = false;
        this.f444199p3 = false;
        this.f444205q3 = false;
        this.f444211r3 = false;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.f444248x3 = false;
        this.f444255y3 = false;
        this.B3 = 2;
        z6("");
        this.C3 = true;
        this.D3 = true;
        this.I3 = new k91();
        this.K3.clear();
        this.J3 = 4;
        this.L3 = Long.MIN_VALUE;
        this.Q3 = false;
        this.P3 = null;
        this.S3 = new cs1();
        this.V3.clear();
        this.W3.clear();
        this.U3 = new xd2.y(null, null, 3, null);
        this.Y3.clear();
        this.f444164i4 = 0;
        this.f444169j4 = 0;
        this.F3.clear();
        this.f444191o2.clear();
        this.R3 = null;
        this.f444178l4 = 0;
        this.f444183m4 = 0;
        this.f444206q4 = false;
        this.f444212r4.clear();
        this.f444218s4.clear();
        this.f444224t4.clear();
        this.f444236v4 = new qb2.p();
        this.f444148f6 = 0;
        this.O5 = null;
        this.P5 = false;
        this.Q5 = false;
        this.W5.postValue("");
        this.R5.postValue(bool);
        this.S5 = null;
        this.X5 = "";
        this.f444249x4 = false;
        z5(-1);
        this.A4 = null;
        this.B4 = null;
        this.C4 = false;
        this.f444173k4.set(0, 0, nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x, nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y);
        this.f444188n4 = false;
        this.f444230u4 = null;
        p6(false);
        m5(0L);
        this.K4 = 0;
        this.L4 = 0;
        this.M4 = null;
        this.N4 = null;
        this.O4 = false;
        this.Q4 = null;
        this.R4 = 0;
        this.T4 = false;
        this.S4 = false;
        this.O2 = false;
        this.P2 = false;
        this.R2 = null;
        this.Q2 = null;
        this.U4 = null;
        this.W4 = null;
        this.V4 = null;
        this.Z4.clear();
        this.f444121a5.clear();
        this.f444131c5.clear();
        this.f444126b5 = null;
        this.D4.clear();
        this.F4 = true;
        this.f444136d5 = null;
        n0 n0Var = this.f444223t3;
        n0Var.f443947a = false;
        n0Var.f443948b.clear();
        n0Var.f443949c = null;
        n0Var.f443950d = 0;
        n0Var.f443951e = 0;
        this.f444170j5 = false;
        this.f444174k5 = new oh5.l(0, 0);
        this.f444179l5 = 0;
        yb0.x2 x2Var = (yb0.x2) bv4.n0.c(yb0.x2.class);
        if (x2Var != null) {
            ((xb0.h3) x2Var).da(this.f444153g5);
        }
        this.f444229u3 = null;
        this.f444233v1 = null;
        H6(0L);
        I6(0L);
        this.f444160h6 = null;
        this.f444166i6 = 0L;
        K5("");
        this.f444134d3 = new androidx.lifecycle.j0();
        this.f444129c3 = new androidx.lifecycle.j0(Boolean.valueOf(ah0.v.y((int) b32.h.f11556a.e().field_liveSwitchFlag, 32768)));
        this.B1 = 0L;
        if (!this.Q) {
            D4();
        }
        this.X4 = null;
        this.f444202q = -1;
        this.K5 = null;
        this.f444222t2 = null;
        this.f444228u2 = null;
        this.f444234v2 = 0;
        v6(null);
        T5(null);
        this.L5 = false;
        this.M5 = null;
        this.G3.clear();
        this.H3.clear();
    }

    public final FinderJumpInfo p4() {
        if (I3()) {
            return this.T5;
        }
        ik1 ik1Var = this.U5;
        if (ik1Var != null) {
            return (FinderJumpInfo) ik1Var.getCustom(1);
        }
        return null;
    }

    public final void p5(boolean z16) {
        this.Q = z16;
    }

    public final void p6(boolean z16) {
        this.G4 = z16;
        ((kotlinx.coroutines.flow.g3) this.H4).i(Boolean.valueOf(z16));
    }

    public final String q4() {
        com.tencent.mm.sdk.platformtools.m2.j("preferredShowNickname", "preferredShowNickname = " + this.M3, null);
        return this.M3;
    }

    public final void q5(LinkedList linkedList) {
        String string;
        Object next;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                string = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((tf1) next).getInteger(0) == 4) {
                        break;
                    }
                }
            }
            tf1 tf1Var = (tf1) next;
            if (tf1Var != null) {
                String string2 = tf1Var.getString(4);
                if (string2 == null) {
                    oj1 oj1Var = ((f2) business(f2.class)).f443767g;
                    if (oj1Var != null) {
                        string = oj1Var.getString(0);
                    }
                } else {
                    string = string2;
                }
                tf1Var.set(4, string);
            }
        }
        nl nlVar = nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) nl.P).getValue()).p()).intValue() == 1 && linkedList != null) {
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                tf1 tf1Var2 = (tf1) it5.next();
                if (tf1Var2.getInteger(0) == 2) {
                    tf1Var2.set(2, 70);
                }
            }
        }
        f444116j6.c(this.f444155h, linkedList);
        this.f444155h = linkedList;
    }

    public final void q6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.o(this.f444143f, "passEmptyOpenId set " + z16, new Object[0]);
        this.D2 = z16;
    }

    public final boolean r4() {
        return this.D1;
    }

    public final void r5(boolean z16) {
        this.N2 = z16;
    }

    public final void r6(LinkedList linkedList) {
        this.N = linkedList;
    }

    public final int s4() {
        int i16 = this.f444241w3;
        return i16 > 0 ? i16 : ((x0) business(x0.class)).f444317q.getInteger(21);
    }

    public final void s5(FinderJumpInfo finderJumpInfo) {
        this.Y = finderJumpInfo;
    }

    public final void s6(hk1 hk1Var) {
        this.S5 = hk1Var;
    }

    public final String t4() {
        TRTCCloudDef.TRTCParams tRTCParams;
        TRTCCloudDef.TRTCParams tRTCParams2;
        StringBuilder sb6 = new StringBuilder("appId:");
        vh0.i iVar = ((x0) business(x0.class)).f444319s;
        Integer numValueOf = null;
        sb6.append((iVar == null || (tRTCParams2 = iVar.f381703a) == null) ? null : Integer.valueOf(tRTCParams2.sdkAppId));
        sb6.append("\nroomId:");
        vh0.i iVar2 = ((x0) business(x0.class)).f444319s;
        if (iVar2 != null && (tRTCParams = iVar2.f381703a) != null) {
            numValueOf = Integer.valueOf(tRTCParams.roomId);
        }
        sb6.append(numValueOf);
        sb6.append('\n');
        return sb6.toString();
    }

    public final void t5(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "set curBalance:" + j16, null);
        this.f444163i3 = j16;
    }

    public String toString() {
        return z4();
    }

    public final int u4() {
        return this.W1;
    }

    public final void u5(long j16) {
        this.f444259z1 = j16;
    }

    public final void u6(ik1 ik1Var) {
        LinkedList list;
        StringBuilder sb6 = new StringBuilder("playTogetherJumpInfoOnNormalLive set, tagIdList =  ");
        sb6.append((ik1Var == null || (list = ik1Var.getList(0)) == null) ? null : ph5.n0.e0(list, "|", null, null, 0, null, r0.f444046d, 30, null));
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, sb6.toString(), null);
        this.U5 = ik1Var;
    }

    public final int v4() {
        return this.f444167j2;
    }

    public final void v5(String str) {
        this.f444238w = str;
    }

    public final void v6(FinderJumpInfo finderJumpInfo) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "playTogetherJumpInfo set to " + finderJumpInfo, null);
        if (I3()) {
            this.T5 = finderJumpInfo;
            return;
        }
        if (this.U5 == null) {
            u6(new ik1());
        }
        ik1 ik1Var = this.U5;
        if (ik1Var == null) {
            return;
        }
        ik1Var.set(1, finderJumpInfo);
    }

    public final int w4() {
        return this.f444162i2;
    }

    public final void w5(String str) {
        this.S2 = str;
    }

    public final void w6(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "set portraitUIMountTimeStamp from " + this.Z5 + " to " + j16 + '!', null);
        this.Z5 = j16;
    }

    public final k91 x4() {
        Integer num = this.N3;
        if (num != null) {
            int iIntValue = num.intValue();
            Object obj = null;
            com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "[getVisitorRole] replaceRoleType = " + iIntValue, null);
            Iterator it = this.K3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((k91) next).getInteger(2) == iIntValue) {
                    obj = next;
                    break;
                }
            }
            k91 k91Var = (k91) obj;
            if (k91Var == null) {
                k91Var = this.I3;
            }
            if (k91Var != null) {
                return k91Var;
            }
        }
        return this.I3;
    }

    public final void x5(boolean z16) {
        this.K = z16;
    }

    public final void x6(ux1 ux1Var) {
        StringBuilder sb6 = new StringBuilder("FinderLivePromotionEntrance set, value miniapp:");
        sb6.append((ux1Var != null ? (a71) ux1Var.getCustom(0) : null) != null);
        sb6.append(", liteapp:");
        sb6.append((ux1Var != null ? (FinderJumpInfo) ux1Var.getCustom(1) : null) != null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, sb6.toString(), null);
        this.U = ux1Var;
    }

    public final void y5(boolean z16) {
        this.f444192o3 = z16;
    }

    public final void y6(int i16) {
        this.B3 = i16;
    }

    public final String z4() {
        StringBuilder sb6 = new StringBuilder("liveId:");
        sb6.append(((x0) business(x0.class)).f444317q.getLong(0));
        sb6.append(",objectId:");
        sb6.append(((x0) business(x0.class)).L3());
        sb6.append(", ");
        sb6.append(ah0.v.t(((x0) business(x0.class)).f444313m));
        sb6.append(",uiState:");
        sb6.append(this.W1);
        sb6.append(",liveState:");
        sb6.append(this.X1);
        sb6.append(",bindShop:");
        sb6.append("bindShop = " + ((c6) business(c6.class)).A3());
        sb6.append(",shoppingAvailable:");
        sb6.append(((c6) business(c6.class)).f443648i);
        sb6.append(",qosReport:");
        sb6.append(this.f444248x3);
        sb6.append(",qosContrl:");
        sb6.append(this.f444255y3);
        sb6.append(",qosInterval:");
        sb6.append(this.B3);
        sb6.append(",curRoleType:");
        sb6.append(x4().getInteger(2));
        return sb6.toString();
    }

    public final void z5(int i16) {
        if (i16 != this.f444256y4) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f444143f, "[commentHeightChange] enableAudioModeFlag change to:" + i16, null);
            ((t4) business(t4.class)).A.postValue(null);
            this.f444262z4.postValue(Integer.valueOf(i16));
        }
        this.f444256y4 = i16;
    }

    public final void z6(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        sf2.j5 j5Var = ((c6) business(c6.class)).f443668w;
        if (!(j5Var instanceof qd2.m0)) {
            j5Var = null;
        }
        if (j5Var != null) {
            ((qd2.m0) j5Var).f335606v.set(17, value);
        }
        this.E3 = value;
    }
}
