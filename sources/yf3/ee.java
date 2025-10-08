package yf3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import uh5.a;
import wq4.q30;

/* loaded from: classes.dex */
public final class ee extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f435523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q30 f435524e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee(q30 q30Var, Continuation continuation) {
        super(2, continuation);
        this.f435524e = q30Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ee(this.f435524e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ee) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f373049d;
        int i16 = this.f435523d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            fe feVar = fe.f435552a;
            String strA = tf1.a.a();
            this.f435523d = 1;
            obj = feVar.c(strA, this.f435524e, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUploader", "trySaveCommonSayHiPicture() called getImgFile finish USERINFO_COMMON_SAY_HI_STRING_SYNC set imgFilePath:" + ((String) obj), null);
        return oh5.f0.f319900a;
    }
}
