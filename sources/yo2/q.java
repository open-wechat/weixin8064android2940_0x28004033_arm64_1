package yo2;

import android.widget.TextView;
import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayoutImpl;

/* loaded from: classes13.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVoiceInputLayoutImpl f438210d;

    public q(FinderLiveVoiceInputLayoutImpl finderLiveVoiceInputLayoutImpl) {
        this.f438210d = finderLiveVoiceInputLayoutImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.f438210d.B;
        kotlin.jvm.internal.o.d(textView);
        textView.setVisibility(0);
    }
}
