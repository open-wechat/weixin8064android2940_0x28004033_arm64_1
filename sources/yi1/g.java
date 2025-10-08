package yi1;

import android.content.DialogInterface;
import com.tencent.mm.ui.widget.dialog.g0;

/* loaded from: classes7.dex */
public class g implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f437045d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.g f437046e;

    public g(g0 g0Var, com.tencent.mm.ui.widget.dialog.g gVar) {
        this.f437045d = g0Var;
        this.f437046e = gVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f437045d.dismiss();
        com.tencent.mm.ui.widget.dialog.g gVar = this.f437046e;
        if (gVar != null) {
            gVar.a(false, null, 0);
        }
    }
}
