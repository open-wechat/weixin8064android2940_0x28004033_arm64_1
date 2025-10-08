package zl2;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import dz0.na;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONException;
import ph5.c1;

/* loaded from: classes2.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w f446139d;

    public u(w wVar) {
        this.f446139d = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uic/FinderPostAddTagUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f446139d;
        Map mapJ = c1.j(new oh5.l("tag_type", Integer.valueOf(wVar.f446146f)), new oh5.l("tag_sec_key", wVar.f446147g));
        q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(wVar.getActivity()), false, 2, null);
        FinderJumpInfo finderJumpInfo = bVarT != null ? (FinderJumpInfo) bVarT.D0().getCustom(43) : null;
        bv4.m mVarC = bv4.n0.c(na.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((com.tencent.mm.plugin.finder.assist.j0) ((na) mVarC)).Hh(wVar.getContext(), finderJumpInfo, mapJ, null, new t(wVar));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uic/FinderPostAddTagUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
