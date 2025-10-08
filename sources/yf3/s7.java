package yf3;

import android.view.View;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.NormalProfileHeaderPreference;

/* loaded from: classes7.dex */
public class s7 implements de3.k {
    public s7(NormalProfileHeaderPreference normalProfileHeaderPreference) {
    }

    @Override // de3.k
    public boolean a(View view) {
        ((ce3.r) bv4.n0.c(ce3.r.class)).getClass();
        view.startAnimation(AnimationUtils.loadAnimation(com.tencent.mm.sdk.platformtools.a3.f181960a, R.anim.x));
        return true;
    }
}
