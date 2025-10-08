package yo2;

import android.os.Message;
import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public final class i extends q3 {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveVoiceInputLayout f438200a;

    public i(FinderLiveVoiceInputLayout finderLiveVoiceInputLayout) {
        this.f438200a = finderLiveVoiceInputLayout;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        int i16 = msg.what;
        FinderLiveVoiceInputLayout finderLiveVoiceInputLayout = this.f438200a;
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            } else {
                m2.s(finderLiveVoiceInputLayout.f128545d, "Recognized revealTime force finished %s", Integer.valueOf(finderLiveVoiceInputLayout.getCurrentState()));
            }
        }
        String str = finderLiveVoiceInputLayout.f128545d;
        finderLiveVoiceInputLayout.getCurrentState();
        if (finderLiveVoiceInputLayout.getCurrentState() != finderLiveVoiceInputLayout.getSTATE_WAITING()) {
            return;
        }
        removeMessages(0);
        removeMessages(1);
        gw0.d dVar = finderLiveVoiceInputLayout.f128547f;
        if (dVar != null) {
            kotlin.jvm.internal.o.d(dVar);
            dVar.cancel(true);
        }
        finderLiveVoiceInputLayout.f(true);
    }
}
