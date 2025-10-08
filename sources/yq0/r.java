package yq0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u f438608d;

    /* renamed from: e */
    public final /* synthetic */ int f438609e;

    /* renamed from: f */
    public final /* synthetic */ x f438610f;

    public r(u uVar, int i16, x xVar) {
        this.f438608d = uVar;
        this.f438609e = i16;
        this.f438610f = xVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautyAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f438608d.f438637g.invoke(Integer.valueOf(this.f438609e), this.f438610f);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautyAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
