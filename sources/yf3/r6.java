package yf3;

import android.app.ProgressDialog;

/* loaded from: classes7.dex */
public class r6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f435894d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f435895e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s6 f435896f;

    public r6(s6 s6Var, boolean z16, ProgressDialog progressDialog) {
        this.f435896f = s6Var;
        this.f435894d = z16;
        this.f435895e = progressDialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f435896f.getClass();
        boolean z16 = this.f435894d;
        nt0.ub.b(6, z16 ? "3" : "4");
        int iO = nt0.w1.o();
        int i16 = z16 ? iO & (-129) : iO | 128;
        nt0.n8.b().q().w(34, Integer.valueOf(i16));
        ((lv0.b0) nt0.n8.b().x()).f(new lv0.t(2048, "", "", 0, "", "", "", 0, 0, 0, "", "", "", i16, "", 0, "", 0));
        if (!z16) {
            nt0.g9.k("qqsync");
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).k("qqsync");
        }
        com.tencent.mm.sdk.platformtools.x3.h(new q6(this));
    }
}
