package yf3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.RecommendDeleteContactUI;
import java.util.Iterator;
import java.util.List;
import mx4.a;

/* loaded from: classes3.dex */
public final class jb implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecommendDeleteContactUI f435666d;

    public jb(RecommendDeleteContactUI recommendDeleteContactUI, int i16) {
        this.f435666d = recommendDeleteContactUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        RecommendDeleteContactUI recommendDeleteContactUI = this.f435666d;
        List list = recommendDeleteContactUI.f145034t.f307687d;
        int i16 = 0;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((a) it.next()).f307684f && (i16 = i16 + 1) < 0) {
                    ph5.c0.o();
                    throw null;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendDeleteContactUI", "showDeleteTipsBottomSheet: count:%s", Integer.valueOf(i16));
        g4Var.d(1, recommendDeleteContactUI.getContext().getResources().getColor(R.color.f36315a32), recommendDeleteContactUI.getContext().getString(R.string.mf9, String.valueOf(i16)));
    }
}
