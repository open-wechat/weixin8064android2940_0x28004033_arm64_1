package yp1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import tw4.u7;
import yt4.e1;
import yt4.h0;
import yt4.n0;

/* loaded from: classes10.dex */
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ up1.a f438301d;

    /* renamed from: e */
    public final /* synthetic */ q f438302e;

    public c(q qVar, up1.a aVar) {
        this.f438302e = qVar;
        this.f438301d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vp1.d.q().z(-1, false, true);
        boolean zB = eo.i.b();
        q qVar = this.f438302e;
        if (!zB) {
            u7.k(qVar.f438329b.getContext(), null);
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_title", qVar.f438329b.getContext().getString(R.string.cbw));
        intent.putExtra("key_media_type", 2);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
        if (((e1) ((n0) bv4.n0.c(n0.class))).ma(h0.STORAGE, new b(this, intent))) {
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        oq4.l.v(qVar.f438329b.getContext(), "com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI", intent, 4099);
        this.f438301d.u0(65536L);
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
