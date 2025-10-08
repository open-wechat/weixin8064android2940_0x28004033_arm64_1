package zc;

import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;

/* loaded from: classes6.dex */
public class s0 extends p0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f443447a;

    public s0(u0 u0Var) {
        this.f443447a = u0Var;
    }

    @Override // zc.p0
    public String a() {
        u0 u0Var = this.f443447a;
        if (u0Var.f443454o == null) {
            String strJ = u0Var.j();
            if (TextUtils.isEmpty(strJ)) {
                strJ = "";
            }
            u0Var.f443454o = strJ;
        }
        return u0Var.f443454o;
    }

    @Override // zc.p0
    public void b(String str) {
        u0 u0Var = this.f443447a;
        j jVar = u0Var.f443409g;
        if (((t0) jVar) != null) {
            ((t0) jVar).c(u0Var, str);
        }
        u0Var.f443407e.a(d0.class);
    }

    @Override // zc.p0
    public void c(String str) {
        u0 u0Var = this.f443447a;
        j jVar = u0Var.f443409g;
        if (((t0) jVar) != null) {
            ((t0) jVar).d(u0Var, str);
        }
    }

    @Override // zc.p0
    public WebResourceResponse d(WebResourceRequest webResourceRequest, Bundle bundle) {
        j jVar = this.f443447a.f443409g;
        if (((t0) jVar) != null) {
            return ((t0) jVar).a(webResourceRequest, bundle);
        }
        return null;
    }

    @Override // zc.p0
    public WebResourceResponse e(String str) {
        j jVar = this.f443447a.f443409g;
        if (((t0) jVar) != null) {
            return ((t0) jVar).b(str);
        }
        return null;
    }
}
