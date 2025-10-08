package yo2;

import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayoutImpl;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveVoiceInputLayoutImpl f438206d;

    public n(FinderLiveVoiceInputLayoutImpl finderLiveVoiceInputLayoutImpl) {
        this.f438206d = finderLiveVoiceInputLayoutImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = FinderLiveVoiceInputLayoutImpl.G;
        FinderLiveVoiceInputLayoutImpl finderLiveVoiceInputLayoutImpl = this.f438206d;
        finderLiveVoiceInputLayoutImpl.getClass();
        x3.i(new q(finderLiveVoiceInputLayoutImpl), 100L);
        b bVar = finderLiveVoiceInputLayoutImpl.C;
        if (bVar != null) {
            bVar.b();
        }
    }
}
