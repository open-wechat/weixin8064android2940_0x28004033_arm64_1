package ya2;

import android.os.Bundle;
import android.widget.TextView;
import oh5.f0;
import wq4.l35;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ h f433398d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar) {
        super(3);
        this.f433398d = hVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        l35 l35Var = (l35) obj2;
        String focusId = (String) obj3;
        kotlin.jvm.internal.o.g(focusId, "focusId");
        if (!zBooleanValue && l35Var != null) {
            h hVar = this.f433398d;
            TextView textView = hVar.P;
            if (textView == null) {
                kotlin.jvm.internal.o.o("micPriceText");
                throw null;
            }
            textView.setText(String.valueOf(l35Var.f403720f));
            boolean z16 = l35Var.f403724m;
            aj0.c cVarL = hVar.I.l();
            aj0.b bVar = aj0.b.B4;
            Bundle bundle = new Bundle();
            bundle.putString("PARAM_FINDER_LIVE_FORCE_USER_ID", focusId);
            bundle.putInt("PARAM_FINDER_LIVE_MIC_MODE", z16 ? 2 : 1);
            cVarL.statusChange(bVar, bundle);
        }
        return f0.f319900a;
    }
}
