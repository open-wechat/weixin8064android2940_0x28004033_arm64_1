package yf3;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class lg extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final String f435734d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI3 f435735e;

    public lg(SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3, String str) {
        this.f435735e = sayHiWithSnsPermissionUI3;
        this.f435734d = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3$WriteRemarkSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3 = this.f435735e;
        sayHiWithSnsPermissionUI3.F[1] = 1;
        boolean z16 = sayHiWithSnsPermissionUI3.C;
        String str = this.f435734d;
        if (z16) {
            CharSequence text = sayHiWithSnsPermissionUI3.f145088i.getText();
            int iE = com.tencent.mm.ui.tools.q3.e(text.toString(), com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2);
            if (iE > 0) {
                sayHiWithSnsPermissionUI3.F[2] = 1;
            }
            i80.q qVar = (i80.q) bv4.n0.c(i80.q.class);
            AppCompatActivity context = sayHiWithSnsPermissionUI3.getContext();
            kg kgVar = new kg(this, text);
            ((h80.m) qVar).getClass();
            ok3.a.a(context, new i80.v(str, iE, 64, kgVar));
        } else {
            String strE = a45.f.e(str, 64);
            if (strE == null) {
                strE = "";
            }
            if (str != null && strE.length() < str.length()) {
                Toast.makeText(sayHiWithSnsPermissionUI3, sayHiWithSnsPermissionUI3.getString(R.string.f48610hy2), 0).show();
            }
            MMLimitedClearEditText mMLimitedClearEditText = sayHiWithSnsPermissionUI3.f145088i;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            float textSize = sayHiWithSnsPermissionUI3.f145088i.getTextSize();
            ((w90.e) xVar).getClass();
            mMLimitedClearEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(sayHiWithSnsPermissionUI3, strE, textSize));
            sayHiWithSnsPermissionUI3.f145088i.setSelection(strE.length());
            View view2 = sayHiWithSnsPermissionUI3.f145090m;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3$WriteRemarkSpan", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3$WriteRemarkSpan", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        sayHiWithSnsPermissionUI3.E[4] = 1;
        a.h(this, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3$WriteRemarkSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.f435735e.getResources().getColor(R.color.f35562ff));
        textPaint.setUnderlineText(false);
    }
}
