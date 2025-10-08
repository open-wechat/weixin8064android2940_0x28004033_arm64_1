package za2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import md2.k4;
import wa2.m0;
import wa2.o0;

/* loaded from: classes3.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m0 f443068d;

    /* renamed from: e */
    public final /* synthetic */ l f443069e;

    /* renamed from: f */
    public final /* synthetic */ o0 f443070f;

    public g(m0 m0Var, l lVar, o0 o0Var) {
        this.f443068d = m0Var;
        this.f443069e = lVar;
        this.f443070f = o0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        l92.a bindMicData;
        o0 o0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/base/FinderLiveMicBaseCoverAnchorWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zA1 = k4.f304092a.A1();
        m0 m0Var = this.f443068d;
        l lVar = this.f443069e;
        if (zA1) {
            if (m0Var.Y().w() && (bindMicData = lVar.getBindMicData()) != null && (o0Var = this.f443070f) != null) {
                o0Var.f(bindMicData);
            }
            m2.j(lVar.getTAG(), "click rect area but i am anchor, skipped", null);
        } else {
            String strR = m0Var.Y().r();
            xd2.p bindLinkMicUser = lVar.getBindLinkMicUser();
            if (x8.D0(strR, bindLinkMicUser != null ? bindLinkMicUser.f422719a : null)) {
                m2.j(lVar.getTAG(), "click rect area but is myself, skipped", null);
            } else {
                lVar.R();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/base/FinderLiveMicBaseCoverAnchorWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
