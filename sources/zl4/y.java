package zl4;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.autogen.events.NotifyWNNoteOperationEvent;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import tl4.n0;

/* loaded from: classes13.dex */
public class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f446259d;

    public y(u uVar) {
        this.f446259d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteOtherItemHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u uVar = this.f446259d;
        n0 n0Var = uVar.f446193d;
        if (n0Var.f365683q == 2) {
            NoteEditorUI noteEditorUI = (NoteEditorUI) n0Var.f365674h;
            noteEditorUI.getClass();
            noteEditorUI.q7(false);
            uVar.f446193d.a();
        }
        int adapterPosition = ((h3) view.getTag()).getAdapterPosition();
        NotifyWNNoteOperationEvent notifyWNNoteOperationEvent = new NotifyWNNoteOperationEvent();
        tl4.d dVar = uVar.f446194e;
        if (dVar.l(adapterPosition) == null) {
            m2.e("Micromsg.NoteOtherItemHolder", "click not response, null == NoteDataManager.getMgr().get(position),position is %d,datalist size = %d", Integer.valueOf(adapterPosition), Integer.valueOf(dVar.D()));
            ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteOtherItemHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (((ol4.f) ol4.f.aa()).f320551d == null) {
            m2.e("Micromsg.NoteOtherItemHolder", "getWnNoteBase is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteOtherItemHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        m2.j("Micromsg.NoteOtherItemHolder", "click item, type is %d", Integer.valueOf(dVar.l(adapterPosition).c()));
        notifyWNNoteOperationEvent.f51900g.f214750b = ((pl4.o) dVar.l(adapterPosition)).f328383o;
        notifyWNNoteOperationEvent.f51900g.f214752d = view.getContext();
        notifyWNNoteOperationEvent.f51900g.f214749a = 1;
        ((ol4.f) ol4.f.aa()).f320551d.p(notifyWNNoteOperationEvent);
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteOtherItemHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
