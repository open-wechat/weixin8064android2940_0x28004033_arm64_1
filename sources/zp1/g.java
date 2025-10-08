package zp1;

import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.plugin.component.editor.widget.voiceview.VoiceView;
import com.tencent.mm.plugin.fav.ui.p6;
import com.tencent.mm.sdk.platformtools.q3;
import vz1.o1;

/* loaded from: classes13.dex */
public class g extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f446671a;

    /* renamed from: b, reason: collision with root package name */
    public float f446672b;

    /* renamed from: c, reason: collision with root package name */
    public float f446673c;

    /* renamed from: d, reason: collision with root package name */
    public int f446674d;

    /* renamed from: e, reason: collision with root package name */
    public int f446675e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ VoiceView f446676f;

    public g(VoiceView voiceView, e eVar) {
        this.f446676f = voiceView;
    }

    public void b(int i16) {
        this.f446671a = false;
        float fV = o1.V(i16);
        this.f446672b = fV;
        this.f446673c = fV;
        VoiceView voiceView = this.f446676f;
        this.f446675e = is4.a.b(voiceView.getContext(), 0);
        voiceView.f91229g.setText(p6.b(voiceView.getContext(), (int) (this.f446672b - this.f446673c)));
        voiceView.f91230h.setText(p6.b(voiceView.getContext(), (int) this.f446672b));
        voiceView.f91228f.setImageResource(R.raw.voicepost_beginicon);
        voiceView.f91228f.setContentDescription(voiceView.getContext().getResources().getString(R.string.f46491xf));
        voiceView.f91227e.setWidth(this.f446675e);
    }

    public void c() {
        float f16 = 1.0f - (this.f446673c / this.f446672b);
        VoiceView voiceView = this.f446676f;
        int width = voiceView.f91226d.getWidth();
        this.f446674d = ((int) (f16 * (width - r3))) + this.f446675e;
        voiceView.f91229g.setText(p6.b(voiceView.getContext(), (int) (this.f446672b - this.f446673c)));
        voiceView.f91230h.setText(p6.b(voiceView.getContext(), (int) this.f446672b));
        voiceView.f91227e.setWidth(this.f446674d);
    }

    public void d(double d16, int i16, boolean z16) {
        VoiceView voiceView = this.f446676f;
        this.f446675e = is4.a.b(voiceView.getContext(), 0);
        voiceView.f91228f.setImageResource(R.raw.voicepost_beginicon);
        voiceView.f91228f.setContentDescription(voiceView.getContext().getResources().getString(R.string.f46491xf));
        c();
        if (z16) {
            voiceView.f91228f.setImageResource(R.raw.voicepost_pauseicon);
            voiceView.f91228f.setContentDescription(voiceView.getContext().getResources().getString(R.string.f46482x5));
            sendEmptyMessage(4096);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        this.f446673c = Math.max(0.0f, this.f446673c - 0.256f);
        c();
        if (this.f446673c <= 0.1f) {
            return;
        }
        sendEmptyMessageDelayed(4096, 256L);
    }
}
