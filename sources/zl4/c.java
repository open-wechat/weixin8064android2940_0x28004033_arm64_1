package zl4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f446197d;

    public c(e eVar) {
        this.f446197d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteChatVoiceItemHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e eVar = this.f446197d;
        pl4.l lVar = eVar.E;
        if (lVar != null && lVar.f328373x.booleanValue()) {
            eVar.E.f328374y = Boolean.TRUE;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteChatVoiceItemHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
