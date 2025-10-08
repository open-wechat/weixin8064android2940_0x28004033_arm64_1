package yo;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.v7;
import com.tencent.tavkit.component.TAVPlayer;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f437931d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f437932e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f437933f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ double f437934g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ double f437935h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ double f437936i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f437937m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(String str, String str2, double d16, double d17, double d18, double d19, long j16, Continuation continuation) {
        super(2, continuation);
        this.f437931d = str;
        this.f437932e = str2;
        this.f437933f = d16;
        this.f437934g = d17;
        this.f437935h = d18;
        this.f437936i = d19;
        this.f437937m = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f437931d, this.f437932e, this.f437933f, this.f437934g, this.f437935h, this.f437936i, this.f437937m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Bitmap bitmapA;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("dealClusterCropCenterImage >> cropImagePath: ");
        String str = this.f437931d;
        sb6.append(str);
        sb6.append(", imagePath: ");
        String imagePath = this.f437932e;
        sb6.append(imagePath);
        m2.j("MicroMsg.ImageQuerySDKCore", sb6.toString(), null);
        Bitmap bitmapI = com.tencent.mm.sdk.platformtools.x.I(imagePath, TAVPlayer.VIDEO_PLAYER_HEIGHT, TAVPlayer.VIDEO_PLAYER_HEIGHT, true, null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (bitmapI == null || (bitmapA = com.tencent.mm.sdk.platformtools.x.A(bitmapI, fi5.d.a(this.f437933f), fi5.d.a(this.f437934g), fi5.d.a(this.f437935h), fi5.d.a(this.f437936i), true)) == null) {
            return f0Var;
        }
        try {
            com.tencent.mm.sdk.platformtools.x.z0(bitmapA, 100, Bitmap.CompressFormat.PNG, str, true);
            v7 v7Var = v7.f183842a;
            String str2 = o.f438024b;
            String strValueOf = String.valueOf(this.f437937m);
            kotlin.jvm.internal.o.f(imagePath, "$imagePath");
            v7Var.i(str2, strValueOf, str, imagePath);
        } catch (IOException unused) {
            m2.e("MicroMsg.ImageQuerySDKCore", "saveBitmapToImage error >> cropImagePath: " + str, null);
        }
        return f0Var;
    }
}
