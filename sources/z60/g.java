package z60;

import android.view.View;
import java.util.ArrayList;
import tw4.g3;

/* loaded from: classes6.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f442038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f442039e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f442040f;

    public g(g3 g3Var, di5.a aVar, int i16) {
        this.f442038d = g3Var;
        this.f442039e = aVar;
        this.f442040f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/openway/util/ShareTipsUtil$showTips$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f442038d.f198535d.dismiss();
        this.f442039e.invoke();
        i.f442042a.c(this.f442040f);
        ie0.a.h(this, "com/tencent/mm/feature/openway/util/ShareTipsUtil$showTips$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
