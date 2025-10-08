package yc2;

import android.app.Activity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import dz0.pa;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;
import sf2.j5;
import x52.nl;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a */
    public final x f433800a;

    /* renamed from: b */
    public final a0 f433801b;

    public d() {
        b bVar = new b(this);
        this.f433800a = new x(bVar);
        this.f433801b = new a0(bVar);
    }

    public final String a(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = str.length() == 0 ? new JSONObject() : new JSONObject(wk5.i0.r(str, ";", ",", false));
            jSONObject.put(str2, str3);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return wk5.i0.r(string, ",", ";", false);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("HABBYGE-MALI.Audience21053Report", "append extra " + str2 + " : " + str3 + " failed", null);
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String b(com.tencent.mm.protocal.protobuf.FinderObject r12) {
        /*
            r11 = this;
            r0 = 0
            if (r12 == 0) goto L57
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r1 = r12.getObjectDesc()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L14
            int r1 = r1.getMediaType()
            r4 = 9
            if (r1 != r4) goto L14
            r2 = r3
        L14:
            if (r2 == 0) goto L17
            goto L18
        L17:
            r12 = r0
        L18:
            if (r12 == 0) goto L57
            java.util.LinkedList r1 = r12.getFriendCommentList()
            if (r1 == 0) goto L2b
            boolean r2 = r1.isEmpty()
            r2 = r2 ^ r3
            if (r2 == 0) goto L28
            goto L29
        L28:
            r1 = r0
        L29:
            if (r1 != 0) goto L55
        L2b:
            wq4.zd2 r12 = r12.getObject_extend()
            if (r12 == 0) goto L54
            r1 = 12
            com.tencent.mm.protobuf.f r12 = r12.getCustom(r1)
            wq4.le2 r12 = (wq4.le2) r12
            if (r12 == 0) goto L54
            r1 = 10
            com.tencent.mm.protobuf.f r12 = r12.getCustom(r1)
            wq4.se2 r12 = (wq4.se2) r12
            if (r12 == 0) goto L54
            r1 = 3
            java.util.LinkedList r1 = r12.getList(r1)
            if (r1 == 0) goto L54
            boolean r12 = r1.isEmpty()
            r12 = r12 ^ r3
            if (r12 == 0) goto L54
            goto L55
        L54:
            r1 = r0
        L55:
            r2 = r1
            goto L58
        L57:
            r2 = r0
        L58:
            if (r2 == 0) goto L69
            java.lang.String r3 = "#"
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            yc2.a r8 = yc2.a.f433708d
            r9 = 30
            r10 = 0
            java.lang.String r0 = ph5.n0.e0(r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L69:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: yc2.d.b(com.tencent.mm.protocal.protobuf.FinderObject):java.lang.String");
    }

    public final String c(long j16, long j17) {
        String strBa = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Ba(j16, (int) j17);
        if (x8.K0(strBa)) {
            tb2.e eVar = tb2.e.f363001m;
            strBa = String.valueOf(eVar != null ? ((zd2.x0) eVar.a(zd2.x0.class)).f444322v : null);
            if (x8.K0(strBa)) {
                strBa = ((p0) bv4.n0.c(p0.class)).f434221s;
            }
        }
        return strBa != null ? wk5.i0.r(strBa, ",", ";", false) : "";
    }

    public final String d(u1 u1Var, String str) {
        if (u1Var != u1.f434586f && u1Var != u1.f434587g && u1Var != u1.f434591n && u1Var != u1.f434595r) {
            return str;
        }
        WeakReference weakReference = com.tencent.mm.plugin.finder.assist.w1.f97147b;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        if (activity == null) {
            return str;
        }
        int iD = nk.d(activity);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.Audience21053Report", "insertFullScreenStateToChnlExtra navigationBarHeight:" + iD + " navigationBarHeight=" + iD, null);
        return a(str, "system_navigat_height", String.valueOf(iD));
    }

    public final String e(String str, String str2) throws JSONException {
        int i16 = 1;
        if (str2.length() == 0) {
            return str;
        }
        try {
            JSONObject jSONObject = str.length() == 0 ? new JSONObject() : new JSONObject(wk5.i0.r(str, ";", ",", false));
            int i17 = com.tencent.mm.storage.d3.E4(str2) ? 2 : 1;
            if (!nt0.b2.Q(str2)) {
                i16 = 0;
            }
            jSONObject.put("session_type", i17);
            jSONObject.put("is_enterprise", i16);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return wk5.i0.r(string, ",", ";", false);
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1038:0x0795  */
    /* JADX WARN: Removed duplicated region for block: B:1055:0x08c7 A[LOOP:7: B:1030:0x077e->B:1055:0x08c7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1056:0x08e7  */
    /* JADX WARN: Removed duplicated region for block: B:1060:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:1065:0x092b  */
    /* JADX WARN: Removed duplicated region for block: B:1094:0x027c A[EDGE_INSN: B:1094:0x027c->B:679:0x027c BREAK  A[LOOP:0: B:655:0x011a->B:677:0x0254], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1124:0x08f0 A[EDGE_INSN: B:1124:0x08f0->B:1057:0x08f0 BREAK  A[LOOP:7: B:1030:0x077e->B:1055:0x08c7], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:663:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:677:0x0254 A[LOOP:0: B:655:0x011a->B:677:0x0254, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:678:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:682:0x028a  */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r0v56, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v75 */
    /* JADX WARN: Type inference failed for: r0v76 */
    /* JADX WARN: Type inference failed for: r0v77 */
    /* JADX WARN: Type inference failed for: r0v78 */
    /* JADX WARN: Type inference failed for: r14v41 */
    /* JADX WARN: Type inference failed for: r14v42 */
    /* JADX WARN: Type inference failed for: r14v43, types: [com.tencent.mm.view.recyclerview.WxRecyclerAdapter] */
    /* JADX WARN: Type inference failed for: r14v44 */
    /* JADX WARN: Type inference failed for: r14v45 */
    /* JADX WARN: Type inference failed for: r14v67 */
    /* JADX WARN: Type inference failed for: r14v68 */
    /* JADX WARN: Type inference failed for: r14v69, types: [pp2.wa] */
    /* JADX WARN: Type inference failed for: r14v70 */
    /* JADX WARN: Type inference failed for: r14v71 */
    /* JADX WARN: Type inference failed for: r14v81 */
    /* JADX WARN: Type inference failed for: r14v82 */
    /* JADX WARN: Type inference failed for: r14v85 */
    /* JADX WARN: Type inference failed for: r14v86 */
    /* JADX WARN: Type inference failed for: r1v80 */
    /* JADX WARN: Type inference failed for: r1v81, types: [yc2.x] */
    /* JADX WARN: Type inference failed for: r1v90 */
    /* JADX WARN: Type inference failed for: r2v134, types: [com.tencent.mm.view.recyclerview.WxRecyclerAdapter] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(androidx.recyclerview.widget.RecyclerView r62, yc2.u1 r63, java.lang.String r64, yc2.w r65, int r66, long r67, int r69) {
        /*
            Method dump skipped, instructions count: 2458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yc2.d.f(androidx.recyclerview.widget.RecyclerView, yc2.u1, java.lang.String, yc2.w, int, long, int):void");
    }

    public final void g(j5 feed, int i16, u1 actionType, String commentscene, String clickSubTabContextId, String chnlExtra) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        kotlin.jvm.internal.o.g(clickSubTabContextId, "clickSubTabContextId");
        kotlin.jvm.internal.o.g(chnlExtra, "chnlExtra");
        long itemId = feed.getItemId();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strS = fx1.b.s(itemId);
        b0 b0Var = d0.A;
        h65.c cVarA = b0Var.a(feed);
        boolean z16 = feed instanceof BaseFinderFeed;
        String userName = z16 ? ((BaseFinderFeed) feed).getFeedObject().getUserName() : "";
        kotlin.jvm.internal.o.d(strS);
        Object objA = cVarA.a(0);
        kotlin.jvm.internal.o.f(objA, "$1(...)");
        long jLongValue = ((Number) objA).longValue();
        Object objA2 = cVarA.a(1);
        kotlin.jvm.internal.o.f(objA2, "$2(...)");
        int iIntValue = ((Number) objA2).intValue();
        String strB = b0Var.b(feed);
        c0 c0Var = c0.f433764d;
        Object objA3 = cVarA.a(2);
        kotlin.jvm.internal.o.f(objA3, "$3(...)");
        d0 d0Var = new d0(feed, userName, i16, strS, itemId, jLongValue, actionType, commentscene, iIntValue, strB, c0Var, true, ((Boolean) objA3).booleanValue(), 0, null, clickSubTabContextId, chnlExtra, null, 0L, null, 0, 0L, 0, null, null, null, 67002368, null);
        nl nlVar = nl.f420402a;
        boolean z17 = ((Number) ((o32.g) ((oh5.n) nl.D0).getValue()).p()).intValue() == 1;
        if (z16 && z17) {
            h(d0Var, ((BaseFinderFeed) feed).getFeedObject().getFeedObject().getSessionBuffer());
        } else {
            h(d0Var, null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x01c6 A[PHI: r10
  0x01c6: PHI (r10v6 java.lang.String) = (r10v5 java.lang.String), (r10v45 java.lang.String) binds: [B:299:0x015a, B:305:0x0167] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x01da A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x01f8 A[Catch: Exception -> 0x022d, TryCatch #1 {Exception -> 0x022d, blocks: (B:326:0x01e7, B:334:0x01f8, B:336:0x0205, B:335:0x01fe), top: B:438:0x01e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x01fe A[Catch: Exception -> 0x022d, TryCatch #1 {Exception -> 0x022d, blocks: (B:326:0x01e7, B:334:0x01f8, B:336:0x0205, B:335:0x01fe), top: B:438:0x01e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0374 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:438:0x01e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(yc2.d0 r27, java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 1420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yc2.d.h(yc2.d0, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(yc2.u1 r24, int r25, java.lang.String r26, com.tencent.mm.plugin.finder.storage.FeedData r27, wq4.al2 r28) {
        /*
            Method dump skipped, instructions count: 751
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yc2.d.i(yc2.u1, int, java.lang.String, com.tencent.mm.plugin.finder.storage.FeedData, wq4.al2):void");
    }
}
