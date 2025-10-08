package y92;

import android.view.View;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import org.json.JSONException;
import yc2.f4;

/* loaded from: classes3.dex */
public final class d1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f1 f432997d;

    public d1(f1 f1Var) {
        this.f432997d = f1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String str;
        xd2.p pVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicTagEditWidget$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f1 f1Var = this.f432997d;
        MMEditText mMEditText = f1Var.f433008n;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("editText");
            throw null;
        }
        String string = mMEditText.getEditableText().toString();
        if (((zd2.x0) f1Var.f433006i.a(zd2.x0.class)).S3()) {
            qa2.s sVar = qa2.s.f334078a;
            f4 f4Var = f4.f433869m;
            l92.a aVar = f1Var.f433011q;
            if (aVar == null || (pVar = aVar.f296806a) == null || (str = pVar.f422721c) == null) {
                str = "";
            }
            qa2.s.g(sVar, f4Var, str, 0, 0, 12, null);
        }
        kotlinx.coroutines.x0 x0VarA = f1Var.f433007m.a();
        if (x0VarA != null) {
            kotlinx.coroutines.l.d(x0VarA, null, null, new c1(f1Var, string, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicTagEditWidget$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
