package yx4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r f440313d;

    /* renamed from: e */
    public final /* synthetic */ int f440314e;

    public q(r rVar, int i16) {
        this.f440313d = rVar;
        this.f440314e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/query/MediaHistoryQuerySugAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f440313d.f440316e.invoke(Integer.valueOf(this.f440314e));
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/query/MediaHistoryQuerySugAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
