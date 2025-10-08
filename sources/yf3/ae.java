package yf3;

import android.content.Context;
import android.graphics.Bitmap;
import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import uh5.a;
import wq4.q30;

/* loaded from: classes.dex */
public final class ae extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f435379d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f435380e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q30 f435381f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f435382g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.p f435383h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae(String str, q30 q30Var, Context context, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f435380e = str;
        this.f435381f = q30Var;
        this.f435382g = context;
        this.f435383h = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ae(this.f435380e, this.f435381f, this.f435382g, this.f435383h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ae) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        a aVar = a.f373049d;
        int i16 = this.f435379d;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            fe feVar = fe.f435552a;
            this.f435379d = 1;
            obj = feVar.c(this.f435380e, this.f435381f, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2 && i16 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = (String) obj;
        if (str != null && !wk5.n0.K(str)) {
            z16 = false;
        }
        di5.p pVar = this.f435383h;
        if (z16) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            zd zdVar = new zd(pVar, null);
            this.f435379d = 3;
            if (kotlinx.coroutines.l.g(f3Var, zdVar, this) == aVar) {
                return aVar;
            }
        } else {
            Bitmap bitmapA = com.tencent.mm.sdk.platformtools.j.a(str, is4.a.g(this.f435382g));
            kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
            yd ydVar = new yd(pVar, str, bitmapA, null);
            this.f435379d = 2;
            if (kotlinx.coroutines.l.g(f3Var2, ydVar, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
