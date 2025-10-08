package yq0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class o1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q1 f438588d;

    /* renamed from: e */
    public final /* synthetic */ int f438589e;

    /* renamed from: f */
    public final /* synthetic */ r1 f438590f;

    public o1(q1 q1Var, int i16, r1 r1Var) {
        this.f438588d = q1Var;
        this.f438589e = i16;
        this.f438590f = r1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/FaceEffectAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f438588d.f438606f.invoke(Integer.valueOf(this.f438589e), this.f438590f);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/FaceEffectAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
