package zt4;

import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes5.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f447414d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar) {
        super(1);
        this.f447414d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c it = (c) obj;
        o.g(it, "it");
        return Boolean.valueOf(o.b(it.f447409c, this.f447414d.f447409c));
    }
}
