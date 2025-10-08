package yi3;

import android.app.Activity;
import android.content.Context;
import bv4.n0;
import kk3.o0;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.b0;
import ph5.c1;
import q90.b5;
import r90.t4;

/* loaded from: classes6.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f437074a = new f();

    public final String a(o0 launchType) {
        o.g(launchType, "launchType");
        int iOrdinal = launchType.ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? "" : "go_miaojian_template_previewpage" : "go_miaojian_video_editpage" : "go_miaojian_more_template_page" : "go_miaojian_template_selectpage";
    }

    public final void b(Context context, o0 launchType) {
        o.g(context, "context");
        o.g(launchType, "launchType");
        if (context instanceof Activity) {
            lq1.a.b((Activity) context, "view_clk", c1.j(new l("view_id", a(launchType)), new l("sns_publish_sessionid", ((b5) ((t4) n0.c(t4.class))).aa())), b0.c(29594), false, true);
        }
    }

    public final void c(Context context, o0 launchType) {
        o.g(context, "context");
        o.g(launchType, "launchType");
        if (context instanceof Activity) {
            lq1.a.b((Activity) context, "view_exp", c1.j(new l("view_id", a(launchType)), new l("sns_publish_sessionid", ((b5) ((t4) n0.c(t4.class))).aa())), b0.c(29594), false, true);
        }
    }
}
