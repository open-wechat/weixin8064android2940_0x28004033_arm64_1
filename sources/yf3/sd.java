package yf3;

import android.graphics.Bitmap;
import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import uh5.a;

/* loaded from: classes.dex */
public final class sd extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f435944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f435945e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ud f435946f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd(String str, ud udVar, Continuation continuation) {
        super(2, continuation);
        this.f435945e = str;
        this.f435946f = udVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new sd(this.f435945e, this.f435946f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((sd) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        a aVar = a.f373049d;
        int i16 = this.f435944d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.f435945e;
            com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = com.tencent.mm.vfs.e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", "showWithLocalPath() err file not exist", null);
                return f0Var;
            }
            ud udVar = this.f435946f;
            Bitmap bitmapA = com.tencent.mm.sdk.platformtools.j.a(str, is4.a.g(udVar.getActivity()));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", "showWithLocalPath() decode bitmap = " + bitmapA, null);
            if (bitmapA == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", "showWithLocalPath() decode bitmap is null", null);
                return f0Var;
            }
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            rd rdVar = new rd(udVar, bitmapA, str, null);
            this.f435944d = 1;
            if (kotlinx.coroutines.l.g(f3Var, rdVar, this) == aVar) {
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
