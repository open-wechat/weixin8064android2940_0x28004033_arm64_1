package zu1;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import vn.i1;

/* loaded from: classes13.dex */
public final class p extends MediaCodec.Callback {

    /* renamed from: a */
    public final /* synthetic */ q f447519a;

    public p(q qVar) {
        this.f447519a = qVar;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec codec, MediaCodec.CodecException e16) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(e16, "e");
        q qVar = this.f447519a;
        m2.e(qVar.f447521d, "onError, codec:" + codec + ", " + e16.isRecoverable() + ' ' + e16.isTransient() + ' ' + e16.getDiagnosticInfo(), null);
        if (e16.isRecoverable() || e16.isTransient()) {
            return;
        }
        String str = qVar.f447521d;
        m2.j(str, "sendDecoderEos", null);
        m2.j(str, "release", null);
        try {
            qVar.f447528k.quit();
            i1 i1Var = qVar.f447522e;
            if (i1Var != null) {
                i1Var.y();
            }
            i1 i1Var2 = qVar.f447522e;
            if (i1Var2 != null) {
                i1Var2.q();
            }
        } catch (Exception unused) {
        }
        di5.a aVar = qVar.f447472b;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec codec, int i16) {
        boolean z16;
        kotlin.jvm.internal.o.g(codec, "codec");
        q qVar = this.f447519a;
        m2.j(qVar.f447521d, "onInputBufferAvailable " + i16, null);
        if (i16 >= 0) {
            try {
                if (qVar.f447526i) {
                    return;
                }
                i1 i1Var = qVar.f447522e;
                ByteBuffer byteBufferJ = i1Var != null ? i1Var.j(i16) : null;
                if (byteBufferJ == null) {
                    m2.s(qVar.f447521d, "inputBuffer is null", null);
                    return;
                }
                byteBufferJ.clear();
                int iF = qVar.f447524g.f(byteBufferJ, 0);
                qVar.f447524g.a();
                byteBufferJ.position(0);
                long jB = qVar.f447524g.b();
                m2.j(qVar.f447521d, "sampleTime: " + jB + ", sampleSize: " + iF, null);
                if (jB > qVar.f447527j) {
                    qVar.f447527j = jB;
                }
                if (iF < 0 || jB < 0) {
                    m2.j(qVar.f447521d, "read sample end", null);
                    z16 = true;
                } else {
                    z16 = false;
                }
                qVar.f447526i = z16;
                i1 i1Var2 = qVar.f447522e;
                if (i1Var2 != null) {
                    i1Var2.p(i16, 0, iF, jB, z16 ? 4 : 0);
                }
            } catch (Exception e16) {
                m2.n(qVar.f447521d, e16, "onInputBufferAvailable", new Object[0]);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0070 A[Catch: Exception -> 0x00a3, TryCatch #1 {Exception -> 0x00a3, blocks: (B:51:0x0032, B:53:0x0036, B:55:0x0056, B:56:0x0059, B:60:0x0066, B:67:0x0076, B:74:0x009b, B:76:0x009f, B:65:0x0070, B:80:0x00a5, B:82:0x00a9), top: B:89:0x0032 }] */
    @Override // android.media.MediaCodec.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onOutputBufferAvailable(android.media.MediaCodec r10, int r11, android.media.MediaCodec.BufferInfo r12) {
        /*
            r9 = this;
            java.lang.String r0 = "presentationTimeUs: "
            java.lang.String r1 = "codec"
            kotlin.jvm.internal.o.g(r10, r1)
            java.lang.String r10 = "info"
            kotlin.jvm.internal.o.g(r12, r10)
            zu1.q r10 = r9.f447519a
            java.lang.String r1 = r10.f447521d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "onOutputBufferAvailable "
            r2.<init>(r3)
            r2.append(r11)
            java.lang.String r3 = ", flags "
            r2.append(r3)
            int r3 = r12.flags
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
            java.lang.String r1 = r10.f447521d
            r2 = 0
            if (r11 < 0) goto La5
            int r4 = r12.size     // Catch: java.lang.Exception -> La3
            if (r4 == 0) goto La5
            long r4 = r12.presentationTimeUs     // Catch: java.lang.Exception -> La3
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La3
            r6.<init>(r0)     // Catch: java.lang.Exception -> La3
            r6.append(r4)     // Catch: java.lang.Exception -> La3
            java.lang.String r0 = ", inputSampleTime: "
            r6.append(r0)     // Catch: java.lang.Exception -> La3
            long r7 = r10.f447527j     // Catch: java.lang.Exception -> La3
            r6.append(r7)     // Catch: java.lang.Exception -> La3
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> La3
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r3)     // Catch: java.lang.Exception -> La3
            vn.i1 r0 = r10.f447522e     // Catch: java.lang.Exception -> La3
            r6 = 1
            if (r0 == 0) goto L59
            r0.s(r11, r6)     // Catch: java.lang.Exception -> La3
        L59:
            zu1.q.d(r10, r12)     // Catch: java.lang.Exception -> La3
            boolean r11 = r10.f447526i     // Catch: java.lang.Exception -> La3
            if (r11 == 0) goto L70
            r7 = 0
            int r11 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r11 > 0) goto L6d
            long r7 = r10.f447527j     // Catch: java.lang.Exception -> La3
            int r11 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r11 >= 0) goto L6d
            goto L6e
        L6d:
            r6 = r2
        L6e:
            if (r6 == 0) goto L76
        L70:
            int r11 = r12.flags     // Catch: java.lang.Exception -> La3
            r11 = r11 & 4
            if (r11 == 0) goto Lb4
        L76:
            java.lang.String r11 = "receive eos!"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r3)     // Catch: java.lang.Exception -> La3
            java.lang.String r11 = "sendDecoderEos"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r3)     // Catch: java.lang.Exception -> La3
            java.lang.String r11 = "release"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r3)     // Catch: java.lang.Exception -> La3
            android.os.HandlerThread r11 = r10.f447528k     // Catch: java.lang.Exception -> L9b
            r11.quit()     // Catch: java.lang.Exception -> L9b
            vn.i1 r11 = r10.f447522e     // Catch: java.lang.Exception -> L9b
            if (r11 == 0) goto L94
            r11.y()     // Catch: java.lang.Exception -> L9b
        L94:
            vn.i1 r11 = r10.f447522e     // Catch: java.lang.Exception -> L9b
            if (r11 == 0) goto L9b
            r11.q()     // Catch: java.lang.Exception -> L9b
        L9b:
            di5.a r10 = r10.f447472b     // Catch: java.lang.Exception -> La3
            if (r10 == 0) goto La2
            r10.invoke()     // Catch: java.lang.Exception -> La3
        La2:
            return
        La3:
            r10 = move-exception
            goto Lad
        La5:
            vn.i1 r10 = r10.f447522e     // Catch: java.lang.Exception -> La3
            if (r10 == 0) goto Lb4
            r10.s(r11, r2)     // Catch: java.lang.Exception -> La3
            goto Lb4
        Lad:
            java.lang.String r11 = "onOutputBufferAvailable"
            java.lang.Object[] r12 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r10, r11, r12)
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zu1.p.onOutputBufferAvailable(android.media.MediaCodec, int, android.media.MediaCodec$BufferInfo):void");
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec codec, MediaFormat format) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(format, "format");
        q qVar = this.f447519a;
        m2.j(qVar.f447521d, "onOutputFormatChanged " + format, null);
        qVar.f447523f = format;
    }
}
