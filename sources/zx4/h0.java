package zx4;

import com.tencent.mm.autogen.events.RecogQBarOfImageFileFailedEvent;

/* loaded from: classes13.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f448072d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecogQBarOfImageFileFailedEvent f448073e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(u uVar, RecogQBarOfImageFileFailedEvent recogQBarOfImageFileFailedEvent) {
        super(0);
        this.f448072d = uVar;
        this.f448073e = recogQBarOfImageFileFailedEvent;
    }

    @Override // di5.a
    public Object invoke() {
        u uVar = this.f448072d;
        if (uVar != null) {
            uVar.b(this.f448073e);
        }
        return oh5.f0.f319900a;
    }
}
