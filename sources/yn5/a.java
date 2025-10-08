package yn5;

import java.util.Arrays;
import rn5.r;
import sn5.e;
import sn5.f;
import sn5.h;
import sn5.i;
import sn5.j;
import sn5.n;
import zn5.m;

/* loaded from: classes14.dex */
public class a extends r {

    /* renamed from: h, reason: collision with root package name */
    public final r f437921h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f437922i;

    public a(r rVar) {
        super(rVar, true);
        this.f437921h = rVar;
    }

    @Override // rn5.m
    public void a(Object obj) {
        try {
            if (this.f437922i) {
                return;
            }
            this.f437921h.a(obj);
        } catch (Throwable th6) {
            f.c(th6, this);
        }
    }

    @Override // rn5.m
    public void d() {
        n nVar;
        if (this.f437922i) {
            return;
        }
        this.f437922i = true;
        try {
            this.f437921h.d();
            try {
                c();
            } finally {
            }
        } catch (Throwable th6) {
            try {
                f.b(th6);
                m.a(th6);
                throw new h(th6.getMessage(), th6);
            } catch (Throwable th7) {
                try {
                    c();
                    throw th7;
                } finally {
                }
            }
        }
    }

    @Override // rn5.m
    public void onError(Throwable th6) {
        f.b(th6);
        if (this.f437922i) {
            return;
        }
        this.f437922i = true;
        m.a(th6);
        try {
            this.f437921h.onError(th6);
            try {
                c();
            } catch (Throwable th7) {
                m.a(th7);
                throw new i(th7);
            }
        } catch (j e16) {
            try {
                c();
                throw e16;
            } catch (Throwable th8) {
                m.a(th8);
                throw new j("Observer.onError not implemented and error while unsubscribing.", new e(Arrays.asList(th6, th8)));
            }
        } catch (Throwable th9) {
            m.a(th9);
            try {
                c();
                throw new i("Error occurred when trying to propagate error to Observer.onError", new e(Arrays.asList(th6, th9)));
            } catch (Throwable th10) {
                m.a(th10);
                throw new i("Error occurred when trying to propagate error to Observer.onError and during unsubscription.", new e(Arrays.asList(th6, th9, th10)));
            }
        }
    }
}
