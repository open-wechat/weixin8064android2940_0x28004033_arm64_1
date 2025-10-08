package ze2;

import android.view.View;
import c75.s0;
import java.util.ArrayList;
import ye2.p0;

/* loaded from: classes2.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f444435d;

    /* renamed from: e */
    public final /* synthetic */ s0 f444436e;

    /* renamed from: f */
    public final /* synthetic */ int f444437f;

    /* renamed from: g */
    public final /* synthetic */ af2.a f444438g;

    public j(m mVar, s0 s0Var, int i16, af2.a aVar) {
        this.f444435d = mVar;
        this.f444436e = s0Var;
        this.f444437f = i16;
        this.f444438g = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/megavideo/topstory/flow/convert/MegaVideoCardConvert$onBindViewHolder$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.e eVar = this.f444435d.f444441e;
        if (eVar != null) {
            ((p0) eVar).m(this.f444436e, this.f444437f, this.f444438g.f2892i, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/megavideo/topstory/flow/convert/MegaVideoCardConvert$onBindViewHolder$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
