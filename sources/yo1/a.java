package yo1;

import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f438118a;

    /* renamed from: b, reason: collision with root package name */
    public final ByteBuffer f438119b;

    /* renamed from: c, reason: collision with root package name */
    public final long f438120c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f438121d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f438122e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f438123f;

    public a(b bVar, byte[] bArr, ByteBuffer byteBuffer, int i16, kotlin.jvm.internal.i iVar) {
        bArr = (i16 & 1) != 0 ? null : bArr;
        byteBuffer = (i16 & 2) != 0 ? null : byteBuffer;
        this.f438123f = bVar;
        this.f438118a = bArr;
        this.f438119b = byteBuffer;
        this.f438120c = System.currentTimeMillis();
        this.f438121d = true;
    }

    public final synchronized void a() {
        if (this.f438122e) {
            m2.j("MicroMsg.MTR.BufferManager", "already recyclered", null);
            return;
        }
        this.f438122e = true;
        this.f438121d = false;
        byte[] bArr = this.f438118a;
        if (bArr != null) {
            this.f438123f.a(bArr);
        } else {
            ByteBuffer byteBuffer = this.f438119b;
            if (byteBuffer != null) {
                this.f438123f.b(byteBuffer);
            }
        }
    }
}
