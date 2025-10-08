package yo2;

import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayoutImpl;

/* loaded from: classes13.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveVoiceInputLayoutImpl f438204d;

    /* renamed from: e */
    public final /* synthetic */ int f438205e;

    public m(FinderLiveVoiceInputLayoutImpl finderLiveVoiceInputLayoutImpl, int i16) {
        this.f438204d = finderLiveVoiceInputLayoutImpl;
        this.f438205e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f438204d.C;
        if (bVar != null) {
            bVar.f438182q = this.f438205e < 28;
            bVar.invalidateSelf();
        }
    }
}
