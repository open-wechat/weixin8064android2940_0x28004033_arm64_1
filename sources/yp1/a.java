package yp1;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMFragment;
import java.util.ArrayList;
import pp4.u;
import rg0.j1;

/* loaded from: classes10.dex */
public class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ up1.a f438297d;

    /* renamed from: e */
    public final /* synthetic */ q f438298e;

    public a(q qVar, up1.a aVar) {
        this.f438298e = qVar;
        this.f438297d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!i9.SessionLocation.k(view.getContext(), null)) {
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        vp1.d.q().z(-1, false, true);
        boolean zF = cv0.c.f((String) j1.u().d().l(274436, null));
        q qVar = this.f438298e;
        if (zF) {
            h70.j jVar = (h70.j) n0.c(h70.j.class);
            Activity activity = (Activity) qVar.f438329b.getContext();
            ((g70.f) jVar).getClass();
            if (!u.d(activity, "android.permission.ACCESS_FINE_LOCATION", true)) {
                if (((Boolean) j1.u().d().m(y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue()) {
                    h70.j jVar2 = (h70.j) n0.c(h70.j.class);
                    Activity activity2 = (Activity) qVar.f438329b.getContext();
                    ((g70.f) jVar2).getClass();
                    u.i(activity2, "android.permission.ACCESS_FINE_LOCATION", 64);
                } else {
                    c01.b.c((Activity) qVar.f438329b.getContext(), qVar.f438329b.getContext().getResources().getString(R.string.gh2, k2.d()), 30764, true);
                }
                ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        } else {
            h70.j jVar3 = (h70.j) n0.c(h70.j.class);
            Activity activity3 = (Activity) qVar.f438329b.getContext();
            ((g70.f) jVar3).getClass();
            boolean zA = u.a(activity3, "android.permission.ACCESS_FINE_LOCATION", 64, null, null);
            m2.j("MicroMsg.EditorFooterPanel", "summerper checkPermission checkLocation[%b]", Boolean.valueOf(zA));
            if (!zA) {
                ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        Intent intent = new Intent();
        intent.putExtra("MMActivity.OverrideExitAnimation", R.anim.dd);
        intent.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.bc);
        intent.putExtra("map_view_type", 3);
        oq4.l.n(qVar.f438329b.getContext(), oa.b.LOCATION, ".ui.RedirectUI", intent, 4098);
        this.f438297d.u0(4096L);
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
