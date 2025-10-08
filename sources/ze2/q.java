package ze2;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.MegaVideoFlowLoader;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import lq1.v;
import ph5.c1;
import s65.q1;
import we2.u0;
import we2.x;
import we2.y;
import wq4.al2;
import ye2.f1;
import ye2.p0;

/* loaded from: classes2.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r f444451d;

    /* renamed from: e */
    public final /* synthetic */ af2.c f444452e;

    /* renamed from: f */
    public final /* synthetic */ int f444453f;

    public q(r rVar, af2.c cVar, int i16) {
        this.f444451d = rVar;
        this.f444452e = cVar;
        this.f444453f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/megavideo/topstory/flow/convert/SeeLaterCardConvert$setRecommendInfo$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v vVar = (v) n0.c(v.class);
        oh5.l[] lVarArr = new oh5.l[5];
        lVarArr[0] = new oh5.l("view_id", "remove_watch_later_card_icon");
        r rVar = this.f444451d;
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.e eVar = rVar.f444455e;
        if (eVar == null || (str = ((p0) eVar).f435181b) == null) {
            str = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", str);
        lVarArr[2] = new oh5.l("comment_scene", 281);
        af2.c feed = this.f444452e;
        lVarArr[3] = new oh5.l("feed_id", ah0.v.t(feed.getItemId()));
        lVarArr[4] = new oh5.l("session_buffer", feed.getFeedObject().getFeedObject().getSessionBuffer());
        ((kq1.a) vVar).Qb("view_clk", null, c1.j(lVarArr), 1, true);
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.e eVar2 = rVar.f444455e;
        if (eVar2 != null) {
            int i16 = this.f444453f;
            p0 p0Var = (p0) eVar2;
            kotlin.jvm.internal.o.g(feed, "feed");
            u0 u0Var = u0.f391426a;
            al2 al2VarL = p0Var.l();
            ye2.b bVar = p0Var.f435184e;
            q1 q1VarA = bVar != null ? ((f1) bVar).a() : null;
            MegaVideoFlowLoader loader = p0Var.j();
            String tag = p0Var.f435182c;
            kotlin.jvm.internal.o.g(tag, "tag");
            Activity context = p0Var.f435180a;
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(loader, "loader");
            i1 i1Var = new i1((Context) context, 1, false);
            i1Var.f198461i = new x(context);
            i1Var.f198469q = new y(tag, context, al2VarL, q1VarA, loader, i16, feed);
            i1Var.u();
            v vVar2 = (v) n0.c(v.class);
            oh5.l[] lVarArr2 = new oh5.l[4];
            lVarArr2[0] = new oh5.l("view_id", "remove_watch_later_card");
            if (al2VarL == null || (string = al2VarL.getString(1)) == null) {
                string = "";
            }
            lVarArr2[1] = new oh5.l("finder_context_id", string);
            lVarArr2[2] = new oh5.l("comment_scene", al2VarL != null ? Integer.valueOf(al2VarL.getInteger(5)) : "");
            lVarArr2[3] = new oh5.l("feed_id", ah0.v.t(feed.getItemId()));
            ((kq1.a) vVar2).Qb("view_exp", null, c1.j(lVarArr2), 1, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/megavideo/topstory/flow/convert/SeeLaterCardConvert$setRecommendInfo$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
