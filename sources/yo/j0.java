package yo;

import android.graphics.Bitmap;
import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.Buffer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f437989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ QueryImageData f437990e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Buffer f437991f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f437992g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(QueryImageData queryImageData, Buffer buffer, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f437990e = queryImageData;
        this.f437991f = buffer;
        this.f437992g = bitmap;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f437990e, this.f437991f, this.f437992g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f437989d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.ImageQuerySDKCore", Thread.currentThread().getName() + ", per Image to applyOcrReq", null);
            r0 r0Var = r0.f438043a;
            QueryImageData queryImageData = this.f437990e;
            Buffer buffer = this.f437991f;
            Bitmap bitmap = this.f437992g;
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            this.f437989d = 1;
            Object objG = kotlinx.coroutines.l.g(sd5.a.f354954f, new x(buffer, width, height, queryImageData, null), this);
            if (objG != aVar) {
                objG = f0Var;
            }
            if (objG == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
