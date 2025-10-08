package zx4;

import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;

/* loaded from: classes13.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f448034d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f448035e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(u uVar, a0 a0Var) {
        super(0);
        this.f448034d = uVar;
        this.f448035e = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        u uVar = this.f448034d;
        if (uVar != null) {
            RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = this.f448035e.f448028a;
            kotlin.jvm.internal.o.d(recogQBarOfImageFileResultEvent);
            uVar.a(recogQBarOfImageFileResultEvent);
        }
        return oh5.f0.f319900a;
    }
}
