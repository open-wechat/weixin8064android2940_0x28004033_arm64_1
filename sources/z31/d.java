package z31;

import android.widget.CompoundButton;

/* loaded from: classes6.dex */
public final class d implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ p f441313a;

    public d(p pVar) {
        this.f441313a = pVar;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        kotlin.jvm.internal.o.g(compoundButton, "<anonymous parameter 0>");
        p pVar = this.f441313a;
        pVar.D.invoke(Boolean.valueOf(z16));
        pVar.f441341w.setEnabled(z16);
    }
}
