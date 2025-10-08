package zc;

import android.content.Context;

/* loaded from: classes6.dex */
public abstract class m0 implements a {

    /* renamed from: d, reason: collision with root package name */
    public final Context f443420d;

    /* renamed from: e, reason: collision with root package name */
    public final l0 f443421e;

    public m0(Context context, Class cls) {
        ((qv2.j) this).f340484h = qv2.i.initing;
        this.f443420d = context;
        this.f443421e = new g(context, cls);
    }

    @Override // zc.a
    public Context getContext() {
        return this.f443420d;
    }

    @Override // zc.a
    public l0 getRuntime() {
        return this.f443421e;
    }
}
