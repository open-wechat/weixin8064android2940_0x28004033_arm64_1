package zx4;

import com.tencent.mm.autogen.events.RecogQBarOfImageFileFailedEvent;

/* loaded from: classes13.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f448036d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f448037e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(u uVar, a0 a0Var) {
        super(0);
        this.f448036d = uVar;
        this.f448037e = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        u uVar = this.f448036d;
        if (uVar != null) {
            RecogQBarOfImageFileFailedEvent recogQBarOfImageFileFailedEvent = this.f448037e.f448029b;
            kotlin.jvm.internal.o.d(recogQBarOfImageFileFailedEvent);
            uVar.b(recogQBarOfImageFileFailedEvent);
        }
        return oh5.f0.f319900a;
    }
}
