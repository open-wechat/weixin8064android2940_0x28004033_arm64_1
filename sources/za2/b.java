package za2;

import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import oh5.f0;

/* loaded from: classes13.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f443050d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f443051e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(boolean z16, c cVar) {
        super(0);
        this.f443050d = z16;
        this.f443051e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f443050d;
        c cVar = this.f443051e;
        if (z16) {
            RipperAnimateView waveView = cVar.getWaveView();
            if (waveView != null) {
                waveView.d();
            }
        } else {
            RipperAnimateView waveView2 = cVar.getWaveView();
            if (waveView2 != null) {
                int i16 = RipperAnimateView.f105836o;
                waveView2.e(false);
            }
        }
        return f0.f319900a;
    }
}
