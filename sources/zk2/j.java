package zk2;

import android.widget.ImageView;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f445560d;

    /* renamed from: e, reason: collision with root package name */
    public Object f445561e;

    /* renamed from: f, reason: collision with root package name */
    public Object f445562f;

    /* renamed from: g, reason: collision with root package name */
    public Object f445563g;

    /* renamed from: h, reason: collision with root package name */
    public int f445564h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f445565i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ImageView f445566m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ l f445567n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f445568o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(MMPAGView mMPAGView, ImageView imageView, l lVar, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f445565i = mMPAGView;
        this.f445566m = imageView;
        this.f445567n = lVar;
        this.f445568o = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f445565i, this.f445566m, this.f445567n, this.f445568o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f445564h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MMPAGView mMPAGView = this.f445565i;
            mMPAGView.setVisibility(0);
            ImageView imageView = this.f445566m;
            imageView.setVisibility(8);
            l lVar = this.f445567n;
            this.f445560d = lVar;
            kotlin.jvm.internal.h0 h0Var = this.f445568o;
            this.f445561e = h0Var;
            this.f445562f = mMPAGView;
            this.f445563g = imageView;
            this.f445564h = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            us4.n nVar = new us4.n(rVar);
            String str = lVar.f445635m;
            String str2 = "play animate before " + ((String) h0Var.f292782d);
            int i17 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.j(str, str2, null);
            mMPAGView.a(new i(lVar, h0Var, nVar, imageView));
            mMPAGView.g();
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
