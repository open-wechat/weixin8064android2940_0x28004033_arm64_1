package zl4;

import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wenote.ui.nativenote.voiceview.NoteVoiceView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import tl4.n0;

/* loaded from: classes13.dex */
public class k0 extends u {
    public final LinearLayout A;
    public final NoteVoiceView B;
    public final ImageView C;
    public final TextView D;
    public final TextView E;
    public pl4.l F;
    public final q3 G;

    /* renamed from: y, reason: collision with root package name */
    public final LinearLayout f446217y;

    /* renamed from: z, reason: collision with root package name */
    public final LinearLayout f446218z;

    public k0(View view, n0 n0Var, tl4.d dVar, bm4.d dVar2) {
        super(view, n0Var, dVar);
        this.G = new j0(this);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.f42512kf3);
        this.f446217y = linearLayout;
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.f42514kf5);
        this.f446218z = linearLayout2;
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.f42513kf4);
        this.A = linearLayout3;
        this.C = (ImageView) view.findViewById(R.id.kf6);
        this.D = (TextView) view.findViewById(R.id.kf8);
        this.E = (TextView) view.findViewById(R.id.kf9);
        NoteVoiceView noteVoiceView = (NoteVoiceView) view.findViewById(R.id.kej);
        this.B = noteVoiceView;
        noteVoiceView.setVoiceHelper(dVar2);
        linearLayout.setVisibility(0);
        linearLayout2.setVisibility(8);
        linearLayout3.setVisibility(0);
        this.f446242f.setVisibility(8);
        this.f446245i.setVisibility(8);
        linearLayout.setOnClickListener(new i0(this));
    }

    @Override // zl4.a
    public int h() {
        return 4;
    }

    @Override // zl4.u, zl4.a
    public void i(pl4.c cVar, int i16, int i17) {
        wk.h hVar;
        wk.h hVar2;
        pl4.l lVar = (pl4.l) cVar;
        this.F = lVar;
        boolean z16 = lVar.f328385q;
        LinearLayout linearLayout = this.f446218z;
        LinearLayout linearLayout2 = this.A;
        LinearLayout linearLayout3 = this.f446217y;
        if (z16) {
            linearLayout3.setBackgroundResource(0);
            linearLayout2.setVisibility(0);
            linearLayout.setVisibility(8);
            linearLayout3.setPadding(0, 0, 0, 0);
            boolean z17 = cVar.f328363i;
            pl4.l lVar2 = this.F;
            String str = lVar2.f328386r;
            int i18 = lVar2.f328414v;
            int i19 = lVar2.f328415w;
            NoteVoiceView noteVoiceView = this.B;
            noteVoiceView.getClass();
            boolean z18 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            noteVoiceView.f178081n = str;
            noteVoiceView.f178082o = i18;
            noteVoiceView.f178080m = i19;
            if (z17) {
                View view = noteVoiceView.f178079i;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wenote/ui/nativenote/voiceview/NoteVoiceView", "updateInfo", "(Ljava/lang/String;IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/wenote/ui/nativenote/voiceview/NoteVoiceView", "updateInfo", "(Ljava/lang/String;IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view2 = noteVoiceView.f178079i;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wenote/ui/nativenote/voiceview/NoteVoiceView", "updateInfo", "(Ljava/lang/String;IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/wenote/ui/nativenote/voiceview/NoteVoiceView", "updateInfo", "(Ljava/lang/String;IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (noteVoiceView.f178081n.equals(noteVoiceView.f178083p.f17006d)) {
                double dC = 0.0d;
                if (noteVoiceView.f178083p.e()) {
                    m2.j("MicroMsg.NoteVoiceView", "updateInfo .isPlay()", null);
                    bm4.g gVar = noteVoiceView.f178084q;
                    bm4.d dVar = noteVoiceView.f178083p;
                    if (dVar.f17015p != null && (hVar2 = ((vk.j) dVar.d()).f383660a) != null) {
                        dC = hVar2.c();
                    }
                    gVar.d(dC, i19, true);
                } else {
                    bm4.d dVar2 = noteVoiceView.f178083p;
                    if (dVar2.f17015p != null && ((vk.j) dVar2.d()).a()) {
                        m2.j("MicroMsg.NoteVoiceView", "updateInfo .isPause()", null);
                        bm4.g gVar2 = noteVoiceView.f178084q;
                        bm4.d dVar3 = noteVoiceView.f178083p;
                        if (dVar3.f17015p != null && (hVar = ((vk.j) dVar3.d()).f383660a) != null) {
                            dC = hVar.c();
                        }
                        gVar2.d(dC, i19, false);
                    } else {
                        noteVoiceView.f178084q.b(i19);
                    }
                }
            } else {
                noteVoiceView.f178084q.b(i19);
            }
        } else {
            linearLayout3.setBackgroundResource(R.drawable.bbs);
            linearLayout3.setPadding(26, 7, 0, 7);
            linearLayout2.setVisibility(8);
            linearLayout.setVisibility(0);
            ImageView imageView = this.C;
            if (imageView.getAnimation() != null) {
                imageView.startAnimation(imageView.getAnimation());
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(500L);
                alphaAnimation.setInterpolator(new LinearInterpolator());
                alphaAnimation.setRepeatCount(-1);
                alphaAnimation.setRepeatMode(2);
                imageView.startAnimation(alphaAnimation);
            }
            boolean zBooleanValue = this.F.f328373x.booleanValue();
            TextView textView = this.E;
            TextView textView2 = this.D;
            if (zBooleanValue) {
                this.G.sendEmptyMessage(4096);
                textView2.setText(R.string.ce6);
                textView.setText(" " + ((String) kw0.a.b(a3.f181960a, this.F.f328412t)).toString());
            } else {
                textView2.setText(R.string.f47162ce5);
                textView.setText(" " + ((String) kw0.a.b(a3.f181960a, (int) kw0.a.a(this.F.f328415w))).toString());
            }
        }
        super.i(cVar, i16, i17);
    }
}
