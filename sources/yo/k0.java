package yo;

import android.graphics.Bitmap;
import com.tencent.mm.api.QueryImageData;
import java.nio.Buffer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes4.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f437995d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ QueryImageData f437996e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Buffer f437997f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f437998g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(QueryImageData queryImageData, Buffer buffer, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f437996e = queryImageData;
        this.f437997f = buffer;
        this.f437998g = bitmap;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k0 k0Var = new k0(this.f437996e, this.f437997f, this.f437998g, continuation);
        k0Var.f437995d = obj;
        return k0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k0 k0Var = (k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f437995d;
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new h0(null), 2, null);
        QueryImageData queryImageData = this.f437996e;
        Buffer buffer = this.f437997f;
        Bitmap bitmap = this.f437998g;
        kotlinx.coroutines.l.d(x0Var, null, null, new i0(queryImageData, buffer, bitmap, null), 3, null);
        kotlinx.coroutines.l.d(x0Var, null, null, new j0(queryImageData, buffer, bitmap, null), 3, null);
        return oh5.f0.f319900a;
    }
}
