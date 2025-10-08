package zd2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.coroutines.Continuation;
import wq4.hb4;
import wq4.o00;
import wq4.pd3;
import wq4.ua4;
import wq4.wa4;
import wq4.ws1;
import wq4.xa4;
import wq4.xs1;

/* loaded from: classes3.dex */
public final class r4 extends e {

    /* renamed from: p */
    public static final m4 f444050p = new m4(null);

    /* renamed from: f */
    public final String f444051f;

    /* renamed from: g */
    public final kotlinx.coroutines.flow.i2 f444052g;

    /* renamed from: h */
    public final ConcurrentHashMap f444053h;

    /* renamed from: i */
    public final kotlinx.coroutines.flow.i2 f444054i;

    /* renamed from: m */
    public n4 f444055m;

    /* renamed from: n */
    public final kotlinx.coroutines.flow.i2 f444056n;

    /* renamed from: o */
    public HashMap f444057o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f444051f = "Finder.LiveMilestoneLotterySlice";
        this.f444052g = kotlinx.coroutines.flow.h3.a(null);
        this.f444053h = new ConcurrentHashMap();
        this.f444054i = kotlinx.coroutines.flow.h3.a(null);
        this.f444056n = kotlinx.coroutines.flow.h3.a(null);
    }

    public final void A3(ws1 ws1Var, String str) {
        o00 o00Var;
        o00 o00Var2;
        LinkedList linkedList;
        Object next;
        LinkedList linkedList2;
        Object next2;
        LinkedList linkedList3;
        Object next3;
        String str2 = ws1Var.f413671d;
        boolean z16 = str2 == null || str2.length() == 0;
        String str3 = this.f444051f;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "addOrReplaceLotteryInfo lotteryId empty", null);
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f444053h;
        ws1 ws1Var2 = (ws1) concurrentHashMap.get(str2);
        if (ws1Var2 != null) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, str + ", addOrReplaceLotteryInfo replace", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str3, str + ", addOrReplaceLotteryInfo add", null);
        }
        if (ws1Var2 == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "diffLotteryInfo prev is null", null);
        } else {
            if (ah0.v.y(ws1Var2.f413674g, 1)) {
                ws1Var.f413674g |= 1;
            }
            xa4 xa4Var = ws1Var2.f413672e;
            xa4 xa4Var2 = ws1Var.f413672e;
            if (xa4Var != null && xa4Var2 != null && xa4Var2.f414165i < xa4Var.f414165i) {
                com.tencent.mm.sdk.platformtools.m2.j(str3, "curBaseInfo.participate_count " + xa4Var2.f414165i + " < preBaseInfo.participate_count " + xa4Var.f414165i, null);
                xa4Var2.f414165i = xa4Var.f414165i;
            }
            wa4 wa4Var = ws1Var2.f413675h;
            if (wa4Var == null || (linkedList3 = wa4Var.f413240f) == null) {
                o00Var = null;
            } else {
                Iterator it = linkedList3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next3 = null;
                        break;
                    } else {
                        next3 = it.next();
                        if (((o00) next3).getInteger(2) > 0) {
                            break;
                        }
                    }
                }
                o00Var = (o00) next3;
            }
            wa4 wa4Var2 = ws1Var.f413675h;
            if (wa4Var2 == null || (linkedList2 = wa4Var2.f413240f) == null) {
                o00Var2 = null;
            } else {
                Iterator it5 = linkedList2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next2 = null;
                        break;
                    } else {
                        next2 = it5.next();
                        if (((o00) next2).getInteger(2) > 0) {
                            break;
                        }
                    }
                }
                o00Var2 = (o00) next2;
            }
            if (o00Var != null && o00Var2 == null) {
                wa4 wa4Var3 = ws1Var.f413675h;
                if (wa4Var3 != null && (linkedList = wa4Var3.f413240f) != null) {
                    Iterator it6 = linkedList.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it6.next();
                            if (((o00) next).getInteger(0) == o00Var.getInteger(0)) {
                                break;
                            }
                        }
                    }
                    o00 o00Var3 = (o00) next;
                    if (o00Var3 != null) {
                        o00Var3.set(2, Integer.valueOf(o00Var.getInteger(2)));
                        if (o00Var3.getInteger(3) < o00Var.getInteger(3)) {
                            com.tencent.mm.sdk.platformtools.m2.j(str3, "current.select_count " + o00Var3.getInteger(3) + " < preVotedChoice.select_count " + o00Var.getInteger(3), null);
                            o00Var3.set(3, Integer.valueOf(o00Var.getInteger(3)));
                        }
                    }
                }
            } else if (o00Var != null && o00Var2 != null && o00Var2.getInteger(3) < o00Var.getInteger(3)) {
                com.tencent.mm.sdk.platformtools.m2.j(str3, "current2.select_count " + o00Var2.getInteger(3) + " < preVotedChoice.select_count " + o00Var.getInteger(3), null);
                o00Var2.set(3, Integer.valueOf(o00Var.getInteger(3)));
            }
        }
        if (ws1Var2 != null) {
            s4.a(ws1Var2, str3, "addOrReplaceLotteryInfo prev,");
        }
        s4.a(ws1Var, str3, "addOrReplaceLotteryInfo cur,");
        concurrentHashMap.put(str2, ws1Var);
    }

    public final Object B3(String lotteryId) {
        kotlin.jvm.internal.o.g(lotteryId, "lotteryId");
        HashMap map = this.f444057o;
        if (map != null) {
            return map.get(lotteryId);
        }
        return null;
    }

    public final n4 C3() {
        n4 n4Var;
        synchronized (this) {
            n4Var = this.f444055m;
        }
        return n4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object D3(java.lang.String r20, android.content.Context r21, boolean r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.r4.D3(java.lang.String, android.content.Context, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void E3(xs1 xs1Var, String tag, String prefix) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(xs1Var, "<this>");
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(prefix, "prefix");
        StringBuilder sb6 = new StringBuilder("FinderLiveMilestoneLotteryMetaInfo logInfo ");
        sb6.append(prefix);
        sb6.append(" wording:");
        sb6.append(xs1Var.f414608e);
        sb6.append(", title:");
        sb6.append(xs1Var.f414611h);
        sb6.append(", description:");
        sb6.append(xs1Var.f414612i);
        sb6.append(", color infos = ");
        LinkedList<ua4> linkedList = xs1Var.f414614n;
        if (linkedList != null) {
            arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            for (ua4 ua4Var : linkedList) {
                arrayList.add(ua4Var.f411443d + ": " + ua4Var.f411444e);
            }
        } else {
            arrayList = null;
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        LinkedList<hb4> infos = xs1Var.f414607d;
        kotlin.jvm.internal.o.f(infos, "infos");
        for (hb4 hb4Var : infos) {
            com.tencent.mm.sdk.platformtools.m2.j(tag, prefix + " infos, title:" + hb4Var.f400707d + ", button_status:" + hb4Var.f400710g + ", is_reserved:" + hb4Var.f400712i + ", is_attended:" + hb4Var.f400714n + ", sub_title:" + hb4Var.f400708e + ", start_time:" + hb4Var.f400709f + ", notice_id:" + hb4Var.f400711h + ", lottery_id:" + hb4Var.f400713m, null);
        }
    }

    public final o00 F3(String lotteryId, Integer num) {
        hb4 hb4Var;
        o00 o00Var;
        wa4 wa4Var;
        LinkedList linkedList;
        Object next;
        xa4 xa4Var;
        LinkedList linkedList2;
        Object next2;
        String str = this.f444051f;
        com.tencent.mm.sdk.platformtools.m2.j(str, "participateLottery lottery:" + lotteryId + ", choiceId:" + num, null);
        if (lotteryId == null || lotteryId.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.o(str, "participateLottery lotteryId empty", new Object[0]);
            return null;
        }
        xs1 xs1Var = (xs1) ((kotlinx.coroutines.flow.g3) this.f444052g).getValue();
        if (xs1Var == null || (linkedList2 = xs1Var.f414607d) == null) {
            hb4Var = null;
        } else {
            Iterator it = linkedList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
                if (kotlin.jvm.internal.o.b(((hb4) next2).f400713m, lotteryId)) {
                    break;
                }
            }
            hb4Var = (hb4) next2;
        }
        if (hb4Var != null) {
            hb4Var.f400714n = 1;
        }
        kotlin.jvm.internal.o.g(lotteryId, "lotteryId");
        ws1 ws1Var = (ws1) this.f444053h.get(lotteryId);
        if (ws1Var != null) {
            int i16 = ws1Var.f413674g;
            Pattern pattern = ah0.v.f3296a;
            ws1Var.f413674g = i16 | 1;
        }
        if (ws1Var != null && (xa4Var = ws1Var.f413672e) != null) {
            xa4Var.f414165i++;
        }
        if (num == null) {
            if (ws1Var != null) {
                s4.a(ws1Var, str, "participateLottery");
            }
            return null;
        }
        if (ws1Var == null || (wa4Var = ws1Var.f413675h) == null || (linkedList = wa4Var.f413240f) == null) {
            o00Var = null;
        } else {
            Iterator it5 = linkedList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
                if (((o00) next).getInteger(0) == num.intValue()) {
                    break;
                }
            }
            o00Var = (o00) next;
        }
        if (o00Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "participateLottery choiceId:" + num + " not exist", null);
        } else {
            o00Var.set(2, 1);
            o00Var.set(3, Integer.valueOf(o00Var.getInteger(3) + 1));
        }
        if (ws1Var != null) {
            s4.a(ws1Var, str, "participateLottery");
        }
        return o00Var;
    }

    public final Object G3(pd3 pd3Var, Class cls, Continuation continuation) {
        return f444050p.a(this.f444051f, ((v0) business(v0.class)).f444185n, ((x0) business(x0.class)).f444314n, ((x0) business(x0.class)).f444317q.getLong(0), ((x0) business(x0.class)).f444313m, pd3Var, cls, continuation);
    }

    public final void I3(ws1 lotteryInfo, boolean z16) {
        kotlin.jvm.internal.o.g(lotteryInfo, "lotteryInfo");
        A3(lotteryInfo, "getlivemsg");
        if (z16) {
            ((kotlinx.coroutines.flow.g3) this.f444056n).i(lotteryInfo);
        } else {
            ((kotlinx.coroutines.flow.g3) this.f444054i).i(lotteryInfo);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x007e A[EDGE_INSN: B:153:0x007e->B:117:0x007e BREAK  A[LOOP:1: B:90:0x0036->B:157:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[LOOP:1: B:90:0x0036->B:157:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J3(wq4.xs1 r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.r4.J3(wq4.xs1, boolean):void");
    }

    public final void K3(String lotteryId, Object resultInfo) {
        kotlin.jvm.internal.o.g(lotteryId, "lotteryId");
        kotlin.jvm.internal.o.g(resultInfo, "resultInfo");
        HashMap map = this.f444057o;
        if (map == null) {
            map = new HashMap();
        }
        this.f444057o = map;
        map.put(lotteryId, resultInfo);
        com.tencent.mm.sdk.platformtools.m2.j(this.f444051f, "setClaimed lotteryId:" + lotteryId + ',' + ah0.b0.g(resultInfo), null);
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        ((kotlinx.coroutines.flow.g3) this.f444052g).i(null);
        ((kotlinx.coroutines.flow.g3) this.f444054i).i(null);
        ((kotlinx.coroutines.flow.g3) this.f444056n).i(null);
        this.f444055m = null;
        this.f444053h.clear();
    }
}
