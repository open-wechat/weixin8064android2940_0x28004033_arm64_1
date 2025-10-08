package zd2;

import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.ra;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import qb2.nc;
import wq4.dq3;
import wq4.eq3;
import wq4.th1;

/* loaded from: classes.dex */
public final class k4 extends e {

    /* renamed from: f */
    public final List f443875f;

    /* renamed from: g */
    public final List f443876g;

    /* renamed from: h */
    public final ArrayList f443877h;

    /* renamed from: i */
    public final LiveMutableData f443878i;

    /* renamed from: m */
    public final o82.d f443879m;

    /* renamed from: n */
    public final LiveMutableData f443880n;

    /* renamed from: o */
    public final LiveMutableData f443881o;

    /* renamed from: p */
    public final LiveMutableData f443882p;

    /* renamed from: q */
    public final LiveMutableData f443883q;

    /* renamed from: r */
    public boolean f443884r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        kotlin.jvm.internal.o.f(listSynchronizedList, "synchronizedList(...)");
        this.f443875f = listSynchronizedList;
        List listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        kotlin.jvm.internal.o.f(listSynchronizedList2, "synchronizedList(...)");
        this.f443876g = listSynchronizedList2;
        this.f443877h = new ArrayList();
        this.f443878i = new LiveMutableData();
        this.f443879m = new o82.d(null, 1, null);
        new LiveMutableData();
        this.f443880n = new LiveMutableData();
        this.f443881o = new LiveMutableData();
        this.f443882p = new LiveMutableData();
        this.f443883q = new LiveMutableData();
    }

    public final void A3(e4 type, xd2.z micUser) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(micUser, "micUser");
        List listB3 = B3(type);
        ah0.v.F(listB3, new f4(micUser));
        listB3.add(micUser);
    }

    public final List B3(e4 type) {
        kotlin.jvm.internal.o.g(type, "type");
        int iOrdinal = type.ordinal();
        if (iOrdinal == 0) {
            return this.f443875f;
        }
        if (iOrdinal == 1) {
            return this.f443876g;
        }
        if (iOrdinal == 2) {
            return this.f443877h;
        }
        throw new oh5.j();
    }

    public final LiveMutableData C3() {
        return this.f443881o;
    }

    public final void D3(eq3 eq3Var) {
        LinkedList<dq3> list;
        FinderContact finderContact;
        String nickname;
        FinderContact finderContact2;
        String username;
        FinderContact finderContact3;
        String headUrl;
        FinderContact finderContact4;
        FinderContact finderContact5;
        if (eq3Var == null || (list = eq3Var.getList(0)) == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("joinLiveRsp micList : ");
        StringBuilder sb7 = new StringBuilder();
        Iterator it = list.iterator();
        while (true) {
            String nickname2 = null;
            if (!it.hasNext()) {
                break;
            }
            dq3 dq3Var = (dq3) it.next();
            StringBuilder sb8 = new StringBuilder("data = userId: ");
            sb8.append(dq3Var.getString(1));
            sb8.append(" scene: ");
            sb8.append(dq3Var.getString(1));
            sb8.append(" userName: ");
            th1 th1Var = (th1) dq3Var.getCustom(0);
            sb8.append((th1Var == null || (finderContact5 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact5.getUsername());
            sb8.append(" nickName: ");
            th1 th1Var2 = (th1) dq3Var.getCustom(0);
            if (th1Var2 != null && (finderContact4 = (FinderContact) th1Var2.getCustom(0)) != null) {
                nickname2 = finderContact4.getNickname();
            }
            sb8.append(nickname2);
            sb7.append(sb8.toString());
        }
        String string = sb7.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        com.tencent.mm.sdk.platformtools.m2.j("LiveMicIntercomSlice", sb6.toString(), null);
        for (dq3 dq3Var2 : list) {
            e4 e4Var = e4.f443746d;
            String string2 = dq3Var2.getString(1);
            String str = string2 == null ? "" : string2;
            th1 th1Var3 = (th1) dq3Var2.getCustom(0);
            String str2 = (th1Var3 == null || (finderContact3 = (FinderContact) th1Var3.getCustom(0)) == null || (headUrl = finderContact3.getHeadUrl()) == null) ? "" : headUrl;
            th1 th1Var4 = (th1) dq3Var2.getCustom(0);
            String str3 = (th1Var4 == null || (finderContact2 = (FinderContact) th1Var4.getCustom(0)) == null || (username = finderContact2.getUsername()) == null) ? "" : username;
            th1 th1Var5 = (th1) dq3Var2.getCustom(0);
            A3(e4Var, new xd2.z(str, str2, str3, (th1Var5 == null || (finderContact = (FinderContact) th1Var5.getCustom(0)) == null || (nickname = finderContact.getNickname()) == null) ? "" : nickname, dq3Var2.getString(2), false));
        }
    }

    public final void E3() {
        synchronized (this.f443877h) {
            this.f443877h.clear();
            List<xd2.z> list = this.f443876g;
            synchronized (list) {
                for (xd2.z zVar : list) {
                    List<xd2.z> list2 = this.f443875f;
                    synchronized (list2) {
                        for (xd2.z zVar2 : list2) {
                            if (x8.D0(zVar.f422784a, zVar2.f422784a)) {
                                ph5.h0.A(this.f443877h, new g4(zVar));
                                ArrayList arrayList = this.f443877h;
                                zVar2.f422789f = zVar.f422789f;
                                arrayList.add(zVar2);
                            }
                        }
                    }
                }
            }
        }
        this.f443878i.postValue(this.f443877h);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F3(java.util.ArrayList r6) {
        /*
            r5 = this;
            com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData r0 = r5.f443880n
            if (r6 == 0) goto L37
            monitor-enter(r6)
            java.util.Iterator r1 = r6.iterator()     // Catch: java.lang.Throwable -> L34
        L9:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L34
            if (r2 == 0) goto L2b
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L34
            r3 = r2
            com.tencent.mm.live.core.core.model.UserVolumeInfo r3 = (com.tencent.mm.live.core.core.model.UserVolumeInfo) r3     // Catch: java.lang.Throwable -> L34
            java.lang.String r3 = r3.f64559d     // Catch: java.lang.Throwable -> L34
            java.lang.Class<zd2.v0> r4 = zd2.v0.class
            androidx.lifecycle.c1 r4 = r5.business(r4)     // Catch: java.lang.Throwable -> L34
            zd2.v0 r4 = (zd2.v0) r4     // Catch: java.lang.Throwable -> L34
            java.lang.String r4 = r4.k5()     // Catch: java.lang.Throwable -> L34
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.D0(r3, r4)     // Catch: java.lang.Throwable -> L34
            if (r3 == 0) goto L9
            goto L2c
        L2b:
            r2 = 0
        L2c:
            monitor-exit(r6)
            com.tencent.mm.live.core.core.model.UserVolumeInfo r2 = (com.tencent.mm.live.core.core.model.UserVolumeInfo) r2
            if (r2 == 0) goto L37
            int r6 = r2.f64560e
            goto L38
        L34:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        L37:
            r6 = 0
        L38:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r0.postValue(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.k4.F3(java.util.ArrayList):void");
    }

    public final void G3() {
        com.tencent.mm.sdk.platformtools.m2.j("LiveMicIntercomSlice", "startTrtcExitRoom", null);
        ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
        nc ncVar = nc.f334681a;
        ncVar.T();
        ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
        ncVar.j0();
        ah0.v.V(new j4(this));
    }

    public final void I3(LinkedList linkedList) {
        this.f443876g.clear();
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                A3(e4.f443747e, (xd2.z) it.next());
            }
        }
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        this.f443884r = false;
        this.f443875f.clear();
        this.f443876g.clear();
        this.f443877h.clear();
    }
}
