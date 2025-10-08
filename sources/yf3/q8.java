package yf3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;

/* loaded from: classes7.dex */
public class q8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r8 f435856d;

    public q8(r8 r8Var) {
        this.f435856d = r8Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        a9 a9Var = this.f435856d.f435898d.f435966f;
        NormalUserFooterPreference normalUserFooterPreference = a9Var.f435374e;
        nt0.b2.i0(normalUserFooterPreference.K);
        normalUserFooterPreference.K.H2();
        if (normalUserFooterPreference.W) {
            normalUserFooterPreference.f144977z1.setVisibility(0);
            a9Var.f();
        }
    }
}
