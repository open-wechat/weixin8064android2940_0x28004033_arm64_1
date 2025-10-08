package yq0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f438620d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f438621e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f438622f;

    public s(u uVar, int i16, x xVar) {
        this.f438620d = uVar;
        this.f438621e = i16;
        this.f438622f = xVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautyAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f438620d.f438637g.invoke(Integer.valueOf(this.f438621e), this.f438622f);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautyAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
