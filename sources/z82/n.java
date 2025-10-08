package z82;

import java.util.List;
import oh5.f0;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f442825d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(di5.l lVar) {
        super(1);
        this.f442825d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List list = (List) obj;
        di5.l lVar = this.f442825d;
        if (lVar != null) {
            lVar.invoke(list);
        }
        return f0.f319900a;
    }
}
