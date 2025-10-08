package yf3;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class p6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s6 f435824d;

    public p6(s6 s6Var) {
        this.f435824d = s6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        if (com.tencent.mm.sdk.platformtools.a0.f181947b == 1) {
            Intent intentAddFlags = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.tencent.qqpim")).addFlags(268435456);
            s6 s6Var = this.f435824d;
            if (com.tencent.mm.sdk.platformtools.x8.I0(s6Var.f435932d, intentAddFlags, true, false)) {
                try {
                    Context context = s6Var.f435932d;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intentAddFlags);
                    Collections.reverse(arrayList);
                    a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/ContactWidgetQQSync$2", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    a.f(context, "com/tencent/mm/plugin/profile/ui/ContactWidgetQQSync$2", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ContactWidgetQQSync", e16, "", new Object[0]);
                }
            }
        }
    }
}
