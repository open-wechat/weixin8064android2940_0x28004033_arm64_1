package y92;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import java.util.ArrayList;
import x52.nl;

/* loaded from: classes3.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d0 f432972d;

    public a0(d0 d0Var) {
        this.f432972d = d0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicLisencePanel$initContentView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d0 d0Var = this.f432972d;
        if (d0Var.f432996r != 1) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(d0Var.f111732d, R.anim.y);
            View view2 = d0Var.f432993o;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("lisenceContainer");
                throw null;
            }
            view2.startAnimation(animationLoadAnimation);
        } else {
            d0Var.getClass();
            nl.f420402a.s(d0Var.f432996r);
            aj0.c cVar = d0Var.f432989h;
            aj0.b bVar = aj0.b.G3;
            Bundle bundle = new Bundle();
            bundle.putInt("PARAM_FINDER_LIVE_LINK_MIC_POSITION", d0Var.f432994p);
            s92.a aVar = d0Var.f432995q;
            bundle.putByteArray("PARAM_FINDER_LIVE_LINK_MIC_BUFFER", aVar != null ? aVar.f354093a : null);
            s92.a aVar2 = d0Var.f432995q;
            bundle.putBoolean("PARAM_FINDER_LIVE_LINK_MIC_CAN_AUTO_LINK", aVar2 != null ? aVar2.f354094b : false);
            cVar.statusChange(bVar, bundle);
            d0Var.a();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicLisencePanel$initContentView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
