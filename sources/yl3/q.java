package yl3;

import java.util.List;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes3.dex */
public final class q implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f437694d;

    public q(List list) {
        this.f437694d = list;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        vl3.g gVar = (vl3.g) obj;
        if (gVar != null) {
            this.f437694d.add(gVar);
        }
        return f0.f319900a;
    }
}
