package yf3;

import android.app.ProgressDialog;

/* loaded from: classes7.dex */
public class v6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f436019d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.q3 f436020e;

    public v6(ProgressDialog progressDialog, com.tencent.mm.sdk.platformtools.q3 q3Var) {
        this.f436019d = progressDialog;
        this.f436020e = q3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ProgressDialog progressDialog = this.f436019d;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f436020e.sendEmptyMessage(0);
        }
    }
}
