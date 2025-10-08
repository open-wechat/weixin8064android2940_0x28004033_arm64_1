package yo2;

import android.widget.RadioGroup;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayout;
import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputPanel;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.ui.widget.dialog.r1;
import ph5.n0;

/* loaded from: classes13.dex */
public final class x implements RadioGroup.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVoiceInputPanel f438216a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r1 f438217b;

    public x(FinderLiveVoiceInputPanel finderLiveVoiceInputPanel, r1 r1Var) {
        this.f438216a = finderLiveVoiceInputPanel;
        this.f438217b = r1Var;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public final void onCheckedChanged(RadioGroup group, int i16) {
        Integer num;
        kotlin.jvm.internal.o.g(group, "group");
        FinderLiveVoiceInputPanel finderLiveVoiceInputPanel = this.f438216a;
        finderLiveVoiceInputPanel.A = i16;
        TextView textView = finderLiveVoiceInputPanel.f128569i;
        if (textView != null) {
            String str = (String) n0.Y(finderLiveVoiceInputPanel.B, i16);
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
        if (finderLiveVoiceInputPanel.f128565e != null && (num = (Integer) n0.Y(finderLiveVoiceInputPanel.C, finderLiveVoiceInputPanel.A)) != null) {
            int iIntValue = num.intValue();
            FinderLiveVoiceInputLayout finderLiveVoiceInputLayout = finderLiveVoiceInputPanel.f128565e;
            if (finderLiveVoiceInputLayout != null) {
                finderLiveVoiceInputLayout.setLangType(iIntValue);
            }
        }
        g0 g0Var = this.f438217b.f198589c;
        if (g0Var != null) {
            g0Var.dismiss();
        }
    }
}
