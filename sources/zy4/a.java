package zy4;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.k0;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.search.multi.fragment.FTSMultiAllResultFragment;
import cz4.h0;
import d05.z;
import kotlin.jvm.internal.o;
import yy4.k;

/* loaded from: classes7.dex */
public final class a implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSMultiAllResultFragment f448290d;

    public a(FTSMultiAllResultFragment fTSMultiAllResultFragment) {
        this.f448290d = fTSMultiAllResultFragment;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        k kVar = (k) obj;
        StringBuilder sb6 = new StringBuilder("initDataObserver >> ");
        FTSMultiAllResultFragment fTSMultiAllResultFragment = this.f448290d;
        sb6.append(fTSMultiAllResultFragment.f190159r);
        m2.j("MicroMsg.FTSMultiAllResultFragment", sb6.toString(), null);
        if (fTSMultiAllResultFragment.f190159r) {
            m2.j("MicroMsg.FTSMultiAllResultFragment", "initDataObserver >> " + kVar, null);
            if (kVar == k.f440621f) {
                FragmentActivity activity = fTSMultiAllResultFragment.getActivity();
                o.d(activity);
                z zVar = z.f207384a;
                if (!(activity instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                fTSMultiAllResultFragment.W(((h0) zVar.a((AppCompatActivity) activity).a(h0.class)).D3());
                fTSMultiAllResultFragment.f190159r = false;
                return;
            }
            m2.j("MicroMsg.FTSMultiAllResultFragment", "initDataObserver >> setResult to gone", null);
            TextView textView = fTSMultiAllResultFragment.f190157p;
            if (textView != null) {
                textView.setVisibility(8);
            }
            RecyclerView recyclerView = fTSMultiAllResultFragment.f190156o;
            if (recyclerView == null) {
                return;
            }
            recyclerView.setVisibility(8);
        }
    }
}
