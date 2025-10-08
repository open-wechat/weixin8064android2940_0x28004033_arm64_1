package yf3;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.ui.MMActivity;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class n4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f435764d;

    /* renamed from: e */
    public final /* synthetic */ b5 f435765e;

    public n4(b5 b5Var, String str) {
        this.f435765e = b5Var;
        this.f435764d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setFlags(268435456);
        intent.setData(Uri.parse("tel:" + this.f435764d));
        b5 b5Var = this.f435765e;
        if (com.tencent.mm.sdk.platformtools.x8.I0(b5Var.f435395d, intent, true, false)) {
            try {
                MMActivity mMActivity = b5Var.f435395d;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                a.d(mMActivity, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/ContactWidgetBizInfo$16", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                mMActivity.startActivity((Intent) arrayList.get(0));
                a.f(mMActivity, "com/tencent/mm/plugin/profile/ui/ContactWidgetBizInfo$16", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ContactWidgetBizInfo", e16, "", new Object[0]);
            }
        }
    }
}
