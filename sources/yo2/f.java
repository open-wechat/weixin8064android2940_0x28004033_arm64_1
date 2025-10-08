package yo2;

import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayout;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public final class f implements d4 {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveVoiceInputLayout f438197d;

    public f(FinderLiveVoiceInputLayout finderLiveVoiceInputLayout) {
        this.f438197d = finderLiveVoiceInputLayout;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        FinderLiveVoiceInputLayout finderLiveVoiceInputLayout = this.f438197d;
        gw0.d dVar = finderLiveVoiceInputLayout.f128547f;
        if (dVar == null) {
            return true;
        }
        kotlin.jvm.internal.o.d(dVar);
        int maxAmplitudeRate = dVar.getMaxAmplitudeRate();
        if (finderLiveVoiceInputLayout.getCurrentState() == finderLiveVoiceInputLayout.getSTATE_STARTED()) {
            finderLiveVoiceInputLayout.d(maxAmplitudeRate);
        }
        return true;
    }
}
