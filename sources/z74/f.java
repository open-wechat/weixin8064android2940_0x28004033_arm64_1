package z74;

import urgen.ur_0025.UR_9CE7;

/* loaded from: classes9.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f442449d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f442450e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f442451f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(j jVar, int i16, byte[] bArr) {
        super(0);
        this.f442449d = jVar;
        this.f442450e = i16;
        this.f442451f = bArr;
    }

    @Override // di5.a
    public Object invoke() {
        b94.g gVar = this.f442449d.f442487i;
        if (gVar != null) {
            byte[] context = this.f442451f;
            kotlin.jvm.internal.o.g(context, "context");
            UR_9CE7.UR_7756(((b94.h) gVar).getCppPointer(), this.f442450e, context);
        }
        return oh5.f0.f319900a;
    }
}
