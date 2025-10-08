package zp1;

import android.view.View;
import com.tencent.mm.plugin.component.editor.widget.voiceview.EditorVoiceBaseView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import eo.i;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes13.dex */
public class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorVoiceBaseView f446656d;

    public a(EditorVoiceBaseView editorVoiceBaseView) {
        this.f446656d = editorVoiceBaseView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/widget/voiceview/EditorVoiceBaseView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object[] objArr = new Object[3];
        EditorVoiceBaseView editorVoiceBaseView = this.f446656d;
        objArr[0] = editorVoiceBaseView.f91225h;
        objArr[1] = d.b().c() ? "true" : "false";
        objArr[2] = d.b().f446660e;
        m2.j("MicroMsg.NoteEditorVoiceBaseView", "clicked path:%s, player isPlay:%s, path:%s", objArr);
        if (gp.b.C(editorVoiceBaseView.f91224g) || gp.b.v(editorVoiceBaseView.f91224g) || gp.b.e(editorVoiceBaseView.f91224g)) {
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/voiceview/EditorVoiceBaseView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!i.b() && !x8.K0(editorVoiceBaseView.f91225h)) {
            u7.k(view.getContext(), null);
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/voiceview/EditorVoiceBaseView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (pp1.g.a().f329380a) {
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/voiceview/EditorVoiceBaseView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String str = editorVoiceBaseView.f91225h;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (str.equals(d.b().f446660e) && d.b().c()) {
            editorVoiceBaseView.g();
            d.b().e();
        } else {
            EditorVoiceBaseView.e(editorVoiceBaseView);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/voiceview/EditorVoiceBaseView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
