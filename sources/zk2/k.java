package zk2;

import android.content.res.AssetManager;
import android.widget.ImageView;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.libpag.PAGFile;
import x52.nl;

/* loaded from: classes3.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f445598d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f445599e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f445600f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f445601g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f445602h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f445603i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f445604m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ImageView f445605n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f445606o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Object obj, l lVar, kotlin.jvm.internal.c0 c0Var, MMPAGView mMPAGView, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2, ImageView imageView, kotlin.jvm.internal.h0 h0Var3, Continuation continuation) {
        super(2, continuation);
        this.f445599e = obj;
        this.f445600f = lVar;
        this.f445601g = c0Var;
        this.f445602h = mMPAGView;
        this.f445603i = h0Var;
        this.f445604m = h0Var2;
        this.f445605n = imageView;
        this.f445606o = h0Var3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f445599e, this.f445600f, this.f445601g, this.f445602h, this.f445603i, this.f445604m, this.f445605n, this.f445606o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f445598d;
        MMPAGView mMPAGView = this.f445602h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            h hVar = new h(mMPAGView, null);
            this.f445598d = 1;
            if (kotlinx.coroutines.l.g(f3Var, hVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Object obj2 = this.f445599e;
        kotlin.jvm.internal.c0 c0Var = this.f445601g;
        l lVar = this.f445600f;
        if (obj2 == null) {
            String str = lVar.f445632g;
            if (str == null || str.length() == 0) {
                if (lVar.k().length() == 0) {
                    String str2 = lVar.f445635m;
                    int i17 = uk.b.f373543a;
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "play animate with pag name: pagName.isEmpty() = True", null);
                    return null;
                }
                c0Var.f292771d = nl.f420402a.a(s65.x5.f352679f);
                String str3 = lVar.f445635m;
                String str4 = "play animate with pag name: useRfx = " + c0Var.f292771d;
                int i18 = uk.b.f373543a;
                com.tencent.mm.sdk.platformtools.m2.j(str3, str4, null);
                s65.k2 k2Var = s65.k2.f352543a;
                s65.i2[] i2VarArr = s65.i2.f352507d;
                mMPAGView.o(c0Var.f292771d);
                AssetManager assets = lVar.f445629d.getContext().getAssets();
                kotlin.jvm.internal.o.f(assets, "getAssets(...)");
                mMPAGView.k(assets, lVar.k());
            } else {
                c0Var.f292771d = nl.f420402a.a(s65.x5.f352679f);
                String str5 = lVar.f445635m;
                String str6 = "play animate with new default: useRfx = " + c0Var.f292771d;
                int i19 = uk.b.f373543a;
                com.tencent.mm.sdk.platformtools.m2.j(str5, str6, null);
                s65.k2 k2Var2 = s65.k2.f352543a;
                s65.i2[] i2VarArr2 = s65.i2.f352507d;
                mMPAGView.o(c0Var.f292771d);
                mMPAGView.setComposition(lVar.f445632g);
            }
        } else {
            String str7 = lVar.f445635m;
            String str8 = "play animate with fenwei " + c0Var.f292771d;
            int i26 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.j(str7, str8, null);
            if (c0Var.f292771d) {
                mMPAGView.setComposition((RfxPagFile) this.f445603i.f292782d);
            } else {
                mMPAGView.setComposition((PAGFile) this.f445604m.f292782d);
            }
        }
        mMPAGView.d();
        mMPAGView.setRepeatCount(1);
        mMPAGView.setProgress(0.0d);
        kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
        j jVar = new j(this.f445602h, this.f445605n, this.f445600f, this.f445606o, null);
        this.f445598d = 2;
        obj = kotlinx.coroutines.l.g(f3Var2, jVar, this);
        return obj == aVar ? aVar : obj;
    }
}
