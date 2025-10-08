package y65;

import android.graphics.Bitmap;
import j1.u2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f432572d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f432573e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Long f432574f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f432575g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u2 f432576h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(String str, Long l16, String str2, u2 u2Var, Continuation continuation) {
        super(2, continuation);
        this.f432573e = str;
        this.f432574f = l16;
        this.f432575g = str2;
        this.f432576h = u2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f432573e, this.f432574f, this.f432575g, this.f432576h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432572d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f432572d = 1;
            obj = kotlinx.coroutines.l.g(kotlinx.coroutines.p1.f293216c, new v55.k0(this.f432573e, this.f432574f, this.f432575g, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            this.f432576h.setValue(a2.e.b(bitmap));
        }
        return oh5.f0.f319900a;
    }
}
