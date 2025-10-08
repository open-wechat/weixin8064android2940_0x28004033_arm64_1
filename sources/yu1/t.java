package yu1;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.emojicapture.ui.capture.EditorStickerView;
import com.tencent.mm.plugin.emojicapture.ui.capture.StickerSelectFrame;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ev1.a0;
import ev1.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class t implements c {

    /* renamed from: a */
    public final s f439774a;

    /* renamed from: b */
    public final c2 f439775b;

    /* renamed from: c */
    public final String f439776c;

    /* renamed from: d */
    public final LinkedList f439777d;

    /* renamed from: e */
    public String f439778e;

    /* renamed from: f */
    public int f439779f;

    /* renamed from: g */
    public boolean f439780g;

    public t(s callback, c2 adapter) {
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        this.f439774a = callback;
        this.f439775b = adapter;
        this.f439776c = "MicroMsg.StickerRecommendData";
        this.f439777d = new LinkedList();
        this.f439779f = 1;
        this.f439780g = true;
    }

    @Override // yu1.c
    public void a(int i16, int i17) {
        this.f439775b.notifyItemRangeChanged(i16, i17);
    }

    @Override // yu1.c
    public void b(List lensList) {
        int i16;
        kotlin.jvm.internal.o.g(lensList, "lensList");
        StringBuilder sb6 = new StringBuilder("updateData: ");
        sb6.append(lensList.size());
        sb6.append(", ");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        m2.j(this.f439776c, sb6.toString(), null);
        LinkedList lensList2 = this.f439777d;
        lensList2.clear();
        lensList2.addAll(lensList);
        s sVar = this.f439774a;
        a0 a0Var = (a0) sVar;
        a0Var.getClass();
        kotlin.jvm.internal.o.g(lensList2, "lensList");
        EditorStickerView editorStickerView = a0Var.f224156a;
        m2.j(editorStickerView.f93124d, "update: " + lensList2.size(), null);
        boolean zIsEmpty = lensList2.isEmpty() ^ true;
        int i17 = -1;
        int i18 = 0;
        StickerSelectFrame stickerSelectFrame = editorStickerView.f93125e;
        RecyclerView recyclerView = editorStickerView.f93126f;
        if (zIsEmpty) {
            recyclerView.setVisibility(0);
            stickerSelectFrame.setVisibility(0);
        } else {
            recyclerView.setVisibility(8);
            stickerSelectFrame.setVisibility(8);
            editorStickerView.f93128h = -1;
            di5.p selectionCallback = editorStickerView.getSelectionCallback();
            if (selectionCallback != null) {
                selectionCallback.invoke(null, null);
            }
        }
        dv1.l lVar = editorStickerView.f93127g;
        lVar.getClass();
        m2.j("MicroMsg.StickerAdapter", "update: " + lensList2.size(), null);
        ArrayList arrayList = lVar.f216484d;
        arrayList.clear();
        arrayList.addAll(lensList2);
        if (this.f439780g && (!lensList.isEmpty())) {
            if (this.f439778e == null) {
                i16 = this.f439779f;
                this.f439780g = false;
            } else {
                Iterator it = lensList.iterator();
                int i19 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (kotlin.jvm.internal.o.b(((ou4.d) it.next()).f322550a.f397704d, this.f439778e)) {
                        i17 = i19;
                        break;
                    }
                    i19++;
                }
                if (i17 > 0) {
                    this.f439780g = false;
                    i18 = i17;
                }
                i16 = i18;
            }
            EditorStickerView editorStickerView2 = ((a0) sVar).f224156a;
            m2.j(editorStickerView2.f93124d, "updateSelection, " + i16, null);
            editorStickerView2.f93126f.post(new z(editorStickerView2, i16));
        }
    }

    @Override // yu1.c
    public void c(int i16, int i17) {
        this.f439775b.notifyItemRangeInserted(i16, i17);
    }

    @Override // yu1.c
    public void d(int i16, int i17) {
        this.f439775b.notifyItemRangeRemoved(i16, i17);
    }

    @Override // yu1.c
    public void onMove(int i16, int i17) {
        this.f439775b.notifyItemMoved(i16, i17);
    }
}
