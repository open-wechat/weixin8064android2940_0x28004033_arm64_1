package ze2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;
import lq1.v;
import pp2.w5;
import we2.u0;
import wq4.im2;
import wq4.zd2;
import ye2.c0;
import ye2.p0;

/* loaded from: classes2.dex */
public class r extends c75.r {

    /* renamed from: f, reason: collision with root package name */
    public static final o f444454f = new o(null);

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.megavideo.topstory.flow.e f444455e;

    public r(com.tencent.mm.plugin.finder.megavideo.topstory.flow.e eVar) {
        this.f444455e = eVar;
    }

    @Override // c75.r
    public int e() {
        return R.layout.dk_;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        TextView textView = (TextView) holder.n(R.id.cut);
        if (textView != null) {
            sj.a(textView);
        }
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.e eVar = this.f444455e;
        if (eVar != null) {
            kq1.a aVar = (kq1.a) ((v) n0.c(v.class));
            aVar.pe(holder.itemView, "watch_later_card");
            aVar.xd(holder.itemView, 40, 1, true);
            aVar.da(holder.itemView, new c0(holder, (p0) eVar));
        }
    }

    public String n() {
        return "Finder.MegaVideo.SeeLaterCardConvert";
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    @Override // c75.r
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r18, af2.c r19, int r20, int r21, boolean r22, java.util.List r23) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 529
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ze2.r.h(c75.s0, af2.c, int, int, boolean, java.util.List):void");
    }

    public void p(s0 holder, af2.c item, int i16) throws Resources.NotFoundException {
        im2 im2Var;
        im2 im2Var2;
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.g(item, "item");
        try {
            TextView textView = (TextView) holder.n(R.id.qoi);
            if (textView != null) {
                zd2 object_extend = item.getFeedObject().getFeedObject().getObject_extend();
                String string = (object_extend == null || (im2Var2 = (im2) object_extend.getCustom(35)) == null) ? null : im2Var2.getString(0);
                if (string == null || string.length() == 0) {
                    zd2 object_extend2 = item.getFeedObject().getFeedObject().getObject_extend();
                    String strI = u0.f391426a.i((object_extend2 == null || (im2Var = (im2) object_extend2.getCustom(35)) == null) ? 0 : im2Var.getInteger(1));
                    if (strI.length() > 0) {
                        textView.setText(strI);
                        textView.setVisibility(0);
                    } else {
                        textView.setVisibility(8);
                    }
                } else {
                    int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.f36600f9);
                    bv4.m mVarC = n0.c(w5.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    textView.setText(w5.u5((w5) mVarC, string, dimensionPixelSize, false, null, 0, null, 60, null));
                    textView.setVisibility(0);
                }
            }
        } catch (Exception e16) {
            j42.c.a(e16, n() + "_setRecommendInfo");
        }
        View viewN = holder.n(R.id.ct7);
        if (viewN != null) {
            kq1.a aVar = (kq1.a) ((v) n0.c(v.class));
            aVar.pe(viewN, "remove_watch_later_card_icon");
            aVar.xd(viewN, 32, 1, true);
            aVar.da(viewN, new p(this, item));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/megavideo/topstory/flow/convert/SeeLaterCardConvert", "setRecommendInfo", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/megavideo/topstory/flow/feed/SeeLaterCardFeed;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/megavideo/topstory/flow/convert/SeeLaterCardConvert", "setRecommendInfo", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/megavideo/topstory/flow/feed/SeeLaterCardFeed;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iB = is4.a.b(context, 16);
            j42.n.a(viewN, iB, iB);
            viewN.setOnClickListener(new q(this, item, i16));
        }
    }
}
