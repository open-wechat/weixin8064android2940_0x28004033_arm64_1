package zd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.hh1;
import wq4.l00;

/* loaded from: classes3.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f443862d;

    /* renamed from: e */
    public final /* synthetic */ hh1 f443863e;

    /* renamed from: f */
    public final /* synthetic */ l0 f443864f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(hh1 hh1Var, l0 l0Var, Continuation continuation) {
        super(2, continuation);
        this.f443863e = hh1Var;
        this.f443864f = l0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f443863e, this.f443864f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f443862d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l00 l00Var = (l00) this.f443863e.getCustom(4);
            String strA3 = this.f443864f.A3(l00Var);
            if ((strA3 == null || strA3.length() == 0) || l00Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("LiveCheerAnimationSlice", "checkPreload return, getPagPath error : " + strA3 + " resource: " + l00Var, null);
                return f0Var;
            }
            String strE = rj.k.e(strA3);
            if (com.tencent.mm.vfs.w6.k(strA3)) {
                if (kotlin.jvm.internal.o.b(l00Var.getString(1), strE)) {
                    com.tencent.mm.sdk.platformtools.m2.e("LiveCheerAnimationSlice", "checkPreload return, file exists : " + strA3 + " tempMd5: " + strE, null);
                    return f0Var;
                }
                com.tencent.mm.sdk.platformtools.m2.e("LiveCheerAnimationSlice", "checkPreload file not valid, tempMd5: " + strE, null);
                com.tencent.mm.vfs.w6.h(strA3);
            }
            k92.l lVar = k92.l.f287819a;
            String string = l00Var.getString(0);
            if (string == null) {
                string = "";
            }
            this.f443862d = 1;
            obj = lVar.a(string, strA3, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j("LiveCheerAnimationSlice", "checkPreload result: " + ((k92.i) obj), null);
        return f0Var;
    }
}
