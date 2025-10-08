package zj4;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes6.dex */
public final class f implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f445322d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f445323e;

    public f(p pVar, g gVar) {
        this.f445322d = pVar;
        this.f445323e = gVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Intent intent = new Intent();
        g gVar = this.f445323e;
        x xVar = gVar.f445324a;
        boolean z16 = false;
        if (xVar != null && xVar.f445354a == 2) {
            intent.putExtra("browser_setting_result", 2);
        } else {
            if (xVar != null && xVar.f445354a == 1) {
                z16 = true;
            }
            if (z16) {
                intent.putExtra("browser_setting_result", 1);
                x xVar2 = gVar.f445324a;
                intent.putExtra("show_browser_resolve_info", xVar2 != null ? xVar2.f445355b : null);
                intent.putExtra("show_browser_with_animation", true);
            }
        }
        this.f445322d.b(-1, intent);
    }
}
