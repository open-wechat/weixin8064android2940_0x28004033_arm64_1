package yf3;

import android.os.Looper;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;

/* loaded from: classes7.dex */
public class a8 extends ht4.t0 {

    /* renamed from: e */
    public final /* synthetic */ NormalUserFooterPreference f435372e;

    public a8(NormalUserFooterPreference normalUserFooterPreference) {
        this.f435372e = normalUserFooterPreference;
    }

    @Override // ht4.t0
    public void a(Object obj, Looper looper) {
        s.e.a(obj);
        if (looper == null) {
            looper = Looper.getMainLooper();
        }
        super.a(null, looper);
    }

    @Override // ht4.t0
    public void h(Object obj, Object obj2) {
        s.e.a(obj);
        String str = (String) obj2;
        boolean zEquals = str.equals("show_btn");
        NormalUserFooterPreference normalUserFooterPreference = this.f435372e;
        if (zEquals) {
            normalUserFooterPreference.K.h1();
            throw null;
        }
        if (str.equals("hide_btn")) {
            normalUserFooterPreference.K.h1();
            throw null;
        }
    }
}
