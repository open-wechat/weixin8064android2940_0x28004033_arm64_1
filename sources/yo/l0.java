package yo;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f438001d;

    public l0(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new l0((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f438001d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(Thread.currentThread().getName());
            sb6.append(", if need do last cluster, ");
            ArrayList arrayList = r0.f438051i;
            sb6.append(arrayList.size());
            m2.j("MicroMsg.ImageQuerySDKCore", sb6.toString(), null);
            if (arrayList.size() <= 0 || r0.f438050h) {
                c cVar = c.f437948g;
                r0.f438056n = cVar;
                n nVar = o.f438025c;
                if (nVar != null) {
                    m2.j("MicroMsg.ImageDataManager", "postFinishType", null);
                    nVar.f438015g.postValue(cVar);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                m2.j("MicroMsg.ImageQuerySDKCore", "all image identify is finish >> timeStamp: " + jCurrentTimeMillis, null);
                fs4.l.f233240a.a(4, r0.f438057o, jCurrentTimeMillis);
                fs4.i.f233206a.a(4);
            } else {
                m2.j("MicroMsg.ImageQuerySDKCore", "need to do last cluster", null);
                r0.f438050h = true;
                r0.f438056n = c.f437947f;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(arrayList);
                arrayList.clear();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                m2.j("MicroMsg.ImageQueryConsumeTimeReporter", "setClusterPerStartTimeStamp >> timeStamp: " + jCurrentTimeMillis2, null);
                fs4.i.f233214i = jCurrentTimeMillis2;
                r0 r0Var = r0.f438043a;
                this.f438001d = 1;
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
