package zc;

import android.net.Uri;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import java.util.Iterator;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class n0 implements we.a {

    /* renamed from: a */
    public final /* synthetic */ o0 f443423a;

    public n0(o0 o0Var) {
        this.f443423a = o0Var;
    }

    public boolean a(String str) {
        Iterator it = this.f443423a.f443433p.f422836a.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            s.e.a(pair.first);
            Pattern pattern = (Pattern) pair.second;
            if (pattern != null && pattern.matcher(str).matches()) {
                throw null;
            }
        }
        return false;
    }

    public void b(String str) throws Throwable {
        o0 o0Var = this.f443423a;
        o0Var.f443434q = str;
        ((vc.n) o0Var.f443430m.f380921d).f380926a.a();
        p0 p0Var = o0Var.f443428h;
        if (p0Var != null) {
            vc.l lVar = o0Var.f443430m;
            lVar.f380918a.evaluateJavascript(p0Var.a(), null);
            o0Var.f443428h.b(str);
        }
    }

    public WebResourceResponse c(String str) {
        WebResourceResponse webResourceResponseE;
        d(str);
        o0 o0Var = this.f443423a;
        p0 p0Var = o0Var.f443428h;
        return (p0Var == null || (webResourceResponseE = p0Var.e(str)) == null) ? o0Var.f443432o.b(str) : webResourceResponseE;
    }

    public final void d(String str) {
        String path;
        o0 o0Var = this.f443423a;
        if (o0Var.f443436s) {
            return;
        }
        if ((str == null || str.length() == 0 || (path = Uri.parse(str).getPath()) == null || !path.trim().endsWith("html")) ? false : true) {
            return;
        }
        o0Var.i();
    }
}
