package zi2;

import ah0.v;
import bv4.n0;
import cl2.z;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import gb0.z0;
import hb0.m0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import mu0.r;
import oe2.p4;
import org.json.JSONException;
import ph5.d0;
import rg0.j1;
import wk5.i0;
import wq4.mi2;
import wq4.ni2;
import wq4.oi2;
import wq4.q04;
import wq4.v72;
import wq4.y51;

/* loaded from: classes12.dex */
public final class l {
    public static final h X = new h(null);
    public static boolean Y;
    public int A;
    public boolean B;
    public int C;
    public int D;
    public String E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J */
    public final int f445027J;
    public int K;
    public int L;
    public float M;
    public boolean N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public final CopyOnWriteArrayList T;
    public final CopyOnWriteArrayList U;
    public int V;
    public final ConcurrentHashMap W;

    /* renamed from: a */
    public final g f445028a;

    /* renamed from: b */
    public int f445029b;

    /* renamed from: c */
    public int f445030c;

    /* renamed from: d */
    public int f445031d;

    /* renamed from: e */
    public long f445032e;

    /* renamed from: f */
    public int f445033f;

    /* renamed from: g */
    public int f445034g;

    /* renamed from: h */
    public int f445035h;

    /* renamed from: i */
    public int f445036i;

    /* renamed from: j */
    public int f445037j;

    /* renamed from: k */
    public long f445038k;

    /* renamed from: l */
    public long f445039l;

    /* renamed from: m */
    public long f445040m;

    /* renamed from: n */
    public int f445041n;

    /* renamed from: o */
    public int f445042o;

    /* renamed from: p */
    public final ConcurrentHashMap f445043p;

    /* renamed from: q */
    public final ConcurrentHashMap f445044q;

    /* renamed from: r */
    public final rj.l f445045r;

    /* renamed from: s */
    public final boolean f445046s;

    /* renamed from: t */
    public boolean f445047t;

    /* renamed from: u */
    public boolean f445048u;

    /* renamed from: v */
    public boolean f445049v;

    /* renamed from: w */
    public boolean f445050w;

    /* renamed from: x */
    public boolean f445051x;

    /* renamed from: y */
    public int f445052y;

    /* renamed from: z */
    public int f445053z;

    static {
        ((z0) ((m0) n0.c(m0.class))).getClass();
        Y = r.ga(4);
    }

    public l() {
        a20 a20Var = a20.f118939a;
        this.f445028a = ((Boolean) ((o32.g) ((oh5.n) a20.Cc).getValue()).p()).booleanValue() ? new p() : new q();
        this.f445029b = 1;
        this.f445030c = 4;
        this.f445031d = fi5.d.b(30.000002f);
        this.f445032e = 2097152L;
        this.f445033f = 1;
        this.f445034g = 1;
        this.f445035h = 4;
        this.f445036i = fi5.d.b(0.0f);
        this.f445041n = 1;
        this.f445042o = 2;
        this.f445043p = new ConcurrentHashMap();
        this.f445044q = new ConcurrentHashMap();
        this.f445045r = new rj.l(300);
        this.f445046s = a20Var.p1();
        this.f445050w = true;
        this.C = -1;
        this.D = 10000;
        this.E = "";
        this.F = -1;
        this.G = -1;
        this.H = -1;
        this.f445027J = ((Number) ((oh5.n) a20.R).getValue()).intValue();
        this.T = new CopyOnWriteArrayList();
        this.U = new CopyOnWriteArrayList();
        this.W = new ConcurrentHashMap();
    }

    public final oh5.o a(String str, long j16, LinkedList linkedList, String str2) {
        Object next;
        String str3;
        Object objPrevious;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            v72 v72Var = (v72) next;
            if (i0.n(v72Var.getString(3), str, true) && ((long) v72Var.getInteger(2)) < j16) {
                break;
            }
        }
        v72 v72Var2 = (v72) next;
        if (v72Var2 == null) {
            ListIterator listIterator = linkedList.listIterator(linkedList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                if (i0.n(((v72) objPrevious).getString(3), str, true)) {
                    break;
                }
            }
            v72Var2 = (v72) objPrevious;
            if (v72Var2 == null) {
                v72Var2 = null;
            }
            str3 = "step#2";
        } else {
            str3 = "step#1";
        }
        String str4 = str2 + '.' + str3;
        StringBuilder sb6 = new StringBuilder("findSpecInternal ");
        sb6.append(str2);
        sb6.append(" reqFormat");
        sb6.append(str);
        sb6.append(" maxBitRate:");
        sb6.append(j16);
        sb6.append(" output:");
        sb6.append(v72Var2 != null ? m.c(v72Var2) : null);
        sb6.append(" step:");
        sb6.append(str4);
        sb6.append(" input:");
        ArrayList arrayList = new ArrayList(d0.q(linkedList, 10));
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            arrayList.add(m.c((v72) it5.next()));
        }
        sb6.append(arrayList);
        sb6.append(' ');
        m2.j("Finder.MediaPreloadModel", sb6.toString(), null);
        if (v72Var2 == null) {
            return null;
        }
        return new oh5.o(v72Var2, str4 + '+', Long.valueOf(this.f445038k));
    }

    public final p4 b(long j16, q04 media) throws JSONException {
        kotlin.jvm.internal.o.g(media, "media");
        long jCurrentTimeMillis = System.currentTimeMillis();
        oh5.o oVarC = c(j16, media, false, 0);
        v72 v72Var = (v72) oVarC.f319915d;
        h hVar = X;
        String string = v72Var.getString(3);
        if (string == null) {
            string = "";
        }
        p4 p4Var = new p4(media, hVar.c(v72Var.getString(0)), v72Var.getString(0), hVar.b(string), v72Var.getInteger(4), null, v72Var.getBoolean(16), v72Var, 32, null);
        this.f445045r.put(p4Var.m(), oVarC);
        StringBuilder sb6 = new StringBuilder("[findTargetMedia] feedId=");
        sb6.append(v.t(j16));
        sb6.append(" stage=");
        sb6.append((String) oVarC.f319916e);
        sb6.append(" target");
        sb6.append(m.c(v72Var));
        sb6.append(" sdrSpec=");
        LinkedList<v72> list = media.getList(15);
        kotlin.jvm.internal.o.f(list, "getSpec(...)");
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        for (v72 v72Var2 : list) {
            kotlin.jvm.internal.o.d(v72Var2);
            arrayList.add(m.c(v72Var2));
        }
        sb6.append(arrayList);
        sb6.append(" hdrSpec=");
        LinkedList<v72> list2 = media.getList(44);
        kotlin.jvm.internal.o.f(list2, "getHdr_spec(...)");
        ArrayList arrayList2 = new ArrayList(d0.q(list2, 10));
        for (v72 v72Var3 : list2) {
            kotlin.jvm.internal.o.d(v72Var3);
            arrayList2.add(m.c(v72Var3));
        }
        sb6.append(arrayList2);
        sb6.append(" hlsSpec=");
        LinkedList<y51> list3 = media.getList(43);
        kotlin.jvm.internal.o.f(list3, "getHls_spec(...)");
        ArrayList arrayList3 = new ArrayList(d0.q(list3, 10));
        for (y51 y51Var : list3) {
            kotlin.jvm.internal.o.d(y51Var);
            arrayList3.add("Spec[" + y51Var.getString(3) + ' ' + y51Var.getString(0) + ' ' + x8.e0(y51Var.getInteger(1)) + ']');
        }
        sb6.append(arrayList3);
        sb6.append(" maxBitRate:");
        sb6.append(this.f445038k);
        sb6.append(" isOverseasUser:");
        sb6.append(h.a(hVar));
        sb6.append(" Cost=");
        sb6.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb6.append(' ');
        m2.j("Finder.MediaPreloadModel", sb6.toString(), null);
        return p4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:1003:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:568:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:655:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:686:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:863:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:879:0x08d2  */
    /* JADX WARN: Removed duplicated region for block: B:892:0x097a  */
    /* JADX WARN: Removed duplicated region for block: B:894:0x098b A[PHI: r0
  0x098b: PHI (r0v68 oh5.o) = (r0v67 oh5.o), (r0v72 oh5.o) binds: [B:840:0x07f2, B:849:0x0832] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:902:0x09ab  */
    /* JADX WARN: Removed duplicated region for block: B:906:0x0a36  */
    /* JADX WARN: Removed duplicated region for block: B:912:0x0a4e  */
    /* JADX WARN: Removed duplicated region for block: B:918:0x0a7c  */
    /* JADX WARN: Removed duplicated region for block: B:919:0x0a81  */
    /* JADX WARN: Removed duplicated region for block: B:922:0x0a91  */
    /* JADX WARN: Removed duplicated region for block: B:923:0x0aa0  */
    /* JADX WARN: Removed duplicated region for block: B:925:0x0aa3  */
    /* JADX WARN: Removed duplicated region for block: B:962:0x0a49 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.o c(long r45, wq4.q04 r47, boolean r48, int r49) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2725
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zi2.l.c(long, wq4.q04, boolean, int):oh5.o");
    }

    public final int d() {
        return this.O;
    }

    public final int e() {
        return this.P;
    }

    public final int f() {
        return this.Q;
    }

    public final rj.l g() {
        return this.f445045r;
    }

    public final int h() {
        return this.K;
    }

    public final long i() {
        return this.f445038k;
    }

    public final long j() {
        return this.f445032e;
    }

    public final int k() {
        return this.f445031d;
    }

    public final int l() {
        return this.f445033f;
    }

    public final int m() {
        return this.f445052y;
    }

    public final int n() {
        return this.f445030c;
    }

    public final int o() {
        return this.f445035h;
    }

    public final int p() {
        return this.f445034g;
    }

    public final int q() {
        return this.f445029b;
    }

    public final int r(long j16) {
        int iCeil;
        if (this.f445031d <= 0) {
            this.f445031d = fi5.d.b(30.000002f);
        }
        if (j16 <= 0) {
            iCeil = this.f445031d;
        } else {
            iCeil = this.C > 0 ? (int) Math.ceil((r0 * 100.0f) / j16) : j16 < 60000 ? 100 : this.f445031d;
        }
        return Math.min(100, iCeil);
    }

    public final int s() {
        return this.f445036i;
    }

    public final int t() {
        return this.f445037j;
    }

    public final LinkedList u(LinkedList linkedList) {
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f118996db).getValue()).p()).intValue() == 0) {
            return new LinkedList();
        }
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.protobuf.f from = new v72().parseFrom(((y51) it.next()).toByteArray());
            v72 v72Var = from instanceof v72 ? (v72) from : null;
            if (v72Var != null) {
                v72Var.set(16, Boolean.TRUE);
                linkedList2.add(v72Var);
            }
        }
        return linkedList2;
    }

    public final boolean v() {
        return this.f445046s;
    }

    public final boolean w() {
        return this.f445051x;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x026d A[LOOP:0: B:90:0x0267->B:92:0x026d, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List x(s64.b r48, long r49, wq4.q04 r51, int r52) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 659
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zi2.l.x(s64.b, long, wq4.q04, int):java.util.List");
    }

    public final void y(ni2 info, HashMap feedSet) {
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(feedSet, "feedSet");
        this.f445039l = info.getLong(0);
        mi2 mi2Var = (mi2) info.getCustom(1);
        if (mi2Var != null) {
            this.f445029b = mi2Var.getInteger(0);
            this.f445030c = mi2Var.getInteger(1);
            this.f445031d = fi5.d.b(mi2Var.getFloat(3) * 100.0f);
            this.f445038k = mi2Var.getInteger(2);
            this.f445032e = mi2Var.getInteger(4);
            int integer = mi2Var.getInteger(5);
            if (1 >= integer) {
                integer = 1;
            }
            this.f445033f = integer;
            int integer2 = mi2Var.getInteger(6);
            this.f445034g = 1 < integer2 ? integer2 : 1;
            this.f445035h = mi2Var.getInteger(7);
            this.f445036i = fi5.d.b(mi2Var.getFloat(8) * 100.0f);
            this.f445037j = mi2Var.getInteger(9);
            this.f445040m = mi2Var.getInteger(10);
            this.f445041n = mi2Var.getInteger(11);
            this.f445042o = mi2Var.getInteger(12);
            this.f445052y = mi2Var.getInteger(13);
            this.f445053z = mi2Var.getInteger(14);
            this.A = mi2Var.getInteger(15);
            this.B = mi2Var.getBoolean(16);
            this.C = mi2Var.getInteger(18);
            this.F = mi2Var.getInteger(19);
            this.G = mi2Var.getInteger(20);
            this.H = mi2Var.getInteger(21);
            this.I = mi2Var.getInteger(22);
            mi2Var.getInteger(23);
            this.K = mi2Var.getInteger(24);
            this.L = mi2Var.getInteger(25);
            this.M = (float) mi2Var.getDouble(29);
            this.N = mi2Var.getBoolean(40);
            this.O = mi2Var.getInteger(43);
            this.P = mi2Var.getInteger(44);
            this.Q = mi2Var.getInteger(45);
            this.R = mi2Var.getInteger(33);
            this.S = mi2Var.getInteger(49);
            mi2Var.getInteger(50);
            CopyOnWriteArrayList copyOnWriteArrayList = this.T;
            copyOnWriteArrayList.clear();
            LinkedList list = mi2Var.getList(51);
            if (list != null) {
                copyOnWriteArrayList.addAll(list);
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.U;
            copyOnWriteArrayList2.clear();
            LinkedList list2 = mi2Var.getList(52);
            if (list2 != null) {
                copyOnWriteArrayList2.addAll(list2);
            }
            this.V = mi2Var.getInteger(53);
            LinkedList<oi2> list3 = info.getList(2);
            if (list3 != null) {
                for (oi2 oi2Var : list3) {
                    FinderObject finderObject = (FinderObject) feedSet.get(Long.valueOf(oi2Var.getLong(0)));
                    if (finderObject != null && (objectDesc = finderObject.getObjectDesc()) != null && (media = objectDesc.getMedia()) != null) {
                        for (FinderMedia finderMedia : media) {
                            ConcurrentHashMap concurrentHashMap = this.f445043p;
                            kotlin.jvm.internal.o.d(finderMedia);
                            String string = z.i(finderMedia).getString(9);
                            if (string == null) {
                                string = "";
                            }
                            concurrentHashMap.put(string, oi2Var);
                        }
                    }
                }
            }
            this.f445028a.l();
        }
        j1.u().d().x(y2.USERINFO_TP_PLAYER_LOCAL_SERVER_BUFFER_SIZE_LONG_SYNC, Long.valueOf(this.F));
        j1.u().d().x(y2.USERINFO_TP_PLAYER_LOCAL_SERVER_SEND_SOCKET_BUFFER_SIZE_LONG_SYNC, Long.valueOf(this.G));
        j1.u().d().x(y2.USERINFO_TP_PLAYER_FFMPEG_TCP_RECV_SOCKET_BUFFER_SIZE_LONG_SYNC, Long.valueOf(this.H));
        v.V(new k(this));
        LinkedList linkedList = new LinkedList(info.getList(2));
        info.getList(2).clear();
        j1.u().d().x(y2.USERINFO_FINDER_TIMELINE_LAST_PRELOAD_INFO_STRING_SYNC, x8.l(info.toByteArray()));
        m2.j("Finder.MediaPreloadModel", "[storePreloadInfo] buffer size=" + x8.e0(r0.length), null);
        info.getList(2).addAll(linkedList);
    }
}
