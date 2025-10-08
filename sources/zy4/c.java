package zy4;

import android.widget.TextView;
import androidx.lifecycle.k0;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.search.multi.fragment.FTSMultiNormalResultFragment;
import cz4.a2;
import java.util.ArrayList;
import yy4.k;

/* loaded from: classes7.dex */
public final class c implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSMultiNormalResultFragment f448292d;

    public c(FTSMultiNormalResultFragment fTSMultiNormalResultFragment) {
        this.f448292d = fTSMultiNormalResultFragment;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        k kVar = (k) obj;
        StringBuilder sb6 = new StringBuilder("observe >> ");
        FTSMultiNormalResultFragment fTSMultiNormalResultFragment = this.f448292d;
        sb6.append(fTSMultiNormalResultFragment.f190161n);
        sb6.append(", searchState: ");
        sb6.append(kVar);
        m2.j("MicroMsg.FTSMultiNormalResultFragment", sb6.toString(), null);
        a2 a2VarX = fTSMultiNormalResultFragment.X();
        ArrayList arrayList = a2VarX != null ? a2VarX.f207064m : null;
        if (kVar == k.f440621f) {
            fTSMultiNormalResultFragment.W(arrayList);
            return;
        }
        RecyclerView recyclerView = fTSMultiNormalResultFragment.f190163p;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        TextView textView = fTSMultiNormalResultFragment.f190164q;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }
}
