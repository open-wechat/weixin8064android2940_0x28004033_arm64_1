package z04;

import android.content.Context;
import bv4.n0;
import c94.v;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import dx0.j;
import f74.u4;
import gf5.fz;
import gf5.jx;
import gf5.lw;
import gf5.sy;
import gf5.vc0;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import pa0.m4;
import vj.k9;
import wq4.a96;
import wq4.r50;
import wq4.rh4;

/* loaded from: classes7.dex */
public abstract class f {
    public static final HashMap a(fz fzVar) {
        lw lwVarB;
        sy syVarG;
        SnsMethodCalculate.markStartTimeMs("buildTingListenMenuReportParams", "com.tencent.mm.plugin.sns.util.TingSnsUtils");
        HashMap map = new HashMap();
        map.put("view_id", "tyt_listen_later");
        vc0 vc0Var = vc0.TingScene_UnDefined;
        map.put("currscene", Integer.valueOf(j.CTRL_INDEX));
        map.put("which_button", 51);
        String url = null;
        String tid = (fzVar == null || (syVarG = fzVar.g()) == null) ? null : syVarG.getTid();
        if (tid == null) {
            tid = "";
        }
        map.put("actionfinderfeedid", tid);
        if (fzVar != null && (lwVarB = fzVar.b()) != null) {
            url = lwVarB.getUrl();
        }
        map.put("actionbizinfo", u4.f(url));
        SnsMethodCalculate.markEndTimeMs("buildTingListenMenuReportParams", "com.tencent.mm.plugin.sns.util.TingSnsUtils");
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(android.content.Context r8, com.tencent.mm.protocal.protobuf.TimeLineObject r9, android.view.ContextMenu r10) {
        /*
            java.lang.String r0 = "checkAddLaterListenMenu"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.util.TingSnsUtils"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "context"
            kotlin.jvm.internal.o.g(r8, r2)
            java.lang.String r2 = "menu"
            kotlin.jvm.internal.o.g(r10, r2)
            if (r9 != 0) goto L18
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        L18:
            java.lang.String r2 = "canAddLaterListenMenu"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            java.lang.Class<vj.q8> r3 = vj.q8.class
            bv4.m r3 = bv4.n0.c(r3)
            vj.q8 r3 = (vj.q8) r3
            pa0.z2 r3 = (pa0.z2) r3
            boolean r3 = r3.da()
            r4 = 0
            if (r3 != 0) goto L32
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            goto L54
        L32:
            wq4.r50 r3 = r9.ContentObj
            if (r3 == 0) goto L39
            wq4.rh4 r3 = r3.f408762w
            goto L3a
        L39:
            r3 = 0
        L3a:
            if (r3 != 0) goto L40
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            goto L54
        L40:
            r5 = 18
            int r3 = r3.getInteger(r5)
            boolean r3 = x74.l.g(r3)
            if (r3 == 0) goto L51
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            r2 = 1
            goto L55
        L51:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
        L54:
            r2 = r4
        L55:
            if (r2 == 0) goto L97
            java.lang.Class<vj.d8> r2 = vj.d8.class
            bv4.m r2 = bv4.n0.c(r2)
            vj.d8 r2 = (vj.d8) r2
            pa0.q1 r2 = (pa0.q1) r2
            boolean r2 = r2.ga()
            if (r2 == 0) goto L6b
            r2 = 2131778359(0x7f105b37, float:1.9188245E38)
            goto L6e
        L6b:
            r2 = 2131778335(0x7f105b1f, float:1.9188196E38)
        L6e:
            r3 = 33
            java.lang.String r8 = r8.getString(r2)
            r10.add(r4, r3, r4, r8)
            gf5.kb0 r8 = com.tencent.mm.plugin.sns.ui.vk.d(r9)
            gf5.fz r8 = r8.d()
            java.util.HashMap r5 = a(r8)
            java.lang.Class<lq1.v> r8 = lq1.v.class
            bv4.m r8 = bv4.n0.c(r8)
            lq1.v r8 = (lq1.v) r8
            java.lang.String r3 = "view_exp"
            r4 = 0
            r6 = 5
            r7 = 0
            r2 = r8
            kq1.a r2 = (kq1.a) r2
            r2.Qb(r3, r4, r5, r6, r7)
        L97:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z04.f.b(android.content.Context, com.tencent.mm.protocal.protobuf.TimeLineObject, android.view.ContextMenu):void");
    }

    public static final boolean c(Context context, TimeLineObject timeLineObject, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("checkSupportTingMsg", "com.tencent.mm.plugin.sns.util.TingSnsUtils");
        o.g(context, "context");
        if (timeLineObject == null) {
            SnsMethodCalculate.markEndTimeMs("checkSupportTingMsg", "com.tencent.mm.plugin.sns.util.TingSnsUtils");
            return false;
        }
        r50 r50Var = timeLineObject.ContentObj;
        rh4 rh4Var = r50Var.f408762w;
        if (rh4Var == null) {
            SnsMethodCalculate.markEndTimeMs("checkSupportTingMsg", "com.tencent.mm.plugin.sns.util.TingSnsUtils");
            return false;
        }
        int i16 = r50Var.f408747e;
        if (i16 == 47) {
            k9 k9Var = (k9) n0.c(k9.class);
            int integer = rh4Var.getInteger(18);
            ((m4) k9Var).getClass();
            boolean zB = v.b(context, integer, z16);
            SnsMethodCalculate.markEndTimeMs("checkSupportTingMsg", "com.tencent.mm.plugin.sns.util.TingSnsUtils");
            return zB;
        }
        if (i16 != 48) {
            SnsMethodCalculate.markEndTimeMs("checkSupportTingMsg", "com.tencent.mm.plugin.sns.util.TingSnsUtils");
            return false;
        }
        a96 a96Var = r50Var.A;
        if (a96Var == null) {
            SnsMethodCalculate.markEndTimeMs("checkSupportTingMsg", "com.tencent.mm.plugin.sns.util.TingSnsUtils");
            return false;
        }
        jx jxVarU = x74.d.u(a96Var.f394558e);
        if (jxVarU == null) {
            SnsMethodCalculate.markEndTimeMs("checkSupportTingMsg", "com.tencent.mm.plugin.sns.util.TingSnsUtils");
            return false;
        }
        k9 k9Var2 = (k9) n0.c(k9.class);
        int i17 = jxVarU.f241433n;
        ((m4) k9Var2).getClass();
        boolean zA = v.a(context, i17, z16);
        SnsMethodCalculate.markEndTimeMs("checkSupportTingMsg", "com.tencent.mm.plugin.sns.util.TingSnsUtils");
        return zA;
    }

    public static final boolean d(Context context, TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("isSupportTingMsg", "com.tencent.mm.plugin.sns.util.TingSnsUtils");
        o.g(context, "context");
        if (timeLineObject == null) {
            SnsMethodCalculate.markEndTimeMs("isSupportTingMsg", "com.tencent.mm.plugin.sns.util.TingSnsUtils");
            return false;
        }
        boolean zC = c(context, timeLineObject, false);
        SnsMethodCalculate.markEndTimeMs("isSupportTingMsg", "com.tencent.mm.plugin.sns.util.TingSnsUtils");
        return zC;
    }
}
