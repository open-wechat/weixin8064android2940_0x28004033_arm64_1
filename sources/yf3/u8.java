package yf3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class u8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a9 f435988d;

    public u8(a9 a9Var) {
        this.f435988d = a9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$BaseHandler$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a9 a9Var = this.f435988d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NormalUserFooterPreference", "sendButton onClick %s", a9Var.f435374e.K.h1());
        NormalUserFooterPreference normalUserFooterPreference = a9Var.f435374e;
        if (normalUserFooterPreference.V) {
            String strH1 = normalUserFooterPreference.K.h1();
            Intent intent = new Intent();
            intent.addFlags(67108864);
            boolean z16 = normalUserFooterPreference.L;
            Context context = normalUserFooterPreference.f186180d;
            if (z16) {
                intent.putExtra("Chat_User", strH1);
                intent.putExtra("Chat_Mode", 1);
                ((Activity) context).setResult(-1, intent);
            } else {
                intent.putExtra("Chat_User", strH1);
                intent.putExtra("Chat_Mode", 1);
                ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.h(intent, context);
            }
        } else {
            a9Var.getClass();
            Intent intent2 = new Intent();
            intent2.addFlags(67108864);
            NormalUserFooterPreference normalUserFooterPreference2 = a9Var.f435374e;
            boolean z17 = normalUserFooterPreference2.L;
            Context context2 = normalUserFooterPreference2.f186180d;
            if (z17) {
                intent2.putExtra("Chat_User", normalUserFooterPreference2.K.h1());
                intent2.putExtra("Chat_Mode", 1);
                ((Activity) context2).setResult(-1, intent2);
            } else {
                intent2.putExtra("Chat_User", normalUserFooterPreference2.K.h1());
                intent2.putExtra("Chat_Mode", 1);
                ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.h(intent2, context2);
            }
        }
        com.tencent.mm.plugin.profile.l1.fa(a9Var.f435374e.C1.getIntent(), 4, 1, a9Var.f435374e.K.h1());
        a.h(this, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$BaseHandler$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
