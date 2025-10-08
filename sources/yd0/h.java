package yd0;

import android.graphics.Bitmap;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import lc0.y;
import wd5.i;

/* loaded from: classes13.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final q3 f434841a;

    /* renamed from: b, reason: collision with root package name */
    public final HandlerThread f434842b;

    /* renamed from: c, reason: collision with root package name */
    public Handler f434843c;

    /* renamed from: d, reason: collision with root package name */
    public HandlerThread f434844d;

    /* renamed from: e, reason: collision with root package name */
    public ImageReader f434845e;

    /* renamed from: f, reason: collision with root package name */
    public um0.h f434846f;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f434847g;

    /* renamed from: h, reason: collision with root package name */
    public int f434848h;

    /* renamed from: i, reason: collision with root package name */
    public int f434849i;

    /* renamed from: j, reason: collision with root package name */
    public y f434850j;

    /* renamed from: k, reason: collision with root package name */
    public int f434851k;

    /* renamed from: l, reason: collision with root package name */
    public int f434852l;

    /* renamed from: m, reason: collision with root package name */
    public final List f434853m = new ArrayList();

    public h() {
        int i16 = i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("FilterRenderHandlerThread", 5);
        this.f434842b = handlerThreadA;
        handlerThreadA.start();
        this.f434841a = new q3(handlerThreadA.getLooper());
    }

    public final Bitmap a() {
        Bitmap bitmap = this.f434847g;
        if (bitmap != null) {
            return bitmap;
        }
        o.o("inputBitmap");
        throw null;
    }
}
