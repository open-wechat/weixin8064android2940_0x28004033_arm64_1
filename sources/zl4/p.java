package zl4;

import android.view.View;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f446226d;

    public p(r rVar) {
        this.f446226d = rVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteMediaGroupItemHolder$SubItemHolder$clear$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WXRTEditText wXRTEditText = this.f446226d.f446233f;
        if (wXRTEditText == null) {
            kotlin.jvm.internal.o.o("btnPre");
            throw null;
        }
        wXRTEditText.A(0);
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteMediaGroupItemHolder$SubItemHolder$clear$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
