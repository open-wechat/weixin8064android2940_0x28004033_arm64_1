package ze2;

import android.view.View;
import c75.s0;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class h implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f444428d;

    /* renamed from: e */
    public final /* synthetic */ s0 f444429e;

    /* renamed from: f */
    public final /* synthetic */ af2.a f444430f;

    public h(m mVar, s0 s0Var, af2.a aVar) {
        this.f444428d = mVar;
        this.f444429e = s0Var;
        this.f444430f = aVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/megavideo/topstory/flow/convert/MegaVideoCardConvert$onBindViewHolder$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        kotlin.jvm.internal.o.d(view);
        m.n(this.f444428d, this.f444429e, view, this.f444430f, null);
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/megavideo/topstory/flow/convert/MegaVideoCardConvert$onBindViewHolder$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
