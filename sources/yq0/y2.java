package yq0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class y2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a3 f438670d;

    /* renamed from: e */
    public final /* synthetic */ int f438671e;

    /* renamed from: f */
    public final /* synthetic */ b3 f438672f;

    public y2(a3 a3Var, int i16, b3 b3Var) {
        this.f438670d = a3Var;
        this.f438671e = i16;
        this.f438672f = b3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/MakeupAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f438670d.f438469f.invoke(Integer.valueOf(this.f438671e), this.f438672f);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/MakeupAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
