package yd3;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class b extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final Context f434977d;

    /* renamed from: e, reason: collision with root package name */
    public a f434978e = null;

    /* renamed from: f, reason: collision with root package name */
    public final int f434979f;

    /* renamed from: g, reason: collision with root package name */
    public final int f434980g;

    public b(Context context) {
        this.f434977d = null;
        this.f434979f = -1;
        this.f434980g = -1;
        this.f434977d = context;
        this.f434979f = context.getResources().getColor(R.color.f36205xs);
        this.f434980g = -1;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/order/util/MallClickableSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        a aVar = this.f434978e;
        if (aVar != null) {
            aVar.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/order/util/MallClickableSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setFakeBoldText(true);
        textPaint.setColor(this.f434979f);
        textPaint.setUnderlineText(false);
        textPaint.bgColor = this.f434980g;
    }
}
