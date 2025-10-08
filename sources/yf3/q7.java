package yf3;

import android.widget.PopupWindow;
import com.tencent.mm.plugin.profile.ui.NormalProfileHeaderPreference;

/* loaded from: classes7.dex */
public class q7 implements PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ y7 f435854d;

    /* renamed from: e */
    public final /* synthetic */ CharSequence f435855e;

    public q7(NormalProfileHeaderPreference normalProfileHeaderPreference, y7 y7Var, CharSequence charSequence) {
        this.f435854d = y7Var;
        this.f435855e = charSequence;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f435854d.setText(this.f435855e);
    }
}
