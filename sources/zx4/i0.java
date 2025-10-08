package zx4;

import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;

/* loaded from: classes13.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f448074d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecogQBarOfImageFileResultEvent f448075e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(u uVar, RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent) {
        super(0);
        this.f448074d = uVar;
        this.f448075e = recogQBarOfImageFileResultEvent;
    }

    @Override // di5.a
    public Object invoke() {
        u uVar = this.f448074d;
        if (uVar != null) {
            uVar.a(this.f448075e);
        }
        return oh5.f0.f319900a;
    }
}
