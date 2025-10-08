package yo2;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayoutImpl;

/* loaded from: classes13.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveVoiceInputLayoutImpl f438203d;

    public l(FinderLiveVoiceInputLayoutImpl finderLiveVoiceInputLayoutImpl) {
        this.f438203d = finderLiveVoiceInputLayoutImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f438203d.C;
        if (bVar != null) {
            bVar.f438184s = 4;
            ValueAnimator valueAnimator = bVar.f438185t;
            valueAnimator.cancel();
            valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimator.setDuration(1000L);
            valueAnimator.setRepeatCount(-1);
            valueAnimator.start();
        }
    }
}
