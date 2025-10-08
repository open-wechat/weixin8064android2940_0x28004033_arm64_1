package zl4;

import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wenote.ui.nativenote.voiceview.NoteEditorVoiceBaseView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import tl4.n0;

/* loaded from: classes13.dex */
public class e extends u {
    public final NoteEditorVoiceBaseView A;
    public final ImageView B;
    public final TextView C;
    public final TextView D;
    public pl4.l E;
    public final q3 F;

    /* renamed from: y, reason: collision with root package name */
    public final LinearLayout f446201y;

    /* renamed from: z, reason: collision with root package name */
    public final LinearLayout f446202z;

    public e(View view, n0 n0Var, tl4.d dVar, bm4.d dVar2) {
        super(view, n0Var, dVar);
        this.F = new d(this);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.f42514kf5);
        this.f446201y = linearLayout;
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.kec);
        this.f446202z = linearLayout2;
        this.B = (ImageView) view.findViewById(R.id.kf6);
        this.C = (TextView) view.findViewById(R.id.kf8);
        this.D = (TextView) view.findViewById(R.id.kf9);
        NoteEditorVoiceBaseView noteEditorVoiceBaseView = (NoteEditorVoiceBaseView) view.findViewById(R.id.keh);
        this.A = noteEditorVoiceBaseView;
        noteEditorVoiceBaseView.setVoiceHelper(dVar2);
        this.f446250q.setVisibility(0);
        linearLayout.setVisibility(8);
        linearLayout2.setVisibility(0);
        this.f446242f.setVisibility(8);
        this.f446245i.setVisibility(8);
        this.f446250q.setOnClickListener(new c(this));
    }

    @Override // zl4.a
    public int h() {
        return 20;
    }

    @Override // zl4.u, zl4.a
    public void i(pl4.c cVar, int i16, int i17) {
        pl4.l lVar = (pl4.l) cVar;
        this.E = lVar;
        boolean z16 = lVar.f328385q;
        LinearLayout linearLayout = this.f446201y;
        LinearLayout linearLayout2 = this.f446202z;
        LinearLayout linearLayout3 = this.f446250q;
        if (z16) {
            linearLayout2.setVisibility(0);
            linearLayout.setVisibility(8);
            linearLayout3.setPadding(0, 0, 0, 0);
            boolean z17 = cVar.f328363i;
            NoteEditorVoiceBaseView noteEditorVoiceBaseView = this.A;
            if (z17) {
                noteEditorVoiceBaseView.setBackgroundResource(R.drawable.bbg);
            } else {
                noteEditorVoiceBaseView.setBackgroundResource(R.drawable.bbf);
            }
            pl4.l lVar2 = this.E;
            String str = lVar2.f328386r;
            int i18 = lVar2.f328414v;
            String str2 = lVar2.f328413u;
            noteEditorVoiceBaseView.getClass();
            boolean z18 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            noteEditorVoiceBaseView.f178071h = str;
            noteEditorVoiceBaseView.f178072i = i18;
            noteEditorVoiceBaseView.setText(str2);
        } else {
            linearLayout3.setPadding(26, 7, 0, 7);
            linearLayout2.setVisibility(8);
            linearLayout.setVisibility(0);
            ImageView imageView = this.B;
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
            boolean zBooleanValue = this.E.f328373x.booleanValue();
            TextView textView = this.D;
            TextView textView2 = this.C;
            if (zBooleanValue) {
                this.F.sendEmptyMessage(4096);
                textView2.setText(R.string.ce6);
                textView.setText(" " + ((String) kw0.a.b(a3.f181960a, this.E.f328412t)).toString());
            } else {
                textView2.setText(R.string.f47162ce5);
                textView.setText(" " + ((String) kw0.a.b(a3.f181960a, (int) kw0.a.a(this.E.f328415w))).toString());
            }
        }
        super.i(cVar, i16, i17);
    }
}
