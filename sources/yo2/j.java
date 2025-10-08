package yo2;

import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayoutImpl;

/* loaded from: classes13.dex */
public final class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveVoiceInputLayoutImpl f438201d;

    public j(FinderLiveVoiceInputLayoutImpl finderLiveVoiceInputLayoutImpl) {
        this.f438201d = finderLiveVoiceInputLayoutImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f438201d.C;
        if (bVar != null) {
            bVar.f438184s = 5;
            bVar.f438185t.cancel();
            bVar.invalidateSelf();
        }
    }
}
