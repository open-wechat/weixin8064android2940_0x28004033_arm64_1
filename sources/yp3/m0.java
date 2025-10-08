package yp3;

import rg0.j1;

/* loaded from: classes.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final m0 f438376d = new m0();

    public m0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String strK = j1.b().k();
        kotlin.jvm.internal.o.f(strK, "getUserName(...)");
        byte[] bytes = strK.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        return rj.k.g(bytes);
    }
}
