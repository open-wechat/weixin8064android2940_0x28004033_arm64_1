package zz1;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes6.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug0.o f448417d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(ug0.o oVar) {
        super(0);
        this.f448417d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new LifecycleScope("FavSyncService", this.f448417d, 0, 4, null);
    }
}
