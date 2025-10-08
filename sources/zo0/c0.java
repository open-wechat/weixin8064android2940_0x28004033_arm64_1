package zo0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.widgets.MJEditText;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i0 f446461d;

    /* renamed from: e */
    public final /* synthetic */ t f446462e;

    public c0(i0 i0Var, t tVar) {
        this.f446461d = i0Var;
        this.f446462e = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/textedit/TextEditTabPanelUIC$onFirstAttached$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f446461d.e4();
        MJEditText editText = this.f446462e.getSecondEditText();
        kotlin.jvm.internal.o.g(editText, "editText");
        editText.setInputType(1);
        editText.setCursorVisible(true);
        editText.setFocusableInTouchMode(true);
        editText.setSelection(editText.getText().length());
        editText.requestFocus();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/textedit/TextEditTabPanelUIC$onFirstAttached$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
