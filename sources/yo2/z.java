package yo2;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.lq;
import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputPanel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes13.dex */
public final class z implements e {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveVoiceInputPanel f438219a;

    public z(FinderLiveVoiceInputPanel finderLiveVoiceInputPanel) {
        this.f438219a = finderLiveVoiceInputPanel;
    }

    public void a(int i16, int i17, int i18) {
        FinderLiveVoiceInputPanel finderLiveVoiceInputPanel = this.f438219a;
        m2.j(finderLiveVoiceInputPanel.f128564d, "VoiceDetectListener onDetectError localerrorType = %s errorType = %s errCode = %s time %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Long.valueOf(System.currentTimeMillis()));
        FinderLiveVoiceInputPanel.a(finderLiveVoiceInputPanel);
        c cVar = finderLiveVoiceInputPanel.f128582y;
        if (cVar != null) {
            cVar.b(finderLiveVoiceInputPanel.f128572o);
        }
        finderLiveVoiceInputPanel.e();
        Context context = finderLiveVoiceInputPanel.f128574q;
        if (context instanceof Activity) {
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).getWindow().clearFlags(128);
        }
        if (i16 == 12) {
            FinderLiveVoiceInputPanel.b(finderLiveVoiceInputPanel, R.string.no7);
        } else {
            FinderLiveVoiceInputPanel.b(finderLiveVoiceInputPanel, R.string.nhu);
        }
        r rVar = finderLiveVoiceInputPanel.f128571n;
        if (rVar != null) {
            ((lq) rVar).a(false);
        }
        MMEditText mMEditText = finderLiveVoiceInputPanel.f128572o;
        if (mMEditText != null) {
            mMEditText.setHint((CharSequence) null);
        }
    }
}
