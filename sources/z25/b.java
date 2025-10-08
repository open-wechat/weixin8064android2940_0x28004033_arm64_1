package z25;

import hl.i1;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c f441296d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(0);
        this.f441296d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new i1(this.f441296d.getRootView());
    }
}
