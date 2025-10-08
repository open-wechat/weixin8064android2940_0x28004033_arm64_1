package yf3;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes7.dex */
public class m8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a9 f435750d;

    public m8(a9 a9Var) {
        this.f435750d = a9Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        a9 a9Var = this.f435750d;
        g0Var.c(14553, 2, 4, a9Var.f435374e.K.h1());
        a9Var.f435373d = true;
        Intent intent = new Intent();
        intent.putExtra("Chat_User", a9Var.f435374e.K.h1());
        intent.addFlags(67108864);
        oq4.l.u(a9Var.f435374e.f186180d, ".ui.chatting.ChattingUI", intent, null);
    }
}
