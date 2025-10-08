package za5;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.k;
import oh5.f0;

/* loaded from: classes10.dex */
public final class a implements k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f443197d;

    public a(f fVar) {
        this.f443197d = fVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public final Object emit(Object obj, Continuation continuation) {
        this.f443197d.f443218b.invalidate();
        return f0.f319900a;
    }
}
