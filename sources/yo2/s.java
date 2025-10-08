package yo2;

import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayout;

/* loaded from: classes13.dex */
public final class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t f438211d;

    public s(t tVar, int i16) {
        this.f438211d = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t tVar = this.f438211d;
        FinderLiveVoiceInputLayout finderLiveVoiceInputLayout = tVar.f438212a;
        if (finderLiveVoiceInputLayout != null) {
            if (finderLiveVoiceInputLayout != null) {
                finderLiveVoiceInputLayout.getCurrentState();
            }
            FinderLiveVoiceInputLayout finderLiveVoiceInputLayout2 = tVar.f438212a;
            if (finderLiveVoiceInputLayout2 != null) {
                finderLiveVoiceInputLayout2.a();
            }
        }
    }
}
