package yo2;

import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayoutImpl;

/* loaded from: classes13.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveVoiceInputLayoutImpl f438207d;

    /* renamed from: e */
    public final /* synthetic */ boolean f438208e;

    public o(FinderLiveVoiceInputLayoutImpl finderLiveVoiceInputLayoutImpl, boolean z16) {
        this.f438207d = finderLiveVoiceInputLayoutImpl;
        this.f438208e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f438207d.C;
        if (bVar != null) {
            if (!this.f438208e) {
                bVar.f438184s = 3;
            }
            bVar.f438182q = true;
            bVar.invalidateSelf();
        }
    }
}
