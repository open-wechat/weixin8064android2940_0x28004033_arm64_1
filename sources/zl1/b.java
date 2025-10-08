package zl1;

import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c65.c f446009d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c65.c cVar) {
        super(1);
        this.f446009d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f446009d.dead();
        return f0.f319900a;
    }
}
