package yd2;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.em;
import wq4.kg1;
import wq4.uc1;
import wq4.xa1;
import wq4.yl;
import zd2.x0;

/* loaded from: classes3.dex */
public final class h0 {

    /* renamed from: i */
    public static final p f434904i = new p(null);

    /* renamed from: j */
    public static final List f434905j = ph5.c0.i(20057, 20034, 20035, 20002);

    /* renamed from: a */
    public final tb2.e f434906a;

    /* renamed from: b */
    public final g f434907b;

    /* renamed from: c */
    public androidx.lifecycle.j0 f434908c;

    /* renamed from: d */
    public final ConcurrentHashMap f434909d;

    /* renamed from: e */
    public androidx.lifecycle.j0 f434910e;

    /* renamed from: f */
    public boolean f434911f;

    /* renamed from: g */
    public xd2.l0 f434912g;

    /* renamed from: h */
    public xd2.l0 f434913h;

    public h0(tb2.e liveBuContext, g bulletStore) {
        kotlin.jvm.internal.o.g(liveBuContext, "liveBuContext");
        kotlin.jvm.internal.o.g(bulletStore, "bulletStore");
        this.f434906a = liveBuContext;
        this.f434907b = bulletStore;
        this.f434908c = new androidx.lifecycle.j0(new ConcurrentHashMap());
        this.f434909d = new ConcurrentHashMap();
        this.f434910e = new androidx.lifecycle.j0(new ConcurrentHashMap());
        this.f434911f = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(yd2.h0 r30, java.lang.String r31, java.util.List r32, wq4.yl r33, yd2.j0 r34, yd2.o r35) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 582
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yd2.h0.a(yd2.h0, java.lang.String, java.util.List, wq4.yl, yd2.j0, yd2.o):void");
    }

    public final void b(String str) {
        m2.j("Finder.BoxDataStore", "boxDebugLog, " + str, null);
    }

    public final j0 c() {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f434908c.getValue();
        if (concurrentHashMap == null) {
            return null;
        }
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            return (j0) ((Map.Entry) it.next()).getValue();
        }
        return null;
    }

    public final j0 d(String boxId) {
        kotlin.jvm.internal.o.g(boxId, "boxId");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f434908c.getValue();
        if (concurrentHashMap != null) {
            return (j0) concurrentHashMap.get(boxId);
        }
        return null;
    }

    public final long e() {
        return ((x0) this.f434906a.a(x0.class)).f444317q.getLong(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(java.lang.String r9, boolean r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yd2.h0.f(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean g(String str, yl ylVar, j0 j0Var, xa1 xa1Var, o oVar, boolean z16) throws Resources.NotFoundException {
        c cVar;
        int i16;
        boolean z17;
        LinkedList linkedList;
        Object next;
        uc1 uc1Var = new uc1();
        com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG == null) {
            uc1Var = null;
        } else {
            try {
                uc1Var.parseFrom(bArrG);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (uc1Var != null) {
            Iterator it = j0Var.f434921b.iterator();
            int i17 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i17 = -1;
                    break;
                }
                Iterator it5 = it;
                if (((c) it.next()).f434884e.getLong(12) == uc1Var.f411478d) {
                    break;
                }
                i17++;
                it = it5;
            }
            if (i17 >= 0 && (cVar = (c) ph5.n0.Y(j0Var.f434921b, i17)) != null) {
                if (z16) {
                    int i18 = uc1Var.f411480f;
                    int i19 = xb5.u.f422313a;
                    boolean z18 = i18 == 1;
                    cVar.f434887h = z16;
                    if (cVar.f434886g == z18) {
                        String str2 = "update seq:" + cVar.f434884e.getLong(12) + ", duplicate";
                        kotlin.jvm.internal.o.g(str2, "str");
                        m2.j("Finder.BoxDataStore", "localLikeLog ".concat(str2), null);
                        return false;
                    }
                    cVar.f434886g = z18;
                    cVar.f434885f = uc1Var.f411481g;
                    StringBuilder sb6 = new StringBuilder("update seq:");
                    i16 = i17;
                    sb6.append(cVar.f434884e.getLong(12));
                    sb6.append(", selfLike:");
                    sb6.append(z18);
                    sb6.append(", likeCount:");
                    sb6.append(cVar.f434885f);
                    String str3 = sb6.toString();
                    kotlin.jvm.internal.o.g(str3, "str");
                    m2.j("Finder.BoxDataStore", "localLikeLog ".concat(str3), null);
                    z17 = false;
                } else {
                    i16 = i17;
                    z17 = false;
                    if (!cVar.f434887h || cVar.f434886g == uc1Var.f411483i) {
                        cVar.f434885f = uc1Var.f411481g;
                        cVar.f434886g = uc1Var.f411483i;
                        String str4 = "update seq:" + cVar.f434884e.getLong(12) + ", svr, likeCount:" + cVar.f434885f + ", selfLike:" + uc1Var.f411483i;
                        kotlin.jvm.internal.o.g(str4, "str");
                        m2.j("Finder.BoxDataStore", "localLikeLog ".concat(str4), null);
                    } else {
                        String str5 = "ignore svr, because selfOp:" + cVar.f434887h + ", baseBoxMsg.selfLike:" + cVar.f434886g + ", payload.is_self_like:" + uc1Var.f411483i;
                        kotlin.jvm.internal.o.g(str5, "str");
                        m2.j("Finder.BoxDataStore", "localLikeLog ".concat(str5), null);
                    }
                }
                if (cVar.f434886g && cVar.f434885f < 1) {
                    cVar.f434885f = 1;
                }
                if (ylVar != null && (linkedList = ylVar.f415307g) != null) {
                    Iterator it6 = linkedList.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it6.next();
                        xa1 xa1Var2 = ((em) next).f398283d;
                        if ((xa1Var2 == null || cVar.f434884e.getLong(12) != xa1Var2.getLong(12)) ? z17 : true) {
                            break;
                        }
                    }
                    em emVar = (em) next;
                    if (emVar != null) {
                        emVar.f398285f = cVar.f434885f;
                        emVar.f398286g = cVar.f434886g;
                        if (z16) {
                            emVar.f398287h = true;
                        }
                        StringBuilder sb7 = new StringBuilder("updateLikeMsg seq:");
                        xa1 xa1Var3 = emVar.f398283d;
                        sb7.append(xa1Var3 != null ? Long.valueOf(xa1Var3.getLong(12)) : null);
                        sb7.append(" likeCount:");
                        sb7.append(cVar.f434885f);
                        sb7.append(", selfLike:");
                        sb7.append(cVar.f434886g);
                        sb7.append(", selfOp:");
                        sb7.append(emVar.f398287h);
                        String str6 = sb7.toString();
                        kotlin.jvm.internal.o.g(str6, "str");
                        m2.j("Finder.BoxDataStore", "memDataLog ".concat(str6), null);
                    }
                }
                b(str + ", boxCommentLikeTrack update likeCount:" + uc1Var.f411481g + ", show:" + uc1Var.f411482h + ", for " + cVar.g());
                StringBuilder sb8 = new StringBuilder();
                sb8.append(str);
                sb8.append(", notifier update index:");
                int i26 = i16;
                sb8.append(i26);
                sb8.append(", msg:");
                sb8.append(cVar.g());
                b(sb8.toString());
                if (oVar == null) {
                    return true;
                }
                ((o62.y) oVar).f(new t(j0Var.f434920a, i26, 1, 101));
                return true;
            }
        }
        return true;
    }

    public final boolean h(xa1 updateInfo) {
        j0 j0VarD;
        kotlin.jvm.internal.o.g(updateInfo, "updateInfo");
        kg1 kg1Var = (kg1) updateInfo.getCustom(8);
        boolean z16 = true;
        String string = kg1Var != null ? kg1Var.getString(1) : null;
        if (string != null && string.length() != 0) {
            z16 = false;
        }
        if (z16 || (j0VarD = d(string)) == null) {
            return false;
        }
        return g("selfLike", j0VarD.f434923d, j0VarD, updateInfo, (o) this.f434909d.get(string), true);
    }
}
