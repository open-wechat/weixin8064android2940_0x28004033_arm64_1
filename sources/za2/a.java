package za2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import md2.k4;
import wa2.m0;

/* loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f443048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f443049e;

    public a(c cVar, m0 m0Var) {
        this.f443048d = cVar;
        this.f443049e = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/base/FinderLiveBaseAudioRoomAnchorWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zA1 = k4.f304092a.A1();
        c cVar = this.f443048d;
        if (zA1) {
            m2.j(cVar.getTAG(), "click rect area but i am anchor, skipped", null);
        } else {
            String strR = this.f443049e.Y().r();
            xd2.p bindLinkMicUser = cVar.getBindLinkMicUser();
            if (x8.D0(strR, bindLinkMicUser != null ? bindLinkMicUser.f422719a : null)) {
                m2.j(cVar.getTAG(), "click rect area but is myself, skipped", null);
            } else {
                cVar.R();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/base/FinderLiveBaseAudioRoomAnchorWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
