package zl3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import yq4.u;

/* loaded from: classes2.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f446190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f446191e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f446192f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(long j16, q qVar, Continuation continuation) {
        super(2, continuation);
        this.f446191e = j16;
        this.f446192f = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f446191e, this.f446192f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f446190d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                bm3.g gVar = new bm3.g(this.f446191e);
                this.f446190d = 1;
                obj = ch0.h.a(gVar, 0L, null, this, 3, null);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            u uVar = (u) obj;
            AppCompatActivity activity = this.f446192f.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            b bVar = (b) z.f207384a.a(activity).a(b.class);
            LinkedList Infos = uVar.f438815e;
            kotlin.jvm.internal.o.f(Infos, "Infos");
            boolean z16 = uVar.f438814d;
            bVar.getClass();
            bVar.f446163e = z16;
            kotlinx.coroutines.l.d(bVar.getMainScope(), null, null, new a(z16, Infos, bVar, null), 3, null);
        } catch (Exception e16) {
            m2.e("MicroMsg.RingtoneHistoryManager", "getHistoryRingBack failed: " + e16.getMessage(), null);
        }
        return f0.f319900a;
    }
}
