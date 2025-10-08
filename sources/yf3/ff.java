package yf3;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class ff extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final String f435553d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI f435554e;

    public ff(SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI, String str) {
        this.f435554e = sayHiWithSnsPermissionUI;
        this.f435553d = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI$WriteRemarkSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = this.f435554e;
        sayHiWithSnsPermissionUI.A[1] = 1;
        boolean z16 = sayHiWithSnsPermissionUI.f145075x;
        String str = this.f435553d;
        if (z16) {
            CharSequence text = sayHiWithSnsPermissionUI.f145053i.getText();
            int iE = com.tencent.mm.ui.tools.q3.e(text.toString(), com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2);
            if (iE > 0) {
                sayHiWithSnsPermissionUI.A[2] = 1;
            }
            i80.q qVar = (i80.q) bv4.n0.c(i80.q.class);
            AppCompatActivity context = sayHiWithSnsPermissionUI.getContext();
            ef efVar = new ef(this, text);
            ((h80.m) qVar).getClass();
            ok3.a.a(context, new i80.v(str, iE, 64, efVar));
        } else {
            sayHiWithSnsPermissionUI.F = true;
            String strE = a45.f.e(str, 64);
            if (strE == null) {
                strE = "";
            }
            if (str != null && strE.length() < str.length()) {
                Toast.makeText(sayHiWithSnsPermissionUI, sayHiWithSnsPermissionUI.getString(R.string.f48610hy2), 0).show();
            }
            MMLimitedClearEditText mMLimitedClearEditText = sayHiWithSnsPermissionUI.f145053i;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            float textSize = sayHiWithSnsPermissionUI.f145053i.getTextSize();
            ((w90.e) xVar).getClass();
            mMLimitedClearEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(sayHiWithSnsPermissionUI, strE, textSize));
            sayHiWithSnsPermissionUI.f145053i.setSelection(strE.length());
            View view2 = sayHiWithSnsPermissionUI.f145055m;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI$WriteRemarkSpan", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI$WriteRemarkSpan", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        sayHiWithSnsPermissionUI.f145081z[4] = 1;
        a.h(this, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI$WriteRemarkSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.f435554e.getResources().getColor(R.color.f35562ff));
        textPaint.setUnderlineText(false);
    }
}
