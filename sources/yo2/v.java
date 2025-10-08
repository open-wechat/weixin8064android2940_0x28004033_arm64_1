package yo2;

import android.view.View;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputPanel;
import java.util.ArrayList;
import org.json.JSONException;
import yc2.p0;

/* loaded from: classes3.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVoiceInputPanel f438214d;

    public v(FinderLiveVoiceInputPanel finderLiveVoiceInputPanel) {
        this.f438214d = finderLiveVoiceInputPanel;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveVoiceInputPanel finderLiveVoiceInputPanel = this.f438214d;
        finderLiveVoiceInputPanel.d();
        TextView textView = finderLiveVoiceInputPanel.f128569i;
        if (textView != null) {
            textView.setVisibility(finderLiveVoiceInputPanel.C.size() < 2 ? 8 : 0);
        }
        if (finderLiveVoiceInputPanel.f128571n != null) {
            bv4.m mVarC = n0.c(p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((p0) mVarC).Jd(2, 13, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
