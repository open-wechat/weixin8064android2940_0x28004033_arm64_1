package yf3;

import android.content.DialogInterface;
import android.widget.CheckBox;

/* loaded from: classes7.dex */
public class d8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckBox f435486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e8 f435487e;

    public d8(e8 e8Var, CheckBox checkBox) {
        this.f435487e = e8Var;
        this.f435486d = checkBox;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws Throwable {
        e8 e8Var = this.f435487e;
        e8Var.f435517d.f435803d.c();
        if (e8Var.f435517d.f435803d.f435374e.K.getSource() == 18) {
            e8Var.f435517d.f435803d.f435374e.M = 9;
            if (this.f435486d.isChecked()) {
                a9.b(e8Var.f435517d.f435803d);
            }
        }
    }
}
