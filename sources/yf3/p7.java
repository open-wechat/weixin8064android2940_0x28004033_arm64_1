package yf3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.HelperHeaderPreference;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;

/* loaded from: classes7.dex */
public class p7 implements n7 {

    /* renamed from: a */
    public final Context f435825a;

    public p7(Context context) {
        this.f435825a = context;
    }

    @Override // yf3.n7
    public void a(HelperHeaderPreference helperHeaderPreference) {
        helperHeaderPreference.W((nt0.w1.o() & TPMediaCodecProfileLevel.HEVCMainTierLevel62) == 0);
    }

    @Override // yf3.n7
    public CharSequence getHint() {
        return this.f435825a.getString(R.string.ber);
    }

    @Override // yf3.n7
    public void onDetach() {
    }
}
