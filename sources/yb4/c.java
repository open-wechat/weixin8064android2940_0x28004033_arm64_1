package yb4;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import wq4.vp;

/* loaded from: classes10.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f433624d;

    /* renamed from: e */
    public final /* synthetic */ ui3.z f433625e;

    public c(j jVar, ui3.z zVar) {
        this.f433624d = jVar;
        this.f433625e = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/timeedit/MultiEditItemContainerPlugin$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = view instanceof kj3.b0;
        j jVar = this.f433624d;
        ui3.z zVar = this.f433625e;
        if (z16) {
            kj3.b0 b0Var = (kj3.b0) view;
            b0Var.setEnableNotify(false);
            b0Var.setVisibility(4);
            kj3.a editorData = b0Var.getEditorData();
            kotlin.jvm.internal.o.e(editorData, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.ui.editor.item.TextItem");
            kj3.a0 a0Var = (kj3.a0) editorData;
            jVar.f433643g = a0Var;
            Bundle bundle = new Bundle();
            bundle.putCharSequence("PARAM_EDIT_TEXT_CONTENT", a0Var.f290591g);
            bundle.putInt("PARAM_EDIT_TEXT_COLOR", a0Var.f290592h);
            bundle.putInt("PARAM_EDIT_TEXT_COLOR_BG_INT", a0Var.f290593i);
            bundle.putString("PARAM_EDIT_TEXT_FONT", a0Var.f290595k);
            zVar.l(ui3.y.P, bundle);
        } else if (view instanceof hj3.h) {
            hj3.h hVar = (hj3.h) view;
            hVar.setVisibility(4);
            vp currentCaption = hVar.getCurrentCaption();
            kj3.a editorData2 = hVar.getEditorData();
            kotlin.jvm.internal.o.e(editorData2, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.ui.editor.item.CaptionItem");
            kj3.d dVar = (kj3.d) editorData2;
            if (currentCaption != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putByteArray("PARAM_1_BYTEARRAY", currentCaption.toByteArray());
                bundle2.putInt("PARAM_EDIT_TEXT_COLOR", dVar.f290620h);
                bundle2.putInt("PARAM_EDIT_TEXT_COLOR_BG_INT", dVar.f290621i);
                bundle2.putString("PARAM_EDIT_TEXT_FONT", dVar.f290622j);
                zVar.l(ui3.y.f373220i2, bundle2);
            }
        } else if (view instanceof kj3.x) {
            kj3.x xVar = (kj3.x) view;
            xVar.setVisibility(4);
            kj3.a editorData3 = xVar.getEditorData();
            kotlin.jvm.internal.o.e(editorData3, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.ui.editor.item.PagStickerItem");
            jVar.f433643g = xVar.getEditorData();
            Bundle bundle3 = new Bundle();
            bundle3.putCharSequence("PARAM_EDIT_TEXT_CONTENT", ((kj3.y) editorData3).f290694i);
            zVar.l(ui3.y.f373230o2, bundle3);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/timeedit/MultiEditItemContainerPlugin$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
