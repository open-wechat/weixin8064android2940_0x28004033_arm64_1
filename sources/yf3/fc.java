package yf3;

import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMLimitedClearEditTextWithPhoto;
import di5.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class fc extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final String f435547d;

    /* renamed from: e, reason: collision with root package name */
    public final String f435548e;

    /* renamed from: f, reason: collision with root package name */
    public final a f435549f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ud f435550g;

    public fc(ud udVar, String str, String picPath, a onSpanClickCallback) {
        kotlin.jvm.internal.o.g(picPath, "picPath");
        kotlin.jvm.internal.o.g(onSpanClickCallback, "onSpanClickCallback");
        this.f435550g = udVar;
        this.f435547d = str;
        this.f435548e = picPath;
        this.f435549f = onSpanClickCallback;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/SayHiPictureUIC$WriteSayHiSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        Object[] objArr = new Object[2];
        String str = this.f435547d;
        objArr[0] = str != null ? Integer.valueOf(str.length()) : "";
        String str2 = this.f435548e;
        objArr[1] = str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", "WriteSayHiSpan onClick() called hiContent:%s picPath:%s", objArr);
        ud udVar = this.f435550g;
        ud.C3(udVar, 2, 0);
        this.f435549f.invoke();
        String strE = a45.f.e(str, 100);
        String str3 = strE != null ? strE : "";
        MMLimitedClearEditTextWithPhoto mMLimitedClearEditTextWithPhotoF3 = udVar.F3();
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity activity = udVar.getActivity();
        float textSize = udVar.F3().getTextSize();
        ((w90.e) xVar).getClass();
        SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(activity, str3, textSize);
        kotlin.jvm.internal.o.f(spannableStringJ, "spanForSmiley(...)");
        mMLimitedClearEditTextWithPhotoF3.setText(spannableStringJ);
        if (!TextUtils.isEmpty(str2)) {
            udVar.N3(str2);
        }
        udVar.F3().setSelection(str3.length());
        TextView textView = (TextView) ((oh5.n) udVar.f436003p).getValue();
        if (textView != null) {
            textView.setVisibility(8);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/SayHiPictureUIC$WriteSayHiSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f435550g.getActivity().getResources().getColor(R.color.f35562ff));
        ds5.setUnderlineText(false);
    }
}
