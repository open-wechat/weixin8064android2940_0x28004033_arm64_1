package ze2;

import android.view.View;
import c75.s0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import oh5.f0;
import ye2.p0;

/* loaded from: classes2.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f444431d;

    /* renamed from: e */
    public final /* synthetic */ s0 f444432e;

    /* renamed from: f */
    public final /* synthetic */ int f444433f;

    /* renamed from: g */
    public final /* synthetic */ af2.a f444434g;

    public i(m mVar, s0 s0Var, int i16, af2.a aVar) {
        this.f444431d = mVar;
        this.f444432e = s0Var;
        this.f444433f = i16;
        this.f444434g = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        f0 f0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/megavideo/topstory/flow/convert/MegaVideoCardConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = this.f444431d;
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.e eVar = mVar.f444441e;
        if (eVar != null) {
            ((p0) eVar).m(this.f444432e, this.f444433f, this.f444434g.f2892i, mVar.f444447n);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            mVar.getClass();
            m2.e("Finder.MegaVideoCardConvert", "blur_cover_image click but action callback is null!", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/megavideo/topstory/flow/convert/MegaVideoCardConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
