package yf3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.HelperHeaderPreference;

/* loaded from: classes7.dex */
public class i7 implements n7 {

    /* renamed from: a */
    public final Context f435638a;

    public i7(Context context) {
        this.f435638a = context;
    }

    @Override // yf3.n7
    public void a(HelperHeaderPreference helperHeaderPreference) {
        helperHeaderPreference.W((nt0.w1.o() & 32768) == 0);
    }

    @Override // yf3.n7
    public CharSequence getHint() {
        return this.f435638a.getString(R.string.bdt);
    }

    @Override // yf3.n7
    public void onDetach() {
    }
}
