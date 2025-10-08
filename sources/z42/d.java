package z42;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.tp;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import fk2.f3;
import lq1.v;
import oh5.l;
import org.json.JSONException;
import ph5.c1;
import sf2.i2;
import wk5.i0;
import wq4.al2;
import x52.nl;
import y42.l0;
import y42.o;

/* loaded from: classes2.dex */
public class d extends o {

    /* renamed from: h, reason: collision with root package name */
    public long f441916h;

    /* renamed from: i, reason: collision with root package name */
    public String f441917i = "";

    @Override // y42.k, y42.u2
    public void e(boolean z16, s0 holder, View jumpView, l0 infoEx) {
        BaseFinderFeed baseFinderFeed;
        String necessary_params;
        String str = "";
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.e(z16, holder, jumpView, infoEx);
        if (z16) {
            this.f441916h = System.currentTimeMillis();
            NativeInfo native_info = infoEx.f429607a.getNative_info();
            if (native_info != null && (necessary_params = native_info.getNecessary_params()) != null) {
                try {
                    lf0.g gVar = new lf0.g(necessary_params);
                    try {
                    } catch (Exception e16) {
                        m2.m("safeGetString", "", e16);
                    }
                    String string = gVar.has("object_id") ? gVar.getString("object_id") : null;
                    if (string != null) {
                        str = string;
                    }
                    this.f441917i = str;
                } catch (JSONException unused) {
                    m2.e("FinderJumperLivingBaseEventHandler", "Failed to parse JSON from necessary_params:".concat(necessary_params), null);
                }
            }
        }
        if (z16 && ((Number) nl.f420402a.e().p()).intValue() == 1 && (baseFinderFeed = infoEx.f429616f) != null) {
            i2 i2Var = sf2.m2.f355463f;
            sf2.m2 m2VarA = i2Var.a();
            sf2.m2 m2VarA2 = i2Var.a();
            long id6 = baseFinderFeed.getFeedObject().getId();
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            m2VarA.h(0, m2VarA2.c(id6, ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).f126830m), null, null, jumpView);
        }
    }

    @Override // y42.k, y42.u2
    public void i(s0 holder, View jumpView, l0 infoEx) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.i(holder, jumpView, infoEx);
        BaseFinderFeed baseFinderFeed = infoEx.f429616f;
        if (baseFinderFeed != null) {
            tp.f125102f.b(jumpView, baseFinderFeed, "view_exp");
        }
    }

    @Override // y42.o, y42.k
    public void s(s0 holder, View jumpView, l0 infoEx) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.s(holder, jumpView, infoEx);
        BaseFinderFeed baseFinderFeed = infoEx.f429616f;
        if (baseFinderFeed != null) {
            tp.f125102f.b(jumpView, baseFinderFeed, "view_clk");
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            if (al2VarJ3 != null) {
                ((kq1.a) ((v) n0.c(v.class))).gc("feed_living_item", "view_clk", c1.j(new l("feed_id", ah0.v.t(baseFinderFeed.getItemId())), new l("finder_context_id", al2VarJ3.getString(1)), new l("finder_tab_context_id", al2VarJ3.getString(2)), new l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5))), new l("session_buffer", i0.r(((f3) n0.c(f3.class)).Md(baseFinderFeed.getItemId(), al2VarJ3.getInteger(5)), ",", ";", false)), new l("expose_time_ms", Long.valueOf(System.currentTimeMillis() - this.f441916h)), new l("live_object_id", this.f441917i), new l("finder_username", baseFinderFeed.getFeedObject().getUserName()), new l("extra_info", al2VarJ3.getString(11))), 1, false);
            }
        }
    }
}
