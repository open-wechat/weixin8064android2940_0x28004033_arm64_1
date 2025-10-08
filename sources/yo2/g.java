package yo2;

import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayout;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public final class g extends q3 {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveVoiceInputLayout f438198a;

    public g(FinderLiveVoiceInputLayout finderLiveVoiceInputLayout) {
        this.f438198a = finderLiveVoiceInputLayout;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        int i16 = msg.what;
        int i17 = FinderLiveVoiceInputLayout.f128544y;
        FinderLiveVoiceInputLayout finderLiveVoiceInputLayout = this.f438198a;
        finderLiveVoiceInputLayout.getClass();
        if (i16 == 0) {
            if (finderLiveVoiceInputLayout.currentState != finderLiveVoiceInputLayout.STATE_STARTED) {
                return;
            }
            finderLiveVoiceInputLayout.currentState = finderLiveVoiceInputLayout.STATE_WAITING;
            q3 q3Var = finderLiveVoiceInputLayout.mmHandler;
            kotlin.jvm.internal.o.d(q3Var);
            q3Var.removeMessages(0);
            q3Var.sendEmptyMessageDelayed(0, finderLiveVoiceInputLayout.f128556r);
            q3Var.sendEmptyMessageDelayed(1, finderLiveVoiceInputLayout.f128557s);
            finderLiveVoiceInputLayout.c(false);
            return;
        }
        if (i16 == finderLiveVoiceInputLayout.f128549h) {
            Bundle data = msg.getData();
            int i18 = data.getInt("localCode");
            int i19 = data.getInt("errType");
            int i26 = data.getInt("errCode");
            finderLiveVoiceInputLayout.currentState = finderLiveVoiceInputLayout.STATE_PREPARED;
            finderLiveVoiceInputLayout.e();
            e eVar = finderLiveVoiceInputLayout.voiceDetectListener;
            if (eVar != null) {
                ((z) eVar).a(i18, i19, i26);
            }
        }
    }
}
