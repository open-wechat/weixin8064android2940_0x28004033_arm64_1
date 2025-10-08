package yf3;

import com.tencent.mm.repairer.config.profile.RepairerConfigSayHiPictureUploadUseC2C;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import uh5.a;
import wq4.dp3;
import wq4.q30;

/* loaded from: classes.dex */
public final class ic extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f435645d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f435646e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f435647f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic(String str, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f435646e = str;
        this.f435647f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ic(this.f435646e, this.f435647f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ic) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        dp3 dp3Var;
        a aVar = a.f373049d;
        int i16 = this.f435645d;
        fe feVar = fe.f435552a;
        String str = this.f435646e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = qy1.d.g().c(new RepairerConfigSayHiPictureUploadUseC2C()) == 1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", "startUpload localPathExist:" + com.tencent.mm.vfs.w6.k(str) + " isUseC2C:" + z16, null);
            this.f435645d = 1;
            obj = feVar.f(str, z16, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        q30 q30Var = (q30) obj;
        StringBuilder sb6 = new StringBuilder("startUpload result imgInfo:");
        sb6.append(q30Var != null ? q30Var.toJSON() : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", sb6.toString(), null);
        if (q30Var != null) {
            String strD = feVar.d(q30Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", "checkUploadPicture() copy file success oldPath:" + str + " newPath:" + strD + " ret:" + com.tencent.mm.vfs.w6.d(str, strD, false), null);
            dp3Var = new dp3();
            LinkedList linkedList = dp3Var.f397477e;
            linkedList.add(q30Var);
            dp3Var.f397476d = linkedList.size();
        } else {
            dp3Var = null;
        }
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        hc hcVar = new hc(this.f435647f, dp3Var, null);
        this.f435645d = 2;
        if (kotlinx.coroutines.l.g(f3Var, hcVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
