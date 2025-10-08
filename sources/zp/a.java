package zp;

import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes10.dex */
public final class a extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ b f446524d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(1);
        this.f446524d = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        b bVar = this.f446524d;
        String str = bVar.f446525p;
        bVar.f(zBooleanValue);
        return f0.f319900a;
    }
}
