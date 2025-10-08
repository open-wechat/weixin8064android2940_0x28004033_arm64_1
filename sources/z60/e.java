package z60;

import android.content.Context;
import android.content.Intent;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import oq4.l;

/* loaded from: classes.dex */
public final class e extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f442035d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f442036e;

    public e(h0 h0Var, Context context) {
        this.f442035d = h0Var;
        this.f442036e = context;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/openway/util/ShareTipsUtil$checkShareTips$1$cs$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        o.g(widget, "widget");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", (String) this.f442035d.f292782d);
        l.j(this.f442036e, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/feature/openway/util/ShareTipsUtil$checkShareTips$1$cs$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        o.g(ds5, "ds");
        super.updateDrawState(ds5);
        ds5.setColor(this.f442036e.getColor(R.color.Link_100));
        ds5.setUnderlineText(false);
    }
}
