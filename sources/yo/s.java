package yo;

import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f438060d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ QueryImageData f438061e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f438062f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(QueryImageData queryImageData, StringBuilder sb6, Continuation continuation) {
        super(2, continuation);
        this.f438061e = queryImageData;
        this.f438062f = sb6;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f438061e, this.f438062f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f438060d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = r0.f438051i;
            QueryImageData queryImageData = this.f438061e;
            arrayList.add(queryImageData);
            HashMap map = r0.f438048f;
            String str = queryImageData.f50558g;
            kotlin.jvm.internal.o.f(str, "getScanImagePath(...)");
            queryImageData.f50559h = this.f438062f.toString();
            queryImageData.f50560i = "#";
            map.put(str, queryImageData);
            if (arrayList.size() >= 2 && !r0.f438050h) {
                r0.f438050h = true;
                m2.j("MicroMsg.ImageQuerySDKCore", Thread.currentThread().getName() + ", cluster start", null);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(arrayList);
                arrayList.clear();
                long jCurrentTimeMillis = System.currentTimeMillis();
                m2.j("MicroMsg.ImageQueryConsumeTimeReporter", "setClusterPerStartTimeStamp >> timeStamp: " + jCurrentTimeMillis, null);
                fs4.i.f233214i = jCurrentTimeMillis;
                r0 r0Var = r0.f438043a;
                this.f438060d = 1;
                Object objG = kotlinx.coroutines.l.g(sd5.a.f354954f, new r(arrayList2, null), this);
                if (objG != aVar) {
                    objG = f0Var;
                }
                if (objG == aVar) {
                    return aVar;
                }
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
