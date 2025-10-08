package yl4;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.plugin.wenote.ui.nativenote.u;
import com.tencent.mm.plugin.wenote.ui.nativenote.w1;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes13.dex */
public abstract class a extends t2 {
    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/adapter/NoteRecyclerViewAbstractScroller", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        if (Math.abs(i17) > 0) {
            if (!recyclerView.canScrollVertically(-1)) {
                ((w1) this).f178091d.hideActionbarLine();
            } else if (!recyclerView.canScrollVertically(1)) {
                int i18 = NoteEditorUI.X1;
                NoteEditorUI noteEditorUI = ((w1) this).f178091d;
                noteEditorUI.f95016h.f387323q = true;
                noteEditorUI.B1 = true;
            } else if (i17 < 0) {
                int i19 = NoteEditorUI.X1;
                NoteEditorUI noteEditorUI2 = ((w1) this).f178091d;
                noteEditorUI2.getClass();
                j1.e().j(new u(noteEditorUI2));
            } else if (i17 > 0) {
                NoteEditorUI noteEditorUI3 = ((w1) this).f178091d;
                noteEditorUI3.showActionbarLine();
                int i26 = NoteEditorUI.X1;
                j1.e().j(new u(noteEditorUI3));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/adapter/NoteRecyclerViewAbstractScroller", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
