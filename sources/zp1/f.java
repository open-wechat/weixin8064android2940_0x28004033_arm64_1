package zp1;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.c1;
import com.tencent.mm.plugin.component.editor.widget.voiceview.VoiceView;
import com.tencent.mm.sdk.platformtools.f3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import eo.i;
import java.util.ArrayList;
import tw4.u7;
import vk.j;

/* loaded from: classes13.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoiceView f446670d;

    public f(VoiceView voiceView) {
        this.f446670d = voiceView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean zD;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/widget/voiceview/VoiceView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (gp.b.C(view.getContext()) || gp.b.v(view.getContext()) || gp.b.e(view.getContext())) {
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/voiceview/VoiceView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        boolean zB = i.b();
        VoiceView voiceView = this.f446670d;
        if (!zB && !x8.K0(voiceView.f91233n)) {
            u7.k(view.getContext(), null);
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/voiceview/VoiceView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String str = voiceView.f91233n;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (!str.equals(voiceView.f91235p.f446660e)) {
            VoiceView.e(voiceView);
        } else if (voiceView.f91235p.c()) {
            voiceView.getClass();
            m2.j("MicroMsg.NoteVoiceView", "pause play", null);
            d dVar = voiceView.f91235p;
            dVar.getClass();
            m2.j("MicroMsg.RecordVoiceHelper", "pause play", null);
            f3.b("keep_app_silent");
            c1 c1Var = dVar.f446659d;
            if (c1Var == null) {
                m2.s("MicroMsg.RecordVoiceHelper", "pause play error, player is null", null);
            } else if (((j) c1Var).c(true)) {
                for (c cVar : dVar.f446668p) {
                    if (cVar != null) {
                        cVar.a();
                    }
                }
            }
            g gVar = voiceView.f91236q;
            gVar.f446671a = true;
            gVar.removeMessages(4096);
            VoiceView voiceView2 = gVar.f446676f;
            voiceView2.f91228f.setImageResource(R.raw.voicepost_beginicon);
            voiceView2.f91228f.setContentDescription(voiceView2.getContext().getResources().getString(R.string.f46491xf));
            voiceView.f91227e.setKeepScreenOn(false);
        } else {
            voiceView.getClass();
            m2.j("MicroMsg.NoteVoiceView", "resume play", null);
            d dVar2 = voiceView.f91235p;
            dVar2.getClass();
            m2.j("MicroMsg.RecordVoiceHelper", "resume play", null);
            f3.a("keep_app_silent");
            c1 c1Var2 = dVar2.f446659d;
            if (c1Var2 == null) {
                m2.s("MicroMsg.RecordVoiceHelper", "resum play error, player is null", null);
                zD = false;
            } else {
                zD = ((j) c1Var2).d();
                if (zD) {
                    for (c cVar2 : dVar2.f446668p) {
                        if (cVar2 != null) {
                            cVar2.b(dVar2.f446660e);
                        }
                    }
                }
            }
            g gVar2 = voiceView.f91236q;
            gVar2.f446671a = false;
            gVar2.sendEmptyMessage(4096);
            VoiceView voiceView3 = gVar2.f446676f;
            voiceView3.f91228f.setImageResource(R.raw.voicepost_pauseicon);
            voiceView3.f91228f.setContentDescription(voiceView3.getContext().getResources().getString(R.string.f46482x5));
            voiceView.f91227e.setKeepScreenOn(true);
            if (!zD) {
                VoiceView.e(voiceView);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/voiceview/VoiceView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
