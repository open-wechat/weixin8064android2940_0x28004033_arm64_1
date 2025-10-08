package yf3;

import android.content.DialogInterface;
import android.widget.CheckBox;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;

/* loaded from: classes7.dex */
public class c8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckBox f435451d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e8 f435452e;

    public c8(e8 e8Var, CheckBox checkBox) {
        this.f435452e = e8Var;
        this.f435451d = checkBox;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        e8 e8Var = this.f435452e;
        a9 a9Var = e8Var.f435517d.f435803d;
        NormalUserFooterPreference normalUserFooterPreference = a9Var.f435374e;
        nt0.b2.i0(normalUserFooterPreference.K);
        normalUserFooterPreference.K.H2();
        if (normalUserFooterPreference.W) {
            normalUserFooterPreference.f144977z1.setVisibility(0);
            a9Var.f();
        }
        o8 o8Var = e8Var.f435517d;
        if (o8Var.f435803d.f435374e.K.getSource() == 18) {
            o8Var.f435803d.f435374e.M = 9;
            if (this.f435451d.isChecked()) {
                a9.b(o8Var.f435803d);
            }
        }
    }
}
