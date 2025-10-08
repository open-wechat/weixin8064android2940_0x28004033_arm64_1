package zp;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import yp.r;

/* loaded from: classes10.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f446528d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f446529e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, boolean z16) {
        super(0);
        this.f446528d = fVar;
        this.f446529e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        List list = this.f446528d.f446536o;
        o.f(list, "access$getRequests$p(...)");
        f fVar = this.f446528d;
        synchronized (list) {
            linkedList.addAll(fVar.f446536o);
            fVar.f446536o.clear();
        }
        boolean z16 = this.f446529e;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((r) it.next()).c(z16);
        }
        return f0.f319900a;
    }
}
