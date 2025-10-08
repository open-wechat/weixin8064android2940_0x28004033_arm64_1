package zl4;

import android.view.View;
import com.tencent.mm.autogen.events.NotifyWNNoteOperationEvent;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.m2;
import dl.zl;
import java.util.ArrayList;
import tl4.n0;

/* loaded from: classes13.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f446220d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f446221e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f446222f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pl4.c f446223g;

    public n(t tVar, int i16, int i17, pl4.c cVar) {
        this.f446220d = tVar;
        this.f446221e = i16;
        this.f446222f = i17;
        this.f446223g = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteMediaGroupItemHolder$SubItemHolder$bindItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f446220d;
        n0 n0Var = tVar.f446193d;
        if (n0Var.f365683q == 2) {
            NoteEditorUI noteEditorUI = (NoteEditorUI) n0Var.f365674h;
            noteEditorUI.getClass();
            noteEditorUI.q7(false);
            tVar.f446193d.a();
        }
        Integer numValueOf = Integer.valueOf(this.f446221e);
        Integer numValueOf2 = Integer.valueOf(this.f446222f);
        pl4.c cVar = this.f446223g;
        Integer numValueOf3 = Integer.valueOf(((pl4.o) cVar).f328384p);
        kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.wenote.model.datamodel.WNNoteFavItemBase");
        pl4.o oVar = (pl4.o) cVar;
        m2.j("NoteMediaGroupItemHolder", "click item, pos:%s offset:%s type:%d id:%s", numValueOf, numValueOf2, numValueOf3, oVar.f328383o);
        NotifyWNNoteOperationEvent notifyWNNoteOperationEvent = new NotifyWNNoteOperationEvent();
        zl zlVar = notifyWNNoteOperationEvent.f51900g;
        zlVar.f214750b = oVar.f328383o;
        zlVar.f214752d = view.getContext();
        notifyWNNoteOperationEvent.f51900g.f214749a = 1;
        ((ol4.f) ol4.f.aa()).f320551d.p(notifyWNNoteOperationEvent);
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteMediaGroupItemHolder$SubItemHolder$bindItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
