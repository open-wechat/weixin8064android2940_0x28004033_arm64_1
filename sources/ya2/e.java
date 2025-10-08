package ya2;

import android.content.Context;
import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.R;
import oh5.f0;
import wq4.l35;
import wq4.mn1;
import wq4.na4;
import wq4.x6;
import zd2.d4;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f433399d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar) {
        super(1);
        this.f433399d = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        l35 l35Var;
        mn1 mn1Var = (mn1) obj;
        if (mn1Var != null) {
            h hVar = this.f433399d;
            int i16 = 0;
            hVar.R(false);
            x6 x6Var = (x6) mn1Var.getCustom(1);
            int integer = x6Var != null ? x6Var.getInteger(0) : 0;
            TextView textView = hVar.Q;
            if (textView == null) {
                kotlin.jvm.internal.o.o("serviceText");
                throw null;
            }
            Context context = hVar.f111497e;
            textView.setText(integer > 0 ? context.getResources().getString(R.string.mmt, Integer.valueOf(integer)) : context.getResources().getString(R.string.mms));
            TextView textView2 = hVar.P;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("micPriceText");
                throw null;
            }
            na4 na4Var = ((d4) hVar.H.a(d4.class)).T;
            if (na4Var != null && (l35Var = na4Var.f405538g) != null) {
                i16 = l35Var.f403720f;
            }
            textView2.setText(String.valueOf(i16));
            h.Q(hVar).n();
            ((xa2.f) ((oh5.n) hVar.N).getValue()).r("onBind");
        }
        return f0.f319900a;
    }
}
