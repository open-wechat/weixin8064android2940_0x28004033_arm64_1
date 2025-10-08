package zl1;

import com.tencent.mm.ipcinvoker.wx_extension.v;
import com.tencent.mm.modelbase.o;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.q;
import wq4.yf5;

/* loaded from: classes8.dex */
public final class a implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f446006a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f446007b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c65.c f446008c;

    public a(c cVar, q qVar, c65.c cVar2) {
        this.f446006a = cVar;
        this.f446007b = qVar;
        this.f446008c = cVar2;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, o oVar) {
        c cVar = this.f446006a;
        cVar.d("runCgi onTerminate, errType:" + i16 + ", errCode:" + i17 + ", errMsg:" + str);
        q qVar = this.f446007b;
        if (i17 == 0 && i16 == 0) {
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type RESPONSE of com.tencent.mm.plugin.car_license_plate.cgi.CarLicensePlateCgiBase.send$lambda$2");
            qVar.resumeWith(Result.m311constructorimpl((yf5) fVar));
        } else {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new f(i16, i17, str, cVar))));
        }
        this.f446008c.dead();
    }
}
