package y92;

import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class z implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ d0 f433227a;

    public z(d0 d0Var) {
        this.f433227a = d0Var;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton buttonView, boolean z16) {
        kotlin.jvm.internal.o.g(buttonView, "buttonView");
        d0 d0Var = this.f433227a;
        CheckBox checkBox = d0Var.f432991m;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("lisenceCheck");
            throw null;
        }
        d0Var.f432996r = checkBox.isChecked() ? 1 : 0;
        TextView textView = d0Var.f432990i;
        if (textView != null) {
            textView.setActivated(d0Var.f432996r != 0);
        } else {
            kotlin.jvm.internal.o.o("okBtn");
            throw null;
        }
    }
}
