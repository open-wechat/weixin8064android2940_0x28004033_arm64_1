package yf3;

import android.app.ProgressDialog;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class n8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f435772d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f435773e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a9 f435774f;

    public n8(a9 a9Var, ProgressDialog progressDialog, String str) {
        this.f435774f = a9Var;
        this.f435772d = progressDialog;
        this.f435773e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        a9 a9Var = this.f435774f;
        g0Var.c(14553, 2, 3, a9Var.f435374e.K.h1());
        this.f435772d.show();
        a9Var.f435373d = false;
        a9Var.d(this.f435773e);
    }
}
