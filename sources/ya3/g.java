package ya3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h f433465d;

    /* renamed from: e */
    public final /* synthetic */ int f433466e;

    /* renamed from: f */
    public final /* synthetic */ c f433467f;

    public g(h hVar, int i16, c cVar) {
        this.f433465d = hVar;
        this.f433466e = i16;
        this.f433467f = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/model/flex/MusicMvFlexVideoItemConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f fVar = this.f433465d.f433468e;
        if (fVar != null) {
            fVar.a(this.f433466e, this.f433467f);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/model/flex/MusicMvFlexVideoItemConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
