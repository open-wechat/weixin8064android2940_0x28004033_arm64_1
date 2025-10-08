package z15;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.R;
import com.tencent.mm.graphics.MMBitmapFactory$Options;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.t2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.tavkit.component.TAVPlayer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ e f441095d;

    /* renamed from: e */
    public final /* synthetic */ q43.f f441096e;

    /* renamed from: f */
    public final /* synthetic */ q43.i f441097f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, q43.f fVar, q43.i iVar, Continuation continuation) {
        super(2, continuation);
        this.f441095d = eVar;
        this.f441096e = fVar;
        this.f441097f = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f441095d, this.f441096e, this.f441097f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Throwable {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Bitmap bitmapE;
        int i16;
        int i17;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        e eVar = this.f441095d;
        eVar.getClass();
        q43.f loadParam = this.f441096e;
        kotlin.jvm.internal.o.g(loadParam, "loadParam");
        if (eo.i.b()) {
            System.currentTimeMillis();
            String strC = loadParam.c();
            if (x8.K0(strC) || !w6.k(strC)) {
                bitmapE = null;
            } else {
                q43.b bVar = eVar.f441099b;
                Bitmap bitmapB = bVar.b(loadParam);
                if (bitmapB == null) {
                    MMBitmapFactory$Options mMBitmapFactory$Options = new MMBitmapFactory$Options();
                    ((BitmapFactory.Options) mMBitmapFactory$Options).inJustDecodeBounds = true;
                    Bitmap bitmapD = com.tencent.mm.graphics.e.d(strC, mMBitmapFactory$Options);
                    if (bitmapD != null) {
                        m2.j("ChatImageLoaderImpl", "bitmap recycled %s", bitmapD);
                        bitmapD.recycle();
                    }
                    this.f441097f.b(loadParam, mMBitmapFactory$Options);
                    boolean z16 = t2.c(((BitmapFactory.Options) mMBitmapFactory$Options).outWidth, ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight) && ((BitmapFactory.Options) mMBitmapFactory$Options).outWidth > 480;
                    boolean z17 = t2.e(((BitmapFactory.Options) mMBitmapFactory$Options).outWidth, ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight) && ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight > 480;
                    if (z16 || z17) {
                        i16 = ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight;
                        i17 = ((BitmapFactory.Options) mMBitmapFactory$Options).outWidth;
                    } else {
                        i17 = TAVPlayer.VIDEO_PLAYER_HEIGHT;
                        i16 = 960;
                    }
                    int iA = com.tencent.mm.sdk.platformtools.l.a(strC);
                    if (iA != 90 && iA != 270) {
                        int i18 = i16;
                        i16 = i17;
                        i17 = i18;
                    }
                    Bitmap bitmapO = x.O(strC, i17, i16, false);
                    if (bitmapO == null) {
                        m2.e("ChatImageLoaderImpl", "extractThumbNail fail, temBmp is null, filePath = " + strC, null);
                        bitmapE = null;
                    } else {
                        bitmapB = x.s0(bitmapO, iA);
                        bVar.a(loadParam, bitmapB);
                        System.currentTimeMillis();
                        w6.l(strC);
                    }
                }
                bitmapE = bitmapB;
            }
        } else {
            bitmapE = com.tencent.mm.graphics.e.e(a3.f181960a.getResources(), R.drawable.bkr);
        }
        q43.f fVar = this.f441096e;
        us4.i.c(eVar.f441101d, null, new c(bitmapE != null, fVar, this.f441097f, new q43.h(bitmapE, null, fVar, 2, null), null), 1, null);
        return f0.f319900a;
    }
}
