package yo2;

import android.view.View;
import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayoutImpl;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class k implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveVoiceInputLayoutImpl f438202d;

    public k(FinderLiveVoiceInputLayoutImpl finderLiveVoiceInputLayoutImpl) {
        this.f438202d = finderLiveVoiceInputLayoutImpl;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputLayoutImpl$onLongClickListener$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        FinderLiveVoiceInputLayoutImpl finderLiveVoiceInputLayoutImpl = this.f438202d;
        finderLiveVoiceInputLayoutImpl.getTAG();
        finderLiveVoiceInputLayoutImpl.getCurrentState();
        finderLiveVoiceInputLayoutImpl.D = true;
        b bVar = finderLiveVoiceInputLayoutImpl.C;
        if (bVar != null) {
            bVar.f438184s = 7;
            bVar.f438185t.cancel();
            bVar.invalidateSelf();
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputLayoutImpl$onLongClickListener$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
