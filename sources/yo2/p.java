package yo2;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayoutImpl;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class p implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveVoiceInputLayoutImpl f438209d;

    public p(FinderLiveVoiceInputLayoutImpl finderLiveVoiceInputLayoutImpl) {
        this.f438209d = finderLiveVoiceInputLayoutImpl;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputLayoutImpl$onTouchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        FinderLiveVoiceInputLayoutImpl finderLiveVoiceInputLayoutImpl = this.f438209d;
        if (action != 0) {
            if (action == 1) {
                if (finderLiveVoiceInputLayoutImpl.E) {
                    finderLiveVoiceInputLayoutImpl.E = false;
                    ie0.a.i(false, this, "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputLayoutImpl$onTouchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    return false;
                }
                finderLiveVoiceInputLayoutImpl.getTAG();
                finderLiveVoiceInputLayoutImpl.getCurrentState();
                if (finderLiveVoiceInputLayoutImpl.D) {
                    finderLiveVoiceInputLayoutImpl.g(true, false);
                    finderLiveVoiceInputLayoutImpl.D = false;
                    finderLiveVoiceInputLayoutImpl.getClass();
                } else {
                    finderLiveVoiceInputLayoutImpl.g(false, true);
                }
                x3.i(new q(finderLiveVoiceInputLayoutImpl), 100L);
            }
        } else {
            if (!w4.s(finderLiveVoiceInputLayoutImpl.getContext())) {
                finderLiveVoiceInputLayoutImpl.E = true;
                e voiceDetectListener = finderLiveVoiceInputLayoutImpl.getVoiceDetectListener();
                kotlin.jvm.internal.o.d(voiceDetectListener);
                ((z) voiceDetectListener).a(12, 0, 0);
                ie0.a.i(false, this, "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputLayoutImpl$onTouchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return false;
            }
            finderLiveVoiceInputLayoutImpl.E = false;
            finderLiveVoiceInputLayoutImpl.D = false;
            boolean z16 = x8.f182599a;
            SystemClock.elapsedRealtime();
            finderLiveVoiceInputLayoutImpl.getClass();
            finderLiveVoiceInputLayoutImpl.getTAG();
            finderLiveVoiceInputLayoutImpl.getCurrentState();
            b bVar = finderLiveVoiceInputLayoutImpl.C;
            if (bVar != null) {
                bVar.f438184s = 6;
                bVar.f438185t.cancel();
                bVar.invalidateSelf();
            }
            finderLiveVoiceInputLayoutImpl.g(false, false);
            TextView textView = finderLiveVoiceInputLayoutImpl.B;
            kotlin.jvm.internal.o.d(textView);
            textView.setVisibility(8);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputLayoutImpl$onTouchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
