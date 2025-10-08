package ze2;

import android.app.Activity;
import android.content.Intent;
import android.os.SystemClock;
import android.view.View;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.finder.feed.ui.FinderSeeLaterDetailUI;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.MegaVideoFlowLoader;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.b1;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.i0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.tc;
import java.util.ArrayList;
import we2.q0;
import we2.u0;
import ye2.p0;

/* loaded from: classes2.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u f444457d;

    /* renamed from: e */
    public final /* synthetic */ s0 f444458e;

    public t(u uVar, s0 s0Var) {
        this.f444457d = uVar;
        this.f444458e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/megavideo/topstory/flow/convert/SeeLaterTitleConvert$setDesc$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.e eVar = this.f444457d.f444459e;
        if (eVar != null) {
            int adapterPosition = this.f444458e.getAdapterPosition();
            p0 p0Var = (p0) eVar;
            Activity context = p0Var.f435180a;
            MMFragmentActivity mMFragmentActivity = context instanceof MMFragmentActivity ? (MMFragmentActivity) context : null;
            if (mMFragmentActivity != null) {
                Intent intent = new Intent();
                intent.putExtra("key_context_id", p0Var.f435181b);
                xe2.f fVar = (xe2.f) n0.c(xe2.f.class);
                fVar.getClass();
                kotlin.jvm.internal.o.g(context, "context");
                i0 i0Var = fVar.f422872f;
                if (i0Var != null) {
                    m2.j("Finder.MegaVideo.TopStoryMegaVideoUICProxy", "enterFinderLongVideoSeeLaterUI", null);
                    com.tencent.mm.plugin.finder.megavideo.topstory.flow.j jVar = i0Var.f114014h;
                    if (jVar != null) {
                        jVar.b(com.tencent.mm.plugin.finder.megavideo.topstory.flow.i.f114006g);
                    }
                }
                u0 u0Var = u0.f391426a;
                MegaVideoFlowLoader loader = p0Var.j();
                b1 b1Var = (b1) ((oh5.n) p0Var.f435195p).getValue();
                String tag = p0Var.f435182c;
                kotlin.jvm.internal.o.g(tag, "tag");
                kotlin.jvm.internal.o.g(loader, "loader");
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                u0.f391431f = new oh5.l(Long.valueOf(jElapsedRealtime), loader.c().c());
                m2.j(tag, "click position=" + adapterPosition + " SeeLaterEntranceFeed:null,data key=" + jElapsedRealtime, null);
                intent.putExtra("key_see_later_data_key", jElapsedRealtime);
                intent.putExtra("KEY_FINDER_PROCESS_ID", 1);
                intent.addFlags(67108864);
                intent.setClass(mMFragmentActivity, FinderSeeLaterDetailUI.class);
                ((tc) mMFragmentActivity.startActivityForResult(intent)).f196675a = new q0(b1Var);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/megavideo/topstory/flow/convert/SeeLaterTitleConvert$setDesc$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
