package y92;

import android.content.res.Resources;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.gq1;

/* loaded from: classes3.dex */
public final class m2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f433116d;

    /* renamed from: e */
    public final /* synthetic */ k72.r0 f433117e;

    /* renamed from: f */
    public final /* synthetic */ p2 f433118f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(k72.r0 r0Var, p2 p2Var, Continuation continuation) {
        super(2, continuation);
        this.f433117e = r0Var;
        this.f433118f = p2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m2(this.f433117e, this.f433118f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f433116d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f433116d = 1;
            obj = this.f433117e.O3(13, null, true, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVoiceRoomModePanel", "clearSong res: " + ((gq1) obj), null);
        this.f433118f.w();
        return oh5.f0.f319900a;
    }
}
