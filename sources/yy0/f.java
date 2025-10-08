package yy0;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class f {

    /* renamed from: a */
    public r f440402a;

    /* renamed from: b */
    public s f440403b;

    /* renamed from: c */
    public t f440404c;

    /* renamed from: d */
    public o f440405d;

    /* renamed from: e */
    public p f440406e;

    /* renamed from: f */
    public l f440407f;

    public void a() {
        b(this.f440402a);
        b(this.f440403b);
        b(this.f440404c);
        b(this.f440405d);
        b(this.f440406e);
        b(this.f440407f);
    }

    public final void b(g gVar) {
        if (gVar != null) {
            Iterator it = ((HashSet) gVar.f440413d).iterator();
            while (it.hasNext()) {
                rg0.j1.d().s(((Integer) it.next()).intValue(), gVar);
            }
            gVar.f440414e = null;
        }
    }

    public boolean c(Activity activity, r1 r1Var) {
        int i16 = r1Var.f440480a;
        if (i16 != 0 && r1Var.f440481b != 0) {
            switch (i16) {
                case 1:
                    if (this.f440402a == null) {
                        this.f440402a = new r(activity);
                    }
                    this.f440402a.f(r1Var);
                    return true;
                case 2:
                    if (this.f440403b == null) {
                        this.f440403b = new s(activity);
                    }
                    this.f440403b.f(r1Var);
                    return true;
                case 3:
                    if (this.f440404c == null) {
                        this.f440404c = new t(activity);
                    }
                    this.f440404c.f(r1Var);
                    return true;
                case 4:
                    if (this.f440405d == null) {
                        this.f440405d = new o(activity);
                    }
                    this.f440405d.f(r1Var);
                    return true;
                case 5:
                    if (this.f440406e == null) {
                        this.f440406e = new p(activity);
                    }
                    this.f440406e.f(r1Var);
                    return true;
                case 6:
                    if (this.f440407f == null) {
                        this.f440407f = new l(activity);
                    }
                    this.f440407f.f(r1Var);
                    return true;
                default:
                    m2.e("MicroMsg.BaseErrorHelper", "Unkown error type", null);
                    break;
            }
        }
        return false;
    }
}
