package yf3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.HelperHeaderPreference;

/* loaded from: classes7.dex */
public class g7 implements n7 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f435564a;

    public g7(Context context) {
        this.f435564a = context;
    }

    @Override // yf3.n7
    public void a(HelperHeaderPreference helperHeaderPreference) {
        helperHeaderPreference.W(true);
    }

    @Override // yf3.n7
    public CharSequence getHint() {
        return this.f435564a.getString(R.string.bdw);
    }

    @Override // yf3.n7
    public void onDetach() {
    }
}
