package zk2;

import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopCountDownAnimView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.cx1;

/* loaded from: classes3.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f445499d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveShopCountDownAnimView f445500e;

    /* renamed from: f */
    public final /* synthetic */ long f445501f;

    /* renamed from: g */
    public final /* synthetic */ cx1 f445502g;

    /* renamed from: h */
    public final /* synthetic */ String f445503h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(FinderLiveShopCountDownAnimView finderLiveShopCountDownAnimView, long j16, cx1 cx1Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f445500e = finderLiveShopCountDownAnimView;
        this.f445501f = j16;
        this.f445502g = cx1Var;
        this.f445503h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f445500e, this.f445501f, this.f445502g, this.f445503h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f445499d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            FinderLiveShopCountDownAnimView finderLiveShopCountDownAnimView = this.f445500e;
            long j16 = this.f445501f;
            cx1 cx1Var = this.f445502g;
            String str = this.f445503h;
            this.f445499d = 1;
            if (FinderLiveShopCountDownAnimView.a(finderLiveShopCountDownAnimView, j16, cx1Var, str, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
