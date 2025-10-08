package yp1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ up1.a f438310d;

    /* renamed from: e */
    public final /* synthetic */ q f438311e;

    public i(q qVar, up1.a aVar) {
        this.f438311e = qVar;
        this.f438310d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.EditorFooterPanel", "go to GalleryEntryUI", null);
        vp1.d.q().z(-1, false, true);
        Intent intent = new Intent();
        intent.putExtra("max_select_count", 9);
        intent.putExtra("query_source_type", 13);
        intent.putExtra("query_media_type", 3);
        intent.putExtra("show_header_view", false);
        intent.putExtra("record_video_force_sys_camera", false);
        intent.putExtra("record_video_is_sight_capture", true);
        intent.putExtra("show_header_view", true);
        intent.addFlags(67108864);
        intent.putExtra("key_can_select_video_and_pic", true);
        oq4.l.n(this.f438311e.f438329b.getContext(), "gallery", ".ui.GalleryEntryUI", intent, 4096);
        this.f438310d.u0(16L);
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
