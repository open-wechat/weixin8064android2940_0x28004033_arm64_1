package yq0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class e2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g2 f438500d;

    /* renamed from: e */
    public final /* synthetic */ int f438501e;

    /* renamed from: f */
    public final /* synthetic */ i2 f438502f;

    public e2(g2 g2Var, int i16, i2 i2Var) {
        this.f438500d = g2Var;
        this.f438501e = i16;
        this.f438502f = i2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/FilterAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f438500d.f438521f.invoke(Integer.valueOf(this.f438501e), this.f438502f);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/FilterAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
