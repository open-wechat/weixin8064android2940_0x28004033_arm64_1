package z82;

import com.tme.karaoke.lib_singscore.IAllGroveCallback;
import com.tme.karaoke.lib_singscore.NoteItem;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class d implements IAllGroveCallback {

    /* renamed from: a */
    public final /* synthetic */ di5.l f442801a;

    /* renamed from: b */
    public final /* synthetic */ l f442802b;

    public d(di5.l lVar, l lVar2) {
        this.f442801a = lVar;
        this.f442802b = lVar2;
    }

    @Override // com.tme.karaoke.lib_singscore.IAllGroveCallback
    public void allGrove(NoteItem[] noteItemArr) {
        ArrayList arrayList;
        y82.b bVar;
        if (noteItemArr != null) {
            arrayList = new ArrayList(noteItemArr.length);
            for (NoteItem noteItem : noteItemArr) {
                this.f442802b.getClass();
                if (noteItem == null) {
                    bVar = new y82.b();
                } else {
                    y82.b bVar2 = new y82.b();
                    bVar2.f432852a = noteItem.startTime;
                    bVar2.f432853b = noteItem.duration;
                    bVar2.f432854c = noteItem.endTime;
                    bVar2.f432855d = noteItem.height;
                    bVar = bVar2;
                }
                arrayList.add(bVar);
            }
        } else {
            arrayList = null;
        }
        kotlin.jvm.internal.o.e(arrayList, "null cannot be cast to non-null type kotlin.collections.List<com.tencent.mm.plugin.finder.live.ktv.score.IKTVSongScoreCore.NoteItem>");
        di5.l lVar = this.f442801a;
        if (lVar != null) {
            lVar.invoke(arrayList);
        }
    }
}
