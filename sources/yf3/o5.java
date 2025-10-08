package yf3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetSnsTagListEvent;

/* loaded from: classes7.dex */
public class o5 extends k6 {
    public o5(Context context) {
        super(context, new i7(context));
        new GetSnsTagListEvent().e();
    }

    public static void e() {
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).R0("feedsapp");
        ((com.tencent.mm.storage.q3) nt0.n8.b().s()).k("feedsapp");
    }

    @Override // yf3.k6
    public void a(boolean z16) {
        int i16 = z16 ? R.string.iwq : R.string.iww;
        Context context = this.f435693d;
        new com.tencent.mm.sdk.platformtools.e4(new m5(z16, null, tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(i16), true, true, null)), false).c(1500L, 1500L);
    }

    @Override // vo4.a
    public boolean b(String str) {
        boolean zEquals = "contact_info_plugin_view".equals(str);
        Context context = this.f435693d;
        if (zEquals) {
            Intent intent = new Intent();
            intent.putExtra("sns_timeline_NeedFirstLoadint", true);
            ((q90.t4) ((r90.p4) bv4.n0.c(r90.p4.class))).Ba(context, intent);
            return true;
        }
        if ("contact_info_plugin_outsize".equals(str)) {
            Intent intent2 = new Intent();
            intent2.putExtra("k_sns_tag_id", 4L);
            oq4.l.j(context, "sns", ".ui.SnsBlackDetailUI", intent2, null);
        }
        if ("contact_info_plugin_black".equals(str)) {
            Intent intent3 = new Intent();
            intent3.putExtra("k_sns_tag_id", 5L);
            oq4.l.j(context, "sns", ".ui.SnsTagDetailUI", intent3, null);
        }
        if (str.equals("contact_info_plugin_uninstall")) {
            Context context2 = this.f435693d;
            tw4.e1.z(context2, context2.getString(R.string.iwt), "", context.getString(R.string.f46539yp), context.getString(R.string.f46319sg), new n5(this), null);
            return true;
        }
        if ("contact_info_plugin_clear_data".equals(str)) {
            tw4.e1.z(context, context.getString(R.string.bcu), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new i6(this), null);
            return true;
        }
        if (str.equals("contact_info_plugin_install")) {
            a(true);
            return true;
        }
        if (str.equals("contact_info_plugin_uninstall")) {
            tw4.e1.z(context, context.getString(R.string.iws), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new j6(this), null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetPlugin", "handleEvent : unexpected key = ".concat(str), null);
        return false;
    }
}
