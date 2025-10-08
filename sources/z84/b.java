package z84;

import android.util.Base64;
import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.f2;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.wechat.aff.newlife.FinderCmdItem;
import dz0.w6;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import pa0.a4;
import pa0.e4;
import pp2.f5;
import pp2.z8;
import vj.f9;
import vj.j9;
import wq4.fl2;
import wq4.gl2;
import wq4.jq2;
import wq4.kr2;
import wq4.lk2;
import wq4.mq2;
import yh.l0;

/* loaded from: classes9.dex */
public final class b implements a {
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(wq4.fl2 r11) {
        /*
            r10 = this;
            r0 = 0
            java.util.LinkedList r11 = r11.getList(r0)
            java.lang.String r1 = "getRevoke_tab_tips_info(...)"
            kotlin.jvm.internal.o.f(r11, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r3 = ph5.d0.q(r11, r2)
            r1.<init>(r3)
            java.util.Iterator r11 = r11.iterator()
        L19:
            boolean r3 = r11.hasNext()
            if (r3 == 0) goto L2d
            java.lang.Object r3 = r11.next()
            wq4.gl2 r3 = (wq4.gl2) r3
            java.lang.String r3 = r3.getString(r0)
            r1.add(r3)
            goto L19
        L2d:
            java.util.Iterator r11 = r1.iterator()
        L31:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto Lf8
            java.lang.Object r0 = r11.next()
            java.lang.String r0 = (java.lang.String) r0
            r1 = 0
            if (r0 == 0) goto La1
            java.lang.String r3 = "Listen.Entrance"
            java.lang.String r4 = "Listen.MentionEntrance"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}
            java.util.List r3 = ph5.c0.i(r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            int r5 = ph5.d0.q(r3, r2)
            r4.<init>(r5)
            java.util.Iterator r3 = r3.iterator()
        L59:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L7b
            java.lang.Object r5 = r3.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Class<pp2.f5> r6 = pp2.f5.class
            bv4.m r6 = bv4.n0.c(r6)
            pp2.f5 r6 = (pp2.f5) r6
            dz0.w6 r6 = (dz0.w6) r6
            pp2.z8 r6 = r6.ke()
            com.tencent.mm.plugin.finder.extension.reddot.ra r5 = r6.I0(r5)
            r4.add(r5)
            goto L59
        L7b:
            java.util.Iterator r3 = r4.iterator()
        L7f:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L99
            java.lang.Object r4 = r3.next()
            r5 = r4
            com.tencent.mm.plugin.finder.extension.reddot.ra r5 = (com.tencent.mm.plugin.finder.extension.reddot.ra) r5
            if (r5 == 0) goto L91
            java.lang.String r5 = r5.field_revokeId
            goto L92
        L91:
            r5 = r1
        L92:
            boolean r5 = kotlin.jvm.internal.o.b(r5, r0)
            if (r5 == 0) goto L7f
            goto L9a
        L99:
            r4 = r1
        L9a:
            com.tencent.mm.plugin.finder.extension.reddot.ra r4 = (com.tencent.mm.plugin.finder.extension.reddot.ra) r4
            if (r4 == 0) goto La1
            wq4.lk2 r3 = r4.field_ctrInfo
            goto La2
        La1:
            r3 = r1
        La2:
            if (r3 == 0) goto L31
            java.util.LinkedList r4 = r3.f404137g
            java.lang.String r5 = "show_infos"
            kotlin.jvm.internal.o.f(r4, r5)
            java.util.Iterator r4 = r4.iterator()
        Lb0:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L31
            java.lang.Object r5 = r4.next()
            wq4.kr2 r5 = (wq4.kr2) r5
            java.lang.Class<vj.f9> r6 = vj.f9.class
            bv4.m r6 = bv4.n0.c(r6)
            vj.f9 r6 = (vj.f9) r6
            if (r0 != 0) goto Lc9
            java.lang.String r7 = ""
            goto Lca
        Lc9:
            r7 = r0
        Lca:
            pa0.a4 r6 = (pa0.a4) r6
            r6.getClass()
            w84.c r6 = w84.c.f389853a
            java.lang.Object[] r6 = new java.lang.Object[]{r7}
            java.lang.String r8 = "MicroMsg.TingRedDotReporter"
            java.lang.String r9 = "reportTingRedDotRevoked [%s]"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r9, r6)
            r6 = 4
            java.util.Map r5 = w84.c.b(r3, r5, r1, r6, r1)
            java.lang.String r6 = "view_id"
            java.lang.String r8 = "tyt_reddot"
            r5.put(r6, r8)
            java.lang.String r6 = "tab_tips_revoke_id"
            r5.put(r6, r7)
            java.lang.String r6 = "red_dot_revoked"
            w84.c.d(r6, r5)
            goto Lb0
        Lf8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z84.b.a(wq4.fl2):void");
    }

    public void b(FinderCmdItem cmdItem, int i16) {
        o.g(cmdItem, "cmdItem");
        int i17 = cmdItem.cmdId;
        m2.j("MicroMsg.TingRedDotSyncHandler", "handleCmd cmdId: " + cmdItem.cmdId + ", scene: " + i16, null);
        switch (i17) {
            case CodecError.DEQUEUEINPUTBUFFER_ILLEGAL /* 40000 */:
                m2.j("MicroMsg.TingRedDotSyncHandler", "processTabTips", null);
                try {
                    jq2 jq2Var = new jq2();
                    g gVar = cmdItem.cmdBuf;
                    if (gVar != null) {
                        jq2Var.parseFrom(gVar.g());
                        d(jq2Var);
                        ((f2) ((w6) ((f5) n0.c(f5.class))).ke()).Z0(jq2Var, "ting_processTabTips");
                    } else {
                        m2.s("MicroMsg.TingRedDotSyncHandler", "processTabTips cmdBuf null", null);
                    }
                    break;
                } catch (Exception e16) {
                    m2.n("MicroMsg.TingRedDotSyncHandler", e16, "processTabTips exception", new Object[0]);
                    return;
                }
            case 40001:
                try {
                    fl2 fl2Var = new fl2();
                    g gVar2 = cmdItem.cmdBuf;
                    if (gVar2 != null) {
                        fl2Var.parseFrom(gVar2.g());
                        c(fl2Var);
                        a(fl2Var);
                        ((w6) ((f5) n0.c(f5.class))).ke().H0(fl2Var);
                    } else {
                        m2.s("MicroMsg.TingRedDotSyncHandler", "processRevokeTabTips cmdBuf null", null);
                    }
                    break;
                } catch (Exception e17) {
                    m2.n("MicroMsg.TingRedDotSyncHandler", e17, "processRevokeTabTips exception", new Object[0]);
                    return;
                }
        }
    }

    public final void c(fl2 fl2Var) {
        ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0("Listen.SlideOver");
        LinkedList list = fl2Var.getList(0);
        o.f(list, "getRevoke_tab_tips_info(...)");
        Iterator it = list.iterator();
        boolean z16 = false;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            gl2 gl2Var = (gl2) it.next();
            m2.j("MicroMsg.TingRedDotSyncHandler", "onRevokeTabTips revoke_id: " + gl2Var.getString(0), null);
            if (o.b(gl2Var.getString(0), raVarI0 != null ? raVarI0.field_revokeId : null)) {
                z16 = true;
            }
        }
        StringBuilder sb6 = new StringBuilder("onRevokeTabTips current.revokeId: ");
        sb6.append(raVarI0 != null ? raVarI0.field_revokeId : null);
        sb6.append(", needClearTaskBarRecommendData: ");
        sb6.append(z16);
        m2.j("MicroMsg.TingRedDotSyncHandler", sb6.toString(), null);
        if (z16) {
            ((e4) ((j9) n0.c(j9.class))).f325952f = null;
            y84.a.f432916a.f("key_taskbar_recommend_data");
        }
    }

    public final void d(jq2 jq2Var) {
        LinkedList<kr2> linkedList;
        kr2 kr2VarP0;
        LinkedList<mq2> list = jq2Var.getList(0);
        if (list != null) {
            for (mq2 mq2Var : list) {
                lk2 lk2Var = (lk2) mq2Var.getCustom(0);
                if (lk2Var != null && (linkedList = lk2Var.f404137g) != null) {
                    for (kr2 kr2Var : linkedList) {
                        if (!o.b(kr2Var != null ? kr2Var.f403377i : null, "Listen.Entrance")) {
                            if (o.b(kr2Var != null ? kr2Var.f403377i : null, "Listen.MentionEntrance")) {
                            }
                        }
                        lk2 lk2Var2 = (lk2) mq2Var.getCustom(0);
                        o.d(lk2Var2);
                        z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
                        String str = kr2Var.f403377i;
                        if (str == null) {
                            str = "";
                        }
                        ra raVarI0 = z8VarKe.I0(str);
                        if (raVarI0 != null) {
                            String str2 = kr2Var.f403377i;
                            kr2VarP0 = raVarI0.P0(str2 != null ? str2 : "");
                        } else {
                            kr2VarP0 = null;
                        }
                        f9 f9Var = (f9) n0.c(f9.class);
                        lk2 lk2Var3 = raVarI0 != null ? raVarI0.field_ctrInfo : null;
                        ((a4) f9Var).getClass();
                        w84.c cVar = w84.c.f389853a;
                        if (lk2Var3 != null && kr2VarP0 != null && w84.c.f389853a.c(kr2VarP0.f403377i)) {
                            Map mapB = w84.c.b(lk2Var3, kr2VarP0, null, 4, null);
                            JSONObject jSONObjectA = l0.a(w84.c.b(lk2Var2, kr2Var, null, 4, null));
                            if (jSONObjectA != null) {
                                String string = jSONObjectA.toString();
                                o.f(string, "toString(...)");
                                byte[] bytes = string.getBytes(wk5.c.f393260a);
                                o.f(bytes, "getBytes(...)");
                                String strEncodeToString = Base64.encodeToString(bytes, 2);
                                o.f(strEncodeToString, "encodeToString(...)");
                                mapB.put("base64_cover_reddot_info", strEncodeToString);
                            }
                            w84.c.d("red_dot_covered", mapB);
                        }
                    }
                }
            }
        }
    }
}
