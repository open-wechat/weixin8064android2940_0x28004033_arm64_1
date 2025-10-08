package yo;

import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.xeffect.WeChatCls;
import java.nio.Buffer;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;

/* loaded from: classes4.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f438073d;

    /* renamed from: e */
    public final /* synthetic */ Buffer f438074e;

    /* renamed from: f */
    public final /* synthetic */ int f438075f;

    /* renamed from: g */
    public final /* synthetic */ int f438076g;

    /* renamed from: h */
    public final /* synthetic */ QueryImageData f438077h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Buffer buffer, int i16, int i17, QueryImageData queryImageData, Continuation continuation) {
        super(2, continuation);
        this.f438074e = buffer;
        this.f438075f = i16;
        this.f438076g = i17;
        this.f438077h = queryImageData;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f438074e, this.f438075f, this.f438076g, this.f438077h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ArrayList<String> arrayListNApply;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f438073d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.ImageQuerySDKCore", Thread.currentThread().getName() + ", label start", null);
            al4.e eVar = r0.f438045c;
            if (eVar != null) {
                Buffer dataBuffer = this.f438074e;
                kotlin.jvm.internal.o.g(dataBuffer, "dataBuffer");
                long j16 = eVar.f4159a;
                if (j16 == 0) {
                    m2.e("MicroMsg.WeChatClsManager", "applyReq >> weChatClsHandle no init", null);
                    arrayListNApply = new ArrayList<>();
                } else {
                    arrayListNApply = WeChatCls.nApply(j16, dataBuffer, this.f438075f, this.f438076g);
                }
            } else {
                arrayListNApply = null;
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(Thread.currentThread().getName());
            sb6.append(", applyLabel result: ");
            sb6.append(arrayListNApply != null ? new Integer(arrayListNApply.size()) : null);
            m2.j("MicroMsg.ImageQuerySDKCore", sb6.toString(), null);
            StringBuilder sb7 = new StringBuilder();
            sb7.append("#");
            QueryImageData queryImageData = this.f438077h;
            boolean z16 = false;
            if (arrayListNApply != null) {
                for (String str : arrayListNApply) {
                    String str2 = (String) ph5.n0.g0(wk5.n0.b0(str, new String[]{"#"}, false, 0, 6, null));
                    m2.j("MicroMsg.ImageQuerySDKCore", str + "||" + queryImageData.f50558g + "||" + str2, null);
                    sb7.append(str2);
                    sb7.append("#");
                    if (r0.f438044b.contains(str2)) {
                        z16 = true;
                    }
                }
            }
            m2.j("MicroMsg.ImageQuerySDKCore", sb7.toString(), null);
            if (z16) {
                kotlinx.coroutines.o0 o0Var = p1.f293214a;
                f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
                s sVar = new s(queryImageData, sb7, null);
                this.f438073d = 1;
                if (kotlinx.coroutines.l.g(f3Var, sVar, this) == aVar) {
                    return aVar;
                }
            } else {
                kotlinx.coroutines.o0 o0Var2 = p1.f293214a;
                f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
                t tVar = new t(queryImageData, sb7, null);
                this.f438073d = 2;
                if (kotlinx.coroutines.l.g(f3Var2, tVar, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1 && i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
