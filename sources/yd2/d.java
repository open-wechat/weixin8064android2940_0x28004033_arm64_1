package yd2;

import wq4.xl;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xl f434891d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(xl xlVar) {
        super(1);
        this.f434891d = xlVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xl xlVar = (xl) obj;
        xl xlVar2 = this.f434891d;
        return Boolean.valueOf((xlVar != null && (xlVar.f414438d > xlVar2.f414438d ? 1 : (xlVar.f414438d == xlVar2.f414438d ? 0 : -1)) == 0) && kotlin.jvm.internal.o.b(xlVar.f414440f, xlVar2.f414440f));
    }
}
