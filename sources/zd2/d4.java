package zd2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import dz0.ra;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import qb2.kc;
import qb2.nc;
import qb2.ua;
import tw4.u7;
import wq4.cd1;
import wq4.cg1;
import wq4.dg1;
import wq4.ed1;
import wq4.kb1;
import wq4.l35;
import wq4.l52;
import wq4.li4;
import wq4.ls1;
import wq4.na4;
import wq4.sb1;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class d4 extends e {
    public final List A;
    public final int[] A1;
    public final LiveMutableData B;
    public final int[] B1;
    public int C;
    public int D;
    public int E;
    public boolean F;
    public final kotlinx.coroutines.flow.i2 G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public final HashMap f443690J;
    public final kotlinx.coroutines.flow.i2 K;
    public final kotlinx.coroutines.flow.i2 L;
    public final kotlinx.coroutines.flow.i2 M;
    public final Set N;
    public final LiveMutableData P;
    public int Q;
    public xd2.p R;
    public final List S;
    public na4 T;
    public long U;
    public xd2.c V;
    public boolean W;
    public boolean X;
    public qb2.h4 Y;
    public int Z;

    /* renamed from: f */
    public final kotlinx.coroutines.flow.h2 f443691f;

    /* renamed from: g */
    public final kotlinx.coroutines.flow.i2 f443692g;

    /* renamed from: h */
    public boolean f443693h;

    /* renamed from: i */
    public final xd2.p f443694i;

    /* renamed from: l1 */
    public int f443695l1;

    /* renamed from: m */
    public long f443696m;

    /* renamed from: n */
    public String f443697n;

    /* renamed from: o */
    public final List f443698o;

    /* renamed from: p */
    public final List f443699p;

    /* renamed from: p0 */
    public boolean f443700p0;

    /* renamed from: p1 */
    public long f443701p1;

    /* renamed from: q */
    public final List f443702q;

    /* renamed from: q1 */
    public String f443703q1;

    /* renamed from: r */
    public final ld2.x f443704r;

    /* renamed from: r1 */
    public final int[] f443705r1;

    /* renamed from: s */
    public final List f443706s;

    /* renamed from: s1 */
    public final int[] f443707s1;

    /* renamed from: t */
    public final List f443708t;

    /* renamed from: t1 */
    public final int[] f443709t1;

    /* renamed from: u */
    public final Map f443710u;

    /* renamed from: u1 */
    public final int[] f443711u1;

    /* renamed from: v */
    public final ld2.x f443712v;

    /* renamed from: v1 */
    public final int[] f443713v1;

    /* renamed from: w */
    public final List f443714w;

    /* renamed from: w1 */
    public final int[] f443715w1;

    /* renamed from: x */
    public final Map f443716x;

    /* renamed from: x0 */
    public int f443717x0;

    /* renamed from: x1 */
    public final int[] f443718x1;

    /* renamed from: y */
    public final Map f443719y;

    /* renamed from: y0 */
    public int f443720y0;

    /* renamed from: y1 */
    public final int[] f443721y1;

    /* renamed from: z */
    public final List f443722z;

    /* renamed from: z1 */
    public final int[] f443723z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f443691f = kotlinx.coroutines.flow.q2.b(0, 1, null, 5, null);
        this.f443692g = kotlinx.coroutines.flow.h3.a(new xd2.u());
        String str = ((x0) business(x0.class)).f444316p.f411178n;
        String str2 = str == null ? "" : str;
        b32.g gVar = b32.h.f11556a;
        b32.s1 s1VarB = gVar.b(((v0) business(v0.class)).f444185n);
        String strI0 = s1VarB != null ? s1VarB.I0() : null;
        String str3 = ((v0) business(v0.class)).f444185n;
        b32.s1 s1VarB2 = gVar.b(((v0) business(v0.class)).f444185n);
        String strG0 = s1VarB2 != null ? s1VarB2.G0() : null;
        int iJ5 = ((v0) business(v0.class)).j5();
        th1 th1Var = new th1();
        FinderObject finderObject = ((v0) business(v0.class)).f444180m;
        th1Var.set(0, finderObject != null ? finderObject.getContact() : null);
        th1Var.set(7, 3);
        this.f443694i = new xd2.p(str2, strI0, str3, strG0, 0, null, null, false, iJ5, null, null, 0, 0, false, null, false, 0L, th1Var, false, null, ((v0) business(v0.class)).k4(), 0, 1, null, null, 0L, null, 0, 0L, null, null, 2142109376, null);
        this.f443697n = "";
        this.f443698o = Collections.synchronizedList(new ArrayList());
        this.f443699p = Collections.synchronizedList(new ArrayList());
        this.f443702q = Collections.synchronizedList(new ArrayList());
        ld2.x xVar = new ld2.x();
        this.f443704r = xVar;
        this.f443706s = Collections.synchronizedList(xVar);
        this.f443708t = Collections.synchronizedList(new ArrayList());
        this.f443710u = Collections.synchronizedMap(new HashMap());
        ld2.x xVar2 = new ld2.x();
        this.f443712v = xVar2;
        this.f443714w = Collections.synchronizedList(xVar2);
        this.f443716x = Collections.synchronizedMap(new HashMap());
        this.f443719y = Collections.synchronizedMap(new HashMap());
        this.f443722z = Collections.synchronizedList(new ArrayList());
        this.A = Collections.synchronizedList(new ArrayList());
        this.B = new LiveMutableData();
        this.D = -1;
        this.E = -1;
        this.G = kotlinx.coroutines.flow.h3.a(Boolean.FALSE);
        this.I = true;
        this.f443690J = new HashMap();
        this.K = kotlinx.coroutines.flow.h3.a("");
        this.L = kotlinx.coroutines.flow.h3.a(null);
        this.M = kotlinx.coroutines.flow.h3.a(null);
        this.N = Collections.synchronizedSet(new HashSet());
        this.P = new LiveMutableData();
        this.S = Collections.synchronizedList(new ArrayList());
        this.T = new na4();
        this.f443717x0 = 1;
        this.f443701p1 = -1L;
        this.f443703q1 = "";
        this.f443705r1 = new int[]{20004};
        this.f443707s1 = new int[]{20003};
        this.f443709t1 = new int[]{20005};
        this.f443711u1 = new int[]{20093};
        this.f443713v1 = new int[]{20094};
        this.f443715w1 = new int[]{20095};
        this.f443718x1 = new int[]{20018};
        this.f443721y1 = new int[]{20029};
        this.f443723z1 = new int[]{20026};
        this.A1 = new int[]{20028};
        this.B1 = new int[]{20099};
    }

    /* JADX WARN: Removed duplicated region for block: B:513:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x0579  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A3(java.util.LinkedList r42) {
        /*
            Method dump skipped, instructions count: 1810
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.d4.A3(java.util.LinkedList):void");
    }

    public final void A4(int i16) {
        this.f443717x0 = i16;
    }

    public final void B3() {
        Object next;
        ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
        if (nc.f334689e) {
            ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
            ei0.v0 v0Var = nc.f334685c;
            boolean z16 = v0Var instanceof th0.q;
            if (z16) {
                if ((z16 ? (th0.q) v0Var : null) != null) {
                    ki0.v.f289678a.b();
                    return;
                }
                return;
            }
            return;
        }
        List list = this.f443714w;
        kotlin.jvm.internal.o.d(list);
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (x8.D0(((xd2.p) next).f422719a, ((v0) business(v0.class)).k5())) {
                        break;
                    }
                }
            }
        }
        xd2.p pVar = (xd2.p) next;
        if (pVar != null) {
            t4(new xi0.f(((x0) business(x0.class)).f444317q.getLong(0), pVar.f422721c, pVar.f422724f, pVar.f422719a, pVar.f422723e));
            List list2 = this.A;
            kotlin.jvm.internal.o.d(list2);
            ah0.v.F(list2, new q2(this));
            if (x8.D0(pVar.f422719a, ((v0) business(v0.class)).k5())) {
                this.C = 0;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "checkCloseMic, [sdkUserId:" + pVar.f422719a + "] , closeUser:" + pVar + ", linkMicState:" + this.C, null);
        }
        ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
        nc ncVar = nc.f334681a;
        ncVar.T();
        ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
        ncVar.j0();
    }

    public final void B4(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "set applySessionId: ".concat(value), null);
        this.f443697n = value;
    }

    public final void C3(LinkedList linkedList) {
        Object next;
        String username;
        FinderContact finderContact;
        FinderContact finderContact2;
        Object next2;
        Object next3;
        FinderContact finderContact3;
        FinderJumpInfo finderJumpInfo;
        xi0.g gVar;
        ei0.v0 v0Var;
        vh0.p pVar;
        FinderContact finderContact4;
        FinderContact finderContact5;
        LinkedList linkedList2 = new LinkedList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if (ph5.z.D(this.f443709t1, ((xa1) obj).getInteger(1))) {
                arrayList.add(obj);
            }
        }
        linkedList2.addAll(arrayList);
        ArrayList<xa1> arrayList2 = new ArrayList();
        Iterator it = linkedList2.iterator();
        while (true) {
            String username2 = null;
            if (!it.hasNext()) {
                break;
            }
            Object next4 = it.next();
            th1 th1Var = (th1) ((xa1) next4).getCustom(13);
            if (th1Var != null && (finderContact5 = (FinderContact) th1Var.getCustom(0)) != null) {
                username2 = finderContact5.getUsername();
            }
            if (!x8.D0(username2, nt0.w1.s())) {
                arrayList2.add(next4);
            }
        }
        for (xa1 xa1Var : arrayList2) {
            sb1 sb1Var = new sb1();
            com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG != null) {
                try {
                    sb1Var.parseFrom(bArrG);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "receive close mic msg, [sdkUserId:" + sb1Var.getString(0) + ", sessionId:" + xa1Var.getString(7) + "], curLiveUser:" + V3() + ", audienceLinkMicUserList:" + this.f443714w + ", applySessionId:" + this.f443697n + " audienceExitLinkMicUserTempMap: " + this.f443719y.get(sb1Var.getString(0)), null);
            String string = xa1Var.getString(7);
            if (string != null) {
                this.f443690J.put(string, 3);
                ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
                if (!nc.f334689e) {
                    List list = this.f443714w;
                    kotlin.jvm.internal.o.d(list);
                    synchronized (list) {
                        Iterator it5 = list.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                next2 = it5.next();
                                if (x8.D0(((xd2.p) next2).f422724f, xa1Var.getString(7))) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                    }
                    xd2.p pVar2 = (xd2.p) next2;
                    List list2 = this.A;
                    kotlin.jvm.internal.o.d(list2);
                    synchronized (list2) {
                        Iterator it6 = list2.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                next3 = it6.next();
                                if (x8.D0(((xd2.p) next3).f422724f, xa1Var.getString(7))) {
                                    break;
                                }
                            } else {
                                next3 = null;
                                break;
                            }
                        }
                    }
                    xd2.p pVar3 = (xd2.p) next3;
                    boolean zP4 = ((d4) business(d4.class)).p4();
                    boolean zQ4 = ((d4) business(d4.class)).q4();
                    com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "receive close mic msg closeUser: " + pVar2 + " applySessionId: " + this.f443697n + " closeSessionId: " + string + " linkMicWait: " + zP4 + " linking: " + zQ4, null);
                    if (pVar2 != null) {
                        long j16 = ((x0) business(x0.class)).f444317q.getLong(0);
                        th1 th1Var2 = (th1) xa1Var.getCustom(13);
                        t4(new xi0.f(j16, (th1Var2 == null || (finderContact4 = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact4.getUsername(), xa1Var.getString(7), pVar2.f422719a, pVar2.f422723e));
                        List list3 = this.A;
                        kotlin.jvm.internal.o.d(list3);
                        ah0.v.F(list3, new y2(xa1Var));
                        if (x8.D0(pVar2.f422719a, ((v0) business(v0.class)).k5())) {
                            ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
                            nc ncVar = nc.f334681a;
                            ei0.v0 v0Var2 = nc.f334685c;
                            if ((v0Var2 == null || (pVar = v0Var2.D) == null || !pVar.f()) ? false : true) {
                                v0 v0Var3 = (v0) ncVar.i(v0.class);
                                if ((v0Var3 != null && v0Var3.C3() == 1) && (v0Var = nc.f334685c) != null) {
                                    v0Var.D(new ua());
                                }
                            }
                            this.C = 0;
                        }
                        String string2 = sb1Var.getString(0);
                        if (string2 == null) {
                            string2 = "";
                        }
                        K3(string2);
                        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "receive close mic msg 11", null);
                    } else {
                        if ((zP4 || zQ4) && x8.D0(((v0) business(v0.class)).k5(), sb1Var.getString(0)) && x8.D0(((d4) business(d4.class)).f443697n, string)) {
                            int i16 = this.C;
                            int i17 = (i16 == 1 || i16 == 3) ? 1 : 2;
                            this.C = 0;
                            long j17 = ((x0) business(x0.class)).f444317q.getLong(0);
                            th1 th1Var3 = (th1) xa1Var.getCustom(13);
                            t4(new xi0.f(j17, (th1Var3 == null || (finderContact3 = (FinderContact) th1Var3.getCustom(0)) == null) ? null : finderContact3.getUsername(), xa1Var.getString(7), sb1Var.getString(0), i17));
                            String string3 = sb1Var.getString(0);
                            if (string3 == null) {
                                string3 = "";
                            }
                            K3(string3);
                            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "receive close mic msg 222", null);
                        }
                        if (pVar3 != null && ((Boolean) ((kotlinx.coroutines.flow.g3) this.G).getValue()).booleanValue() && x8.D0(((v0) business(v0.class)).k5(), sb1Var.getString(0))) {
                            ah0.v.V(n3.f443954d);
                            finderJumpInfo = (FinderJumpInfo) sb1Var.getCustom(2);
                            if (finderJumpInfo != null && (gVar = xi0.k.f423962a) != null) {
                                gVar.jumpPayEvaluate(finderJumpInfo);
                            }
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "visitor receive close msg, [sdkUserId:" + sb1Var.getString(0) + "], selfSdkUserId:" + ((v0) business(v0.class)).k5() + ", closeUser:" + pVar2 + ", linkMicState:" + this.C, null);
                    }
                    if (pVar3 != null) {
                        ah0.v.V(n3.f443954d);
                        finderJumpInfo = (FinderJumpInfo) sb1Var.getCustom(2);
                        if (finderJumpInfo != null) {
                            gVar.jumpPayEvaluate(finderJumpInfo);
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "visitor receive close msg, [sdkUserId:" + sb1Var.getString(0) + "], selfSdkUserId:" + ((v0) business(v0.class)).k5() + ", closeUser:" + pVar2 + ", linkMicState:" + this.C, null);
                } else if (this.f443719y.get(sb1Var.getString(0)) == null) {
                    List list4 = this.f443714w;
                    kotlin.jvm.internal.o.d(list4);
                    synchronized (list4) {
                        Iterator it7 = list4.iterator();
                        while (true) {
                            if (it7.hasNext()) {
                                next = it7.next();
                                if (x8.D0(((xd2.p) next).f422724f, xa1Var.getString(7))) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                    }
                    xd2.p pVar4 = (xd2.p) next;
                    if (pVar4 != null) {
                        long j18 = ((x0) business(x0.class)).f444317q.getLong(0);
                        th1 th1Var4 = (th1) xa1Var.getCustom(13);
                        t4(new xi0.f(j18, (th1Var4 == null || (finderContact2 = (FinderContact) th1Var4.getCustom(0)) == null) ? null : finderContact2.getUsername(), xa1Var.getString(7), pVar4.f422719a, pVar4.f422723e));
                        this.C = 0;
                        List list5 = this.f443714w;
                        kotlin.jvm.internal.o.d(list5);
                        ah0.v.F(list5, new t2(xa1Var));
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "anchor receive close msg, [sdkUserId:" + sb1Var.getString(0) + "] closeUser:" + pVar4 + " linkMicUserList: " + this.f443698o, null);
                    List list6 = this.f443698o;
                    kotlin.jvm.internal.o.d(list6);
                    ph5.h0.A(list6, new u2(xa1Var));
                    Map map = this.f443716x;
                    kotlin.jvm.internal.o.d(map);
                    ah0.v.G(map, new v2(xa1Var));
                    List list7 = this.f443702q;
                    kotlin.jvm.internal.o.d(list7);
                    ph5.h0.A(list7, new w2(xa1Var));
                    List list8 = this.A;
                    kotlin.jvm.internal.o.d(list8);
                    ah0.v.F(list8, new x2(xa1Var));
                    Map map2 = ((p2) business(p2.class)).A;
                    th1 th1Var5 = (th1) xa1Var.getCustom(13);
                    if (th1Var5 == null || (finderContact = (FinderContact) th1Var5.getCustom(0)) == null || (username = finderContact.getUsername()) == null) {
                        username = "";
                    }
                    map2.remove(username);
                } else {
                    continue;
                }
            }
        }
        StringBuilder sb6 = new StringBuilder("closeMicMsgList:");
        sb6.append(arrayList2.size());
        sb6.append(" isAnchor:");
        ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
        sb6.append(nc.f334689e);
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", sb6.toString(), null);
    }

    public final void C4(int i16) {
        this.C = i16;
    }

    public final void D3(LinkedList linkedList) {
        Class cls;
        FinderContact finderContact;
        String username;
        String username2;
        FinderContact finderContact2;
        FinderContact finderContact3;
        FinderContact finderContact4;
        FinderContact finderContact5;
        FinderContact finderContact6;
        LinkedList linkedList2 = new LinkedList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if (ph5.z.D(this.f443713v1, ((xa1) obj).getInteger(1))) {
                arrayList.add(obj);
            }
        }
        linkedList2.addAll(arrayList);
        xa1 xa1Var = (xa1) ph5.n0.X(linkedList2);
        if (xa1Var != null) {
            cd1 cd1Var = new cd1();
            com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG != null) {
                try {
                    cd1Var.parseFrom(bArrG);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            StringBuilder sb6 = new StringBuilder("[LinkMicNewAnchorPk] receive accept pk msg, fromNick: ");
            th1 th1Var = (th1) xa1Var.getCustom(13);
            sb6.append((th1Var == null || (finderContact6 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact6.getNickname());
            sb6.append(" toNick: ");
            th1 th1Var2 = (th1) xa1Var.getCustom(0);
            sb6.append((th1Var2 == null || (finderContact5 = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact5.getNickname());
            sb6.append(" [sessionId:");
            sb6.append(xa1Var.getString(7));
            sb6.append("], acceptSession: ");
            sb6.append(cd1Var.getString(1));
            sb6.append(" vroom_id:");
            sb6.append(cd1Var.getString(2));
            sb6.append(", vroom_id_version:");
            sb6.append(cd1Var.getLong(3));
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", sb6.toString(), null);
            b3 b3Var = new b3(xa1Var);
            ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
            if (nc.f334689e) {
                String string = cd1Var.getString(1);
                if (string == null) {
                    string = "";
                }
                String string2 = cd1Var.getString(2);
                cls = ra.class;
                if (string2 == null) {
                    string2 = "";
                }
                this.V = new xd2.c(string, string2, cd1Var.getLong(3));
                this.W = false;
                StringBuilder sb7 = new StringBuilder("[LinkMicNewAnchorPk] anchor accept pk, curAnchorMicPkData: ");
                sb7.append(this.V);
                sb7.append(" pkroom_anchors: ");
                LinkedList list = cd1Var.getList(0);
                kotlin.jvm.internal.o.f(list, "getPkroom_anchors(...)");
                sb7.append(u4(list));
                com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", sb7.toString(), null);
                LinkedList list2 = cd1Var.getList(0);
                kotlin.jvm.internal.o.f(list2, "getPkroom_anchors(...)");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    th1 th1Var3 = (th1) ((li4) obj2).getCustom(0);
                    String username3 = (th1Var3 == null || (finderContact4 = (FinderContact) th1Var3.getCustom(0)) == null) ? null : finderContact4.getUsername();
                    kotlin.jvm.internal.o.f(com.tencent.mm.sdk.platformtools.a3.f181960a, "getContext(...)");
                    if (!kotlin.jvm.internal.o.b(username3, np2.c.e(r10))) {
                        arrayList2.add(obj2);
                    }
                }
                StringBuilder sb8 = new StringBuilder("[LinkMicNewAnchorPk] anchorTrtcEnterStateMap: ");
                Set set = this.N;
                sb8.append(set);
                sb8.append(" pkroom_anchors\uff1a ");
                sb8.append(arrayList2);
                com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", sb8.toString(), null);
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!set.contains(((li4) next).getString(1))) {
                        arrayList3.add(next);
                    }
                }
                Iterator it5 = arrayList3.iterator();
                while (it5.hasNext()) {
                    li4 li4Var = (li4) it5.next();
                    List list3 = this.f443708t;
                    kotlin.jvm.internal.o.d(list3);
                    kotlin.jvm.internal.o.d(li4Var);
                    b3Var.invoke(list3, li4Var, null);
                }
                List list4 = this.f443706s;
                int size = list4.size();
                ArrayList arrayList4 = new ArrayList();
                Iterator it6 = arrayList2.iterator();
                while (it6.hasNext()) {
                    Object next2 = it6.next();
                    if (set.contains(((li4) next2).getString(1))) {
                        arrayList4.add(next2);
                    }
                }
                Iterator it7 = arrayList4.iterator();
                while (it7.hasNext()) {
                    li4 li4Var2 = (li4) it7.next();
                    List list5 = this.f443699p;
                    kotlin.jvm.internal.o.d(list5);
                    ah0.v.H(list5, new z2(li4Var2));
                    kotlin.jvm.internal.o.d(li4Var2);
                    b3Var.invoke(list4, li4Var2, null);
                    ra raVar = (ra) bv4.n0.c(cls);
                    th1 th1Var4 = (th1) li4Var2.getCustom(0);
                    if (th1Var4 == null || (finderContact3 = (FinderContact) th1Var4.getCustom(0)) == null || (username = finderContact3.getUsername()) == null) {
                        username = "";
                    }
                    ((f12.d1) raVar).getClass();
                    zb2.h hVar = zb2.h.f443354a;
                    hVar.d(username);
                    ra raVar2 = (ra) bv4.n0.c(cls);
                    th1 th1Var5 = (th1) li4Var2.getCustom(0);
                    if (th1Var5 == null || (finderContact2 = (FinderContact) th1Var5.getCustom(0)) == null || (username2 = finderContact2.getUsername()) == null) {
                        username2 = "";
                    }
                    ((f12.d1) raVar2).getClass();
                    hVar.b(username2);
                }
                if (size != list4.size()) {
                    Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    u7.makeText(context, context.getResources().getString(R.string.d46), 0).show();
                }
                ((f12.d1) ((ra) bv4.n0.c(cls))).getClass();
                nc ncVar = nc.f334681a;
                ah0.v.V(kc.f334577d);
                ((f12.d1) ((ra) bv4.n0.c(cls))).getClass();
                ei0.v0 v0Var = nc.f334685c;
                if (v0Var != null) {
                    v0Var.H0(false);
                }
            } else {
                cls = ra.class;
                LinkedList list6 = cd1Var.getList(0);
                kotlin.jvm.internal.o.f(list6, "getPkroom_anchors(...)");
                ArrayList arrayList5 = new ArrayList();
                for (Object obj3 : list6) {
                    th1 th1Var6 = (th1) ((li4) obj3).getCustom(0);
                    if (!kotlin.jvm.internal.o.b((th1Var6 == null || (finderContact = (FinderContact) th1Var6.getCustom(0)) == null) ? null : finderContact.getUsername(), ((v0) business(v0.class)).f444185n)) {
                        arrayList5.add(obj3);
                    }
                }
                Iterator it8 = arrayList5.iterator();
                while (it8.hasNext()) {
                    li4 li4Var3 = (li4) it8.next();
                    List list7 = this.A;
                    kotlin.jvm.internal.o.d(list7);
                    kotlin.jvm.internal.o.d(li4Var3);
                    b3Var.invoke(list7, li4Var3, null);
                }
            }
        } else {
            cls = ra.class;
        }
        StringBuilder sb9 = new StringBuilder("[LinkMicNewAnchorPk] acceptMicMsgPkList:");
        sb9.append(linkedList2.size());
        sb9.append(" isAnchor:");
        ((f12.d1) ((ra) bv4.n0.c(cls))).getClass();
        sb9.append(nc.f334689e);
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", sb9.toString(), null);
    }

    public final List D4(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ls1 ls1Var = (ls1) it.next();
            kb1 kb1Var = new kb1();
            kb1Var.set(0, (th1) ls1Var.getCustom(0));
            kb1Var.set(1, Integer.valueOf(ls1Var.getInteger(1)));
            kb1Var.set(2, ls1Var.getString(2));
            kb1Var.set(3, ls1Var.getString(3));
            kb1Var.set(4, Long.valueOf(ls1Var.getLong(4)));
            arrayList.add(kb1Var);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:349:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x02d6 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E3(java.util.LinkedList r19) {
        /*
            Method dump skipped, instructions count: 1074
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.d4.E3(java.util.LinkedList):void");
    }

    public final void F3(LinkedList linkedList) {
        Object next;
        FinderContact finderContact;
        LinkedList linkedList2 = new LinkedList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if (ph5.z.D(this.f443715w1, ((xa1) obj).getInteger(1))) {
                arrayList.add(obj);
            }
        }
        linkedList2.addAll(arrayList);
        ArrayList<xa1> arrayList2 = new ArrayList();
        Iterator it = linkedList2.iterator();
        while (true) {
            String username = null;
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            th1 th1Var = (th1) ((xa1) next2).getCustom(13);
            if (th1Var != null && (finderContact = (FinderContact) th1Var.getCustom(0)) != null) {
                username = finderContact.getUsername();
            }
            kotlin.jvm.internal.o.f(com.tencent.mm.sdk.platformtools.a3.f181960a, "getContext(...)");
            if (!x8.D0(username, np2.c.e(r2))) {
                arrayList2.add(next2);
            }
        }
        for (xa1 xa1Var : arrayList2) {
            ed1 ed1Var = new ed1();
            com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG != null) {
                try {
                    ed1Var.parseFrom(bArrG);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "[LinkMicNewAnchorPk]  anchor receive close pk msg, [sdkUserId:" + ed1Var.getString(0) + " msgSessionId: " + xa1Var.getString(7) + " infoSessionId: " + ed1Var.getString(3) + " scene: " + ed1Var.getInteger(1) + " apply_id: " + ed1Var.getString(2) + " newLinkMicUserList: " + this.f443702q, null);
            List list = this.f443706s;
            kotlin.jvm.internal.o.d(list);
            synchronized (list) {
                Iterator it5 = list.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        next = it5.next();
                        if (kotlin.jvm.internal.o.b(((xd2.p) next).f422719a, ed1Var.getString(0))) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
            }
            if (((xd2.p) next) != null) {
                List list2 = this.f443706s;
                kotlin.jvm.internal.o.d(list2);
                ah0.v.F(list2, new e3(ed1Var));
                J3();
                com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "[LinkMicNewAnchorPk]  anchor receive close pk msg, [sdkUserId:" + ed1Var.getString(0) + " anchorSize: " + this.f443706s.size(), null);
            }
            List list3 = this.f443708t;
            kotlin.jvm.internal.o.d(list3);
            ph5.h0.A(list3, new f3(ed1Var));
            Map map = this.f443710u;
            kotlin.jvm.internal.o.d(map);
            String string = ed1Var.getString(0);
            synchronized (map) {
                map.remove(string);
            }
            List list4 = this.A;
            kotlin.jvm.internal.o.d(list4);
            ph5.h0.A(list4, new g3(ed1Var));
            List list5 = this.f443698o;
            kotlin.jvm.internal.o.d(list5);
            ph5.h0.A(list5, new h3(ed1Var));
            List list6 = this.f443702q;
            kotlin.jvm.internal.o.d(list6);
            ph5.h0.A(list6, new i3(ed1Var));
        }
        xi0.g gVar = xi0.k.f423962a;
        if (gVar != null) {
            gVar.onCloseLiveMicNotify();
        }
        StringBuilder sb6 = new StringBuilder("[LinkMicNewAnchorPk]  checkLinkClosePkMsg:");
        sb6.append(arrayList2.size());
        sb6.append(" isAnchor:");
        ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
        sb6.append(nc.f334689e);
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", sb6.toString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G3(java.util.List r52, java.lang.String r53, int r54) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.d4.G3(java.util.List, java.lang.String, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:393:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0728  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void I3(java.util.LinkedList r58) {
        /*
            Method dump skipped, instructions count: 1952
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.d4.I3(java.util.LinkedList):void");
    }

    public final void J3() {
        StringBuilder sb6 = new StringBuilder("clearOtherRoomAudienceMicUser: before remove,temp: ");
        Map map = this.f443716x;
        sb6.append(map.size());
        sb6.append(" size:");
        List list = this.f443714w;
        sb6.append(list.size());
        sb6.append(", audienceLinkMicUserList:");
        sb6.append(list);
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", sb6.toString(), null);
        kotlin.jvm.internal.o.d(list);
        ah0.v.F(list, l3.f443930d);
        kotlin.jvm.internal.o.d(map);
        ah0.v.G(map, m3.f443942d);
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "clearOtherRoomAudienceMicUser: after remove, temp: " + map.size() + ", size:" + list.size() + ", audienceLinkMicUserList:" + list, null);
    }

    public final void K3(String str) {
        if (x8.D0(((v0) business(v0.class)).k5(), str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "receive close mic msg 333", null);
            ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
            nc ncVar = nc.f334681a;
            ncVar.T();
            ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
            ncVar.j0();
            this.R = null;
        }
    }

    public final List L3() {
        List list = this.f443722z;
        list.clear();
        List list2 = this.f443706s;
        kotlin.jvm.internal.o.d(list2);
        list.addAll(list2);
        List list3 = this.f443714w;
        kotlin.jvm.internal.o.d(list3);
        list.addAll(list3);
        return list;
    }

    public final xd2.p M3() {
        String str = ((x0) business(x0.class)).f444316p.f411178n;
        if (str == null) {
            str = "";
        }
        xd2.p pVar = this.f443694i;
        pVar.f422719a = str;
        b32.g gVar = b32.h.f11556a;
        b32.s1 s1VarB = gVar.b(((v0) business(v0.class)).f444185n);
        pVar.f422720b = s1VarB != null ? s1VarB.I0() : null;
        pVar.f422721c = ((v0) business(v0.class)).f444185n;
        b32.s1 s1VarB2 = gVar.b(((v0) business(v0.class)).f444185n);
        pVar.f422722d = s1VarB2 != null ? s1VarB2.G0() : null;
        pVar.f422727i = ((v0) business(v0.class)).j5();
        th1 th1Var = pVar.f422736r;
        if (th1Var != null) {
            FinderObject finderObject = ((v0) business(v0.class)).f444180m;
            th1Var.set(0, finderObject != null ? finderObject.getContact() : null);
            th1Var.set(7, 3);
        }
        return pVar;
    }

    public final List N3() {
        return this.f443706s;
    }

    public final List O3() {
        return this.f443708t;
    }

    public final Set P3() {
        return this.N;
    }

    public final Map Q3() {
        return this.f443719y;
    }

    public final List R3() {
        return this.f443714w;
    }

    public final Map S3() {
        return this.f443716x;
    }

    public final qb2.h4 T3() {
        return this.Y;
    }

    public final boolean U3() {
        return this.E == 1;
    }

    public final xd2.p V3() {
        Object objX;
        List list = this.f443706s;
        kotlin.jvm.internal.o.d(list);
        synchronized (list) {
            objX = ph5.n0.X(list);
        }
        return (xd2.p) objX;
    }

    public final int W3() {
        return this.C;
    }

    public final List X3() {
        return this.A;
    }

    public final List Y3() {
        return this.f443698o;
    }

    public final int a4() {
        ArrayList arrayList;
        List list = this.f443698o;
        kotlin.jvm.internal.o.d(list);
        synchronized (list) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                xd2.p pVar = (xd2.p) obj;
                if (pVar.l() && !this.f443706s.contains(pVar) && pVar.f422726h) {
                    arrayList.add(obj);
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "linkingAndWaitingAnchorSize: linkSize:" + this.f443706s.size() + ", waitSize:" + arrayList.size(), null);
        return this.f443706s.size() + arrayList.size();
    }

    public final int b4() {
        ArrayList arrayList;
        ArrayList arrayList2;
        List list = this.f443714w;
        kotlin.jvm.internal.o.d(list);
        synchronized (list) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (true ^ kotlin.jvm.internal.o.b(((xd2.p) obj).f422738t, Boolean.TRUE)) {
                    arrayList.add(obj);
                }
            }
        }
        List list2 = this.A;
        kotlin.jvm.internal.o.d(list2);
        synchronized (list2) {
            arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                xd2.p pVar = (xd2.p) obj2;
                if (pVar.l() && !arrayList.contains(pVar)) {
                    arrayList2.add(obj2);
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "linkingAndWaitingAudienceSize: linkSize:" + arrayList.size() + ", waitSize:" + arrayList2.size(), null);
        return arrayList.size() + arrayList2.size();
    }

    public final int c4() {
        ArrayList arrayList;
        List list = this.f443714w;
        List list2 = this.A;
        kotlin.jvm.internal.o.d(list2);
        synchronized (list2) {
            arrayList = new ArrayList();
            for (Object obj : list2) {
                xd2.p pVar = (xd2.p) obj;
                if (pVar.l() && !list.contains(pVar)) {
                    arrayList.add(obj);
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "linkingAndWaitingTotalAudienceSize: linkSize:" + list.size() + ", waitSize:" + arrayList.size(), null);
        return list.size() + arrayList.size();
    }

    public final int d4() {
        boolean zY = ah0.v.y(((v0) business(v0.class)).G1, 268435456);
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "[isEnableMulitMicWithEightAudience] isEnable = " + zY, null);
        return zY ? 8 : 3;
    }

    public final na4 e4() {
        return this.T;
    }

    public final int f4() {
        ArrayList arrayList;
        List list = this.f443702q;
        kotlin.jvm.internal.o.d(list);
        synchronized (list) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((xd2.p) obj).f422726h) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList.size();
    }

    public final int g4() {
        ArrayList arrayList;
        List list = this.f443702q;
        kotlin.jvm.internal.o.d(list);
        synchronized (list) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (((xd2.p) obj).f422726h) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList.size();
    }

    public final List h4() {
        return this.S;
    }

    public final int i4() {
        return this.Z;
    }

    public final List j4() {
        return this.f443699p;
    }

    public final boolean k4(int i16, int i17) {
        if (i17 != 16777216 && ah0.v.y(i16, TPMediaCodecProfileLevel.HEVCMainTierLevel62)) {
            return true;
        }
        if (i17 == 16384 || !ah0.v.y(i16, 16384)) {
            return i17 != 64 && ah0.v.y(i16, 64);
        }
        return true;
    }

    public final boolean l4() {
        return this.W;
    }

    public final boolean m4() {
        LinkedList linkedList;
        if (this.f443706s.size() != 0) {
            return false;
        }
        LiveMutableData liveMutableData = this.B;
        l92.c cVar = (l92.c) liveMutableData.getValue();
        if (((cVar == null || (linkedList = cVar.f296817a) == null) ? 0 : linkedList.size()) < 5) {
            return false;
        }
        l92.c cVar2 = (l92.c) liveMutableData.getValue();
        return cVar2 != null && cVar2.f296819c == 0;
    }

    public final boolean n4(l35 last, l35 l35Var) {
        kotlin.jvm.internal.o.g(last, "last");
        kotlin.jvm.internal.o.g(l35Var, "new");
        return (last.f403718d == l35Var.f403718d && last.f403720f == l35Var.f403720f && last.f403721g == l35Var.f403721g) ? false : true;
    }

    public final boolean o4() {
        xd2.p pVar = this.R;
        return ah0.v.y(pVar != null ? pVar.f422740v : 0, 16);
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        this.F = false;
        this.f443698o.clear();
        this.f443702q.clear();
        ki0.v.f289678a.i(null);
        this.C = 0;
        this.E = -1;
        this.H = false;
        this.I = true;
        B4("");
        this.f443696m = 0L;
        this.f443690J.clear();
        this.S.clear();
        this.T = new na4();
        this.V = null;
        this.W = false;
        this.X = false;
        this.Y = null;
        this.U = 0L;
        this.f443706s.clear();
        this.f443708t.clear();
        this.f443716x.clear();
        this.f443719y.clear();
        this.f443710u.clear();
        this.Z = 0;
        this.f443700p0 = false;
        this.A.clear();
        this.f443714w.clear();
    }

    public final boolean p4() {
        return ((d4) business(d4.class)).C == 1 || ((d4) business(d4.class)).C == 2 || ((d4) business(d4.class)).C == 5;
    }

    public final boolean q4() {
        return ((d4) business(d4.class)).C == 3 || ((d4) business(d4.class)).C == 4;
    }

    public final void r4(xi0.a aVar) {
        xi0.g gVar = xi0.k.f423962a;
        if (gVar != null) {
            gVar.onAcceptLiveMic(aVar);
        }
        ((kotlinx.coroutines.flow.g3) this.f443692g).i(new xd2.a(aVar));
    }

    public final void s4(dg1 info, l52 templateInfo) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(templateInfo, "templateInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "[BattleTemplateInfo] curBattleInfo:" + this.Y + " enableNewAnchorPkMic: " + ((v0) business(v0.class)).f444205q3, null);
        if (((v0) business(v0.class)).f444205q3) {
            int integer = info.getInteger(13);
            if (integer != 0) {
                if (integer == 1 || integer == 2) {
                    ((kotlinx.coroutines.flow.g3) this.M).i(new oh5.l(info, templateInfo));
                    return;
                } else if (integer != 3) {
                    return;
                }
            }
            ((kotlinx.coroutines.flow.g3) this.L).i(new oh5.l(info, templateInfo));
            return;
        }
        qb2.h4 h4Var = this.Y;
        if (h4Var == null || h4Var.f334438e == 3 || !x8.D0(h4Var.f334434a, info.getString(0))) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("[BattleTemplateInfo] battlin curLeftTime: ");
        qb2.h4 h4Var2 = this.Y;
        sb6.append(h4Var2 != null ? Integer.valueOf(h4Var2.f334436c) : null);
        sb6.append(" battleLeft: ");
        sb6.append(info.getInteger(3));
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", sb6.toString(), null);
        if (h4Var.f334436c - info.getInteger(3) >= 3) {
            h4Var.f334436c = info.getInteger(3);
        }
        h4Var.f334437d = info.getInteger(5);
        LinkedList list = info.getList(4);
        kotlin.jvm.internal.o.f(list, "getPlayer_info(...)");
        h4Var.m(list);
        h4Var.f334445l = (cg1) info.getCustom(12);
    }

    public final void t4(xi0.f fVar) {
        xi0.g gVar = xi0.k.f423962a;
        if (gVar != null) {
            gVar.onCloseLiveMic(fVar);
        }
        ((kotlinx.coroutines.flow.g3) this.f443692g).i(new xd2.h(fVar));
    }

    public final String u4(LinkedList linkedList) {
        FinderContact finderContact;
        kotlin.jvm.internal.o.g(linkedList, "<this>");
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        for (Object obj : linkedList) {
            int i17 = i16 + 1;
            String nickname = null;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            li4 li4Var = (li4) obj;
            StringBuilder sb7 = new StringBuilder("[ index: ");
            sb7.append(i16);
            sb7.append(' ');
            kotlin.jvm.internal.o.g(li4Var, "<this>");
            StringBuilder sb8 = new StringBuilder("pkInfo: sdk_user_id= ");
            sb8.append(li4Var.getString(1));
            sb8.append(", sdk_live_id= ");
            sb8.append(li4Var.getInteger(2));
            sb8.append(", session_id= ");
            sb8.append(li4Var.getString(3));
            sb8.append(" nickName: ");
            th1 th1Var = (th1) li4Var.getCustom(0);
            if (th1Var != null && (finderContact = (FinderContact) th1Var.getCustom(0)) != null) {
                nickname = finderContact.getNickname();
            }
            sb8.append(nickname);
            sb8.append(" micPkFlag: ");
            sb8.append(li4Var.getLong(4));
            sb7.append(sb8.toString());
            sb7.append(" ]");
            sb6.append(sb7.toString());
            i16 = i17;
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final void v4(xd2.p pVar) {
        FinderContact finderContact;
        if (pVar != null) {
            StringBuilder sb6 = new StringBuilder("safeAddAnchorPkMicuUser sdkUserId: ");
            sb6.append(pVar.f422719a);
            sb6.append(" liveId: ");
            sb6.append(pVar.f422727i);
            sb6.append(" nickName: ");
            th1 th1Var = pVar.f422736r;
            sb6.append((th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getNickname());
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", sb6.toString(), null);
            List list = this.f443699p;
            kotlin.jvm.internal.o.d(list);
            ah0.v.F(list, new z3(pVar));
            List list2 = this.f443706s;
            kotlin.jvm.internal.o.d(list2);
            ah0.v.F(list2, new a4(pVar));
            list2.add(pVar);
        }
    }

    public final void w4(xd2.p pVar) {
        FinderContact finderContact;
        if (pVar != null) {
            StringBuilder sb6 = new StringBuilder("safeAddAnchorPkTempMicUser temp sdkUserId: ");
            sb6.append(pVar.f422719a);
            sb6.append(" nickName: ");
            th1 th1Var = pVar.f422736r;
            sb6.append((th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getNickname());
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", sb6.toString(), null);
            List list = this.f443708t;
            kotlin.jvm.internal.o.d(list);
            ah0.v.F(list, new b4(pVar));
            list.add(pVar);
        }
    }

    public final void x4(xd2.p pVar) {
        FinderContact finderContact;
        if (pVar != null) {
            Map map = this.f443716x;
            synchronized (map) {
                map.put(pVar.f422719a, pVar);
            }
            StringBuilder sb6 = new StringBuilder("safeAddAudienceTempMicUser temp sdkUserId: ");
            sb6.append(pVar.f422719a);
            sb6.append(" nickName: ");
            th1 th1Var = pVar.f422736r;
            sb6.append((th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getNickname());
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", sb6.toString(), null);
        }
    }

    public final void z4(xd2.p pVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", "safeAddLinkMicUserInfo linkMicUserInfoList: " + pVar, null);
        if (pVar != null) {
            List list = this.A;
            kotlin.jvm.internal.o.d(list);
            ah0.v.F(list, new c4(pVar));
            list.add(pVar);
        }
    }
}
