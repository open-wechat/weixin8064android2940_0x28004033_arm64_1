package yf3;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.AddDescriptionUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class w extends ClickableSpan {

    /* renamed from: d */
    public final String f436033d;

    /* renamed from: e */
    public final /* synthetic */ AddDescriptionUI f436034e;

    public w(AddDescriptionUI addDescriptionUI, String str) {
        this.f436034e = addDescriptionUI;
        this.f436033d = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/AddDescriptionUI$WriteRemarkSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        AddDescriptionUI addDescriptionUI = this.f436034e;
        CharSequence text = addDescriptionUI.f144886f.getText();
        int iE = com.tencent.mm.ui.tools.q3.e(text.toString(), com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2);
        ok3.a.a(addDescriptionUI.getContext(), new i80.v(this.f436033d, iE, 400, new v(this, text)));
        a.h(this, "com/tencent/mm/plugin/profile/ui/AddDescriptionUI$WriteRemarkSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.f436034e.getResources().getColor(R.color.ff));
        textPaint.setUnderlineText(false);
    }
}
