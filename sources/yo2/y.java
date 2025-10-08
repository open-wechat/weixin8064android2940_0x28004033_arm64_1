package yo2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputPanel;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVoiceInputPanel f438218d;

    public y(FinderLiveVoiceInputPanel finderLiveVoiceInputPanel) {
        this.f438218d = finderLiveVoiceInputPanel;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel$init$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveVoiceInputPanel finderLiveVoiceInputPanel = this.f438218d;
        r1 r1Var = new r1(finderLiveVoiceInputPanel.getContext());
        x xVar = new x(finderLiveVoiceInputPanel, r1Var);
        r1Var.t(finderLiveVoiceInputPanel.getContext().getString(R.string.f47762no0));
        r1Var.s(finderLiveVoiceInputPanel.B, xVar, finderLiveVoiceInputPanel.A);
        r1Var.a(true);
        r1Var.i(w.f438215a);
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel$init$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
