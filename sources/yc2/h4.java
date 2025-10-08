package yc2;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
import wq4.jp1;
import zd2.c6;

/* loaded from: classes3.dex */
public final class h4 {
    public p3 A;
    public long B;
    public String C;
    public String D;
    public String E;
    public String F;
    public final HashMap G;
    public final HashMap H;
    public x3 I;

    /* renamed from: J */
    public t1 f433938J;
    public long K;
    public long L;
    public JSONObject M;
    public int N;
    public String O;
    public int P;
    public long Q;
    public long R;
    public long S;
    public final p4 T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public final LinkedList Z;

    /* renamed from: a0 */
    public WeakReference f433940a0;

    /* renamed from: b */
    public long f433941b;

    /* renamed from: b0 */
    public d3 f433942b0;

    /* renamed from: c */
    public boolean f433943c;

    /* renamed from: c0 */
    public n3 f433944c0;

    /* renamed from: d0 */
    public final ConcurrentHashMap f433946d0;

    /* renamed from: e */
    public long f433947e;

    /* renamed from: e0 */
    public i1 f433948e0;

    /* renamed from: f */
    public boolean f433949f;

    /* renamed from: f0 */
    public long f433950f0;

    /* renamed from: g */
    public boolean f433951g;

    /* renamed from: g0 */
    public lf0.e f433952g0;

    /* renamed from: h */
    public int f433953h;

    /* renamed from: i */
    public int f433954i;

    /* renamed from: j */
    public int f433955j;

    /* renamed from: l */
    public boolean f433957l;

    /* renamed from: o */
    public boolean f433960o;

    /* renamed from: q */
    public boolean f433962q;

    /* renamed from: s */
    public long f433964s;

    /* renamed from: t */
    public boolean f433965t;

    /* renamed from: u */
    public int f433966u;

    /* renamed from: v */
    public int f433967v;

    /* renamed from: y */
    public n3 f433970y;

    /* renamed from: z */
    public String f433971z;

    /* renamed from: a */
    public String f433939a = "";

    /* renamed from: d */
    public String f433945d = "";

    /* renamed from: k */
    public final ArrayList f433956k = new ArrayList();

    /* renamed from: m */
    public final ArrayList f433958m = new ArrayList();

    /* renamed from: n */
    public String f433959n = "";

    /* renamed from: p */
    public n2 f433961p = n2.f434156e;

    /* renamed from: r */
    public j2 f433963r = j2.f434048f;

    /* renamed from: w */
    public String f433968w = "";

    /* renamed from: x */
    public String f433969x = "";

    public h4() {
        n3 n3Var = n3.f434160e;
        this.f433970y = n3Var;
        this.f433971z = "";
        this.A = p3.f434244e;
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        oh5.l lVar = new oh5.l("com.tencent.mm.plugin.finder.feed.ui.FinderProfileTimeLineUI", "1");
        oh5.l lVar2 = new oh5.l("FinderProfileTimeLineUI", "1");
        oh5.l lVar3 = new oh5.l("com.tencent.mm.plugin.finder.feed.ui.FinderLbsStreamListUI", "16");
        oh5.l lVar4 = new oh5.l("FinderLbsStreamListUI", "16");
        oh5.l lVar5 = new oh5.l("com.tencent.mm.plugin.finder.ui.FinderFollowListUI", "12");
        oh5.l lVar6 = new oh5.l("FinderFollowListUI", "12");
        oh5.l lVar7 = new oh5.l("com.tencent.mm.plugin.finder.feed.ui.FinderTopicTimelineUI", "27");
        oh5.l lVar8 = new oh5.l("FinderTopicTimelineUI", "27");
        oh5.l lVar9 = new oh5.l("com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI", "25");
        oh5.l lVar10 = new oh5.l("FinderShareFeedRelUI", "25");
        oh5.l lVar11 = new oh5.l("com.tencent.mm.plugin.finder.ui.FinderLikedFeedUI", "2");
        oh5.l lVar12 = new oh5.l("FinderLikedFeedUI", "2");
        oh5.l lVar13 = new oh5.l("com.tencent.mm.plugin.finder.feed.ui.FinderFavTimelineUI", "21");
        oh5.l lVar14 = new oh5.l("FinderFavTimelineUI", "21");
        oh5.l lVar15 = new oh5.l("com.tencent.mm.plugin.finder.feed.ui.FinderFeedRelatedTimelineUI", "40");
        oh5.l lVar16 = new oh5.l("FinderFeedRelatedTimelineUI", "40");
        oh5.l lVar17 = new oh5.l("com.tencent.mm.plugin.finder.search.FinderMixSearchUI", "23");
        oh5.l lVar18 = new oh5.l("FinderMixSearchUI", "23");
        m1 m1Var = m1.f434097d;
        this.G = ph5.c1.h(lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, lVar9, lVar10, lVar11, lVar12, lVar13, lVar14, lVar15, lVar16, lVar17, lVar18, new oh5.l("com.tencent.mm.plugin.finder.search.FinderContactSearchUI", "temp_3"), new oh5.l("FinderContactSearchUI", "temp_3"), new oh5.l("com.tencent.mm.plugin.finder.search.FinderFeedSearchUI", "6"), new oh5.l("FinderFeedSearchUI", "6"), new oh5.l("com.tencent.mm.plugin.finder.feed.ui.FinderAllTimelineUI", "280"), new oh5.l("com.tencent.mm.plugin.finder.ui.FinderMsgFeedDetailUI", "5"));
        this.H = ph5.c1.h(new oh5.l("com.tencent.mm.plugin.finder.ui.fragment.FinderFollowTabFragment", "17"), new oh5.l("FinderFollowTabFragment", "17"), new oh5.l("com.tencent.mm.plugin.finder.ui.fragment.FinderFriendTabFragment", "18"), new oh5.l("FinderFriendTabFragment", "18"), new oh5.l("com.tencent.mm.plugin.finder.ui.fragment.FinderMachineTabFragment", "20"), new oh5.l("FinderMachineTabFragment", "20"));
        this.I = x3.f434688f;
        this.f433938J = t1.f434530h;
        this.L = 1L;
        o1 o1Var = o1.f434185e;
        this.P = 0;
        this.T = new p4(null, null, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, 0L, 0L, null, 33554431, null);
        this.Z = new LinkedList();
        this.f433942b0 = d3.f433830e;
        this.f433944c0 = n3Var;
        this.f433946d0 = new ConcurrentHashMap();
        this.f433948e0 = i1.f433975e;
        this.f433952g0 = new lf0.e();
    }

    public static void o(h4 h4Var, u1 u1Var, int i16, String str, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            x3 x3Var = x3.f434687e;
            i16 = 0;
        }
        if ((i17 & 4) != 0) {
            str = "";
        }
        h4Var.n(u1Var, i16, str);
    }

    public final void a(String key, String str) {
        kotlin.jvm.internal.o.g(key, "key");
        ConcurrentHashMap concurrentHashMap = this.f433946d0;
        if (str == null) {
            str = "";
        }
        concurrentHashMap.put(key, str);
    }

    public final String b() {
        tb2.e eVar = tb2.e.f363001m;
        long j16 = eVar != null ? ((zd2.x0) eVar.a(zd2.x0.class)).f444313m : 0L;
        if (j16 == 0) {
            return this.T.f434249b;
        }
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strS = fx1.b.s(j16);
        kotlin.jvm.internal.o.d(strS);
        return strS;
    }

    public final String c() {
        jp1 jp1Var;
        tb2.e eVar = tb2.e.f363001m;
        long j16 = (eVar == null || (jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) ? -1L : jp1Var.getLong(0);
        if (j16 == -1) {
            return this.T.f434248a;
        }
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strS = fx1.b.s(j16);
        kotlin.jvm.internal.o.d(strS);
        return strS;
    }

    public final String d() throws UnsupportedEncodingException {
        String description;
        FinderObjectDesc finderObjectDesc;
        tb2.e eVar = tb2.e.f363001m;
        if (eVar == null || (finderObjectDesc = ((zd2.x0) eVar.a(zd2.x0.class)).f444320t) == null || (description = finderObjectDesc.getDescription()) == null) {
            description = "";
        }
        String strB = eo.r0.b(description, rv.f32703b);
        kotlin.jvm.internal.o.f(strB, "encode(...)");
        return strB;
    }

    public final long e(String str, long j16) {
        boolean zB;
        boolean zB2;
        boolean zB3;
        boolean zB4;
        boolean zB5;
        m1 m1Var = m1.f434097d;
        boolean zB6 = true;
        if (kotlin.jvm.internal.o.b(str, "temp_11")) {
            zB = true;
        } else {
            m1 m1Var2 = m1.f434097d;
            zB = kotlin.jvm.internal.o.b(str, "temp_15");
        }
        if (zB) {
            zB2 = true;
        } else {
            m1 m1Var3 = m1.f434097d;
            zB2 = kotlin.jvm.internal.o.b(str, "temp_16");
        }
        if (zB2) {
            zB3 = true;
        } else {
            k2[] k2VarArr = k2.f434062d;
            zB3 = kotlin.jvm.internal.o.b(str, "5");
        }
        if (zB3) {
            zB4 = true;
        } else {
            k2[] k2VarArr2 = k2.f434062d;
            zB4 = kotlin.jvm.internal.o.b(str, "6");
        }
        if (zB4) {
            zB5 = true;
        } else {
            k2[] k2VarArr3 = k2.f434062d;
            zB5 = kotlin.jvm.internal.o.b(str, "15");
        }
        if (!zB5) {
            k2[] k2VarArr4 = k2.f434062d;
            zB6 = kotlin.jvm.internal.o.b(str, "7");
        }
        if (zB6) {
            x3 x3Var = x3.f434687e;
            return 5;
        }
        k2[] k2VarArr5 = k2.f434062d;
        kotlin.jvm.internal.o.b(str, "9");
        return j16;
    }

    public final String f() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return np2.c.e(context);
    }

    public final p4 g() {
        return this.T;
    }

    public final String h() {
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        return strYa == null ? "" : strYa;
    }

    public final String i() {
        tb2.e eVar = tb2.e.f363001m;
        String str = eVar != null ? ((c6) eVar.a(c6.class)).A : null;
        if (TextUtils.isEmpty(str)) {
            str = this.f433945d;
        }
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.LiveReportConfig", "get shopAppid=" + str, null);
        return str == null ? "" : str;
    }

    public final boolean j() {
        return this.V;
    }

    public final int k() {
        return j42.r.f(b32.h.f11556a.b(f())) ? 1 : 0;
    }

    public final int l(String str) {
        if (str == null) {
            return 0;
        }
        return j42.r.f(b32.h.f11556a.b(str)) ? 1 : 0;
    }

    public final void m(n3 value) {
        kotlin.jvm.internal.o.g(value, "value");
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.LiveReportConfig", "launcherSrc set : " + value, null);
        this.f433970y = value;
    }

    public final void n(u1 clickType, int i16, String commenScene) {
        kotlin.jvm.internal.o.g(clickType, "clickType");
        kotlin.jvm.internal.o.g(commenScene, "commenScene");
        x3 x3Var = x3.f434693n;
        if (i16 == 6) {
            this.I = x3Var;
        }
        switch (clickType.ordinal()) {
            case 3:
            case 4:
            case 6:
                if (!kotlin.jvm.internal.o.b(commenScene, "37") && !kotlin.jvm.internal.o.b(commenScene, String.valueOf(m1.f434098e)) && !kotlin.jvm.internal.o.b(commenScene, String.valueOf(m1.f434097d))) {
                    this.I = x3.f434688f;
                    break;
                } else {
                    this.I = x3.f434692m;
                    break;
                }
                break;
            case 5:
            case 7:
            default:
                this.I = x3.f434687e;
                break;
            case 8:
                this.I = x3.f434691i;
                break;
            case 9:
                this.I = x3.f434689g;
                break;
            case 10:
                this.I = x3.f434690h;
                break;
        }
    }

    public final void p() {
        HashMap map = this.T.f434269v;
        if (map.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Iterator it5 = ((LinkedList) ((Map.Entry) it.next()).getValue()).iterator();
            while (it5.hasNext()) {
                s0 s0Var = (s0) it5.next();
                if (!s0Var.f434492b) {
                    s0Var.f434492b = true;
                    long j16 = jCurrentTimeMillis - s0Var.f434491a;
                    if (j16 <= 0) {
                        j16 = 0;
                    }
                    s0Var.f434491a = j16;
                }
            }
        }
    }
}
