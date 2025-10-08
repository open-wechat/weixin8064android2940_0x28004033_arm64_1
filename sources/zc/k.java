package zc;

import android.content.Context;
import android.os.Bundle;

/* loaded from: classes6.dex */
public abstract class k {

    /* renamed from: d, reason: collision with root package name */
    public final Context f443406d;

    /* renamed from: e, reason: collision with root package name */
    public final f0 f443407e = new f0();

    /* renamed from: f, reason: collision with root package name */
    public final x f443408f;

    /* renamed from: g, reason: collision with root package name */
    public j f443409g;

    public k(x xVar) {
        this.f443406d = ((u) xVar).f443449a.f443457b;
        this.f443408f = xVar;
    }

    public abstract void a();

    public abstract void b(String str, Bundle bundle);

    public abstract boolean c();

    public void d() {
    }

    public void e() {
        d();
        this.f443407e.a(a0.class);
    }

    public void f() {
    }

    public void g() {
    }

    public Context getContext() {
        return this.f443406d;
    }

    public void h() {
        g();
        this.f443407e.a(c0.class);
    }
}
