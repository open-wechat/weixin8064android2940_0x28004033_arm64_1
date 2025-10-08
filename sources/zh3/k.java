package zh3;

import android.media.ImageReader;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class k extends im0.g {
    public final boolean A;
    public final di5.p B;
    public final f0 C;
    public final f D;
    public long E;
    public final long F;
    public boolean G;
    public di5.l H;
    public di5.p I;

    /* renamed from: J, reason: collision with root package name */
    public ByteBuffer f444901J;

    /* renamed from: x, reason: collision with root package name */
    public final ArrayList f444902x;

    /* renamed from: y, reason: collision with root package name */
    public final int f444903y;

    /* renamed from: z, reason: collision with root package name */
    public final int f444904z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ArrayList imageList, long j16, long j17, km0.a aVar, Surface surface, int i16, int i17, boolean z16, int i18, di5.p pVar) {
        super(j16, j17, aVar, surface, i18, false);
        kotlin.jvm.internal.o.g(imageList, "imageList");
        this.f444902x = imageList;
        this.f444903y = i16;
        this.f444904z = i17;
        this.A = z16;
        this.B = pVar;
        f0 f0Var = new f0();
        this.C = f0Var;
        long j18 = 1000 / 15;
        this.F = j18;
        f0Var.f444893d = j18;
        if (this.f270877d == null && z16) {
            ImageReader imageReaderNewInstance = ImageReader.newInstance(i16, i17, 1, 3);
            kotlin.jvm.internal.o.d(imageReaderNewInstance);
            imageReaderNewInstance.setOnImageAvailableListener(new g(this), null);
            this.f270877d = imageReaderNewInstance.getSurface();
        }
        f fVar = new f(this.f270877d, f0Var);
        this.D = fVar;
        f0Var.f444890a = i16;
        f0Var.f444891b = i17;
        if (z16) {
            m2.j("MicroMsg.MediaCodecFakeDecoder", "init useX264Encoder width:%s, height:%s", Integer.valueOf(i16), Integer.valueOf(i17));
            if (i16 > 0 && i17 > 0 && this.f444901J == null) {
                this.f444901J = ByteBuffer.allocateDirect(i16 * i17 * 4);
            }
        }
        fVar.b();
        fVar.a(new h(this));
    }

    @Override // im0.g
    public void c() {
        super.c();
        f fVar = this.D;
        q3 q3Var = fVar.f444889f;
        if (q3Var == null) {
            m2.j("MicroMsg.Story.GLThread", "stop but handler is null", null);
        } else {
            q3Var.removeCallbacksAndMessages(null);
            fVar.f444889f.post(new e(fVar));
        }
    }

    @Override // im0.g
    public void d(boolean z16) {
        if (z16) {
            return;
        }
        m2.j("MicroMsg.MediaCodecFakeDecoder", "requestRender", null);
        if (this.G) {
            return;
        }
        this.D.a(new i(this));
    }

    @Override // im0.g
    public void e() {
        j jVar = new j(this);
        f fVar = this.D;
        fVar.a(jVar);
        m2.j("MicroMsg.MediaCodecFakeDecoder", "requestRender", null);
        if (this.G) {
            return;
        }
        fVar.a(new i(this));
    }
}
