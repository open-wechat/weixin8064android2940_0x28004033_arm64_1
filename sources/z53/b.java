package z53;

import android.content.DialogInterface;
import rg0.j1;

/* loaded from: classes.dex */
public class b implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ d f441990d;

    public b(d dVar) {
        this.f441990d = dVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        j1.d().d(this.f441990d.f441993f);
    }
}
