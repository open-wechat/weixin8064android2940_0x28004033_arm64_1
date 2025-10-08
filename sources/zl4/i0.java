package zl4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class i0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k0 f446212d;

    public i0(k0 k0Var) {
        this.f446212d = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteVoiceItemHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 k0Var = this.f446212d;
        pl4.l lVar = k0Var.F;
        if (lVar != null && lVar.f328373x.booleanValue()) {
            k0Var.F.f328374y = Boolean.TRUE;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteVoiceItemHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
