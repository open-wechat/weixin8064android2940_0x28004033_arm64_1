package zb0;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.gx6;
import wq4.r30;

/* loaded from: classes6.dex */
public class j2 implements y34.j {
    @Override // y34.j
    public void I5(Context context, MultiTaskInfo multiTaskInfo) {
        int i16 = mk4.d.D;
        gx6 gx6Var = new gx6();
        try {
            gx6Var.parseFrom(multiTaskInfo.field_data);
            String str = multiTaskInfo.field_id;
            String string = gx6Var.getString(1);
            m2.j("MicroMsg.WebMultiTaskHelper", "handleClicked, url:%s", string);
            int integer = gx6Var.getInteger(19);
            Intent intent = new Intent();
            try {
                r30 r30Var = new r30();
                r30Var.set(2, Boolean.TRUE);
                intent.putExtra("key_multi_task_common_info", r30Var.toByteArray());
            } catch (Exception e16) {
                m2.n("MicroMsg.WebMultiTaskHelper", e16, "onTaskBarItemClicked", new Object[0]);
            }
            ((com.tencent.mm.plugin.multitask.p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).getClass();
            s93.d.b(intent, gx6Var);
            intent.putExtra("rawUrl", string);
            intent.putExtra("minimize_secene", 0);
            intent.putExtra("float_ball_key", str);
            intent.putExtra("key_enable_teen_mode_check", true);
            intent.putExtra("key_enable_fts_quick", true);
            intent.putExtra("webpageTitle", gx6Var.getString(4));
            if (integer > -1) {
                boolean z16 = integer == 5 || integer == 16;
                int integer2 = gx6Var.getInteger(13);
                int integer3 = gx6Var.getInteger(14);
                ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
                if (com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1.e(integer2)) {
                    if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).M(context == null ? a3.f181960a : context, string, integer, z16, integer2, integer3, intent)) {
                        m2.j("MicroMsg.WebMultiTaskHelper", "openWebPage, use fast Load", null);
                        return;
                    }
                }
            }
            oq4.l.j(context == null ? a3.f181960a : context, "webview", ".ui.tools.WebViewUI", intent, null);
            com.tencent.mm.plugin.webview.ui.tools.floatball.h0 h0Var = com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174146a;
            com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174149d.remove(multiTaskInfo.field_id);
        } catch (Throwable th6) {
            m2.e("MicroMsg.WebMultiTaskHelper", "WebMultiTaskData parse fail", th6);
        }
    }

    @Override // y34.j
    public void b0(MultiTaskInfo multiTaskInfo) {
        multiTaskInfo.field_showData.getString(1);
        gx6 gx6Var = new gx6();
        try {
            gx6Var.parseFrom(multiTaskInfo.field_data);
            int integer = gx6Var.getInteger(19);
            String string = gx6Var.getString(1);
            if (integer > -1 && !x8.K0(string)) {
                gx6Var.getString(9);
                int integer2 = gx6Var.getInteger(13);
                multiTaskInfo.field_showData.getString(1);
                ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).d(string, integer, integer2, new Object[0]);
            }
            com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174146a.e(multiTaskInfo);
        } catch (Throwable th6) {
            m2.e("WvTaskBarEventListener", "WebMultiTaskData parse fail", th6);
        }
    }

    @Override // y34.j
    public void h0(MultiTaskInfo multiTaskInfo) {
        multiTaskInfo.field_showData.getString(1);
        com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174146a.f(multiTaskInfo);
    }
}
