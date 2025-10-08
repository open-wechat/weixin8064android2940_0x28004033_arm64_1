package yj1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.tools.tb;

/* loaded from: classes9.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wm.j f437265d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xj1.e f437266e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f437267f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(wm.j jVar, xj1.e eVar, View view) {
        super(1);
        this.f437265d = jVar;
        this.f437266e = eVar;
        this.f437267f = view;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i16 = 8;
        wm.j jVar = this.f437265d;
        if (zBooleanValue) {
            w wVar = (w) jVar;
            TextView textView = wVar.f437261t;
            xj1.e eVar = this.f437266e;
            if (eVar.field_unReadCount > 0 && eVar.field_readStatus == 0) {
                i16 = 0;
            }
            textView.setVisibility(i16);
            wVar.f437261t.setText(String.valueOf(eVar.field_unReadCount));
            TextView textView2 = wVar.f437261t;
            View view = this.f437267f;
            textView2.setBackgroundResource(tb.b(view.getContext(), eVar.field_unReadCount));
            wVar.f437261t.setTextSize(0, is4.a.f(view.getContext(), R.dimen.f37437ad3) * is4.a.m(view.getContext()));
        } else {
            ((w) jVar).f437261t.setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
