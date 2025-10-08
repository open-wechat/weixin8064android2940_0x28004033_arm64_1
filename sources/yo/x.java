package yo;

import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.Buffer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;

/* loaded from: classes4.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f438095d;

    /* renamed from: e */
    public final /* synthetic */ Buffer f438096e;

    /* renamed from: f */
    public final /* synthetic */ int f438097f;

    /* renamed from: g */
    public final /* synthetic */ int f438098g;

    /* renamed from: h */
    public final /* synthetic */ QueryImageData f438099h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Buffer buffer, int i16, int i17, QueryImageData queryImageData, Continuation continuation) {
        super(2, continuation);
        this.f438096e = buffer;
        this.f438097f = i16;
        this.f438098g = i17;
        this.f438099h = queryImageData;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f438096e, this.f438097f, this.f438098g, this.f438099h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String strA;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f438095d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.ImageQuerySDKCore", Thread.currentThread().getName() + ", ocr start", null);
            al4.e eVar = r0.f438045c;
            if (eVar != null) {
                strA = eVar.a(this.f438096e, this.f438097f, this.f438098g);
            } else {
                strA = null;
            }
            Thread.currentThread().getName();
            m2.j("MicroMsg.ImageQuerySDKCore", "ocr result is return", null);
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            w wVar = new w(this.f438099h, strA, null);
            this.f438095d = 1;
            if (kotlinx.coroutines.l.g(f3Var, wVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
