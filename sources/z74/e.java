package z74;

import com.tencent.mm.audio.mix.jni.AudioFFmpegDecodeJni;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;

/* loaded from: classes13.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f442442a = new e();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x028a A[Catch: all -> 0x032a, Exception -> 0x032d, TryCatch #14 {Exception -> 0x032d, all -> 0x032a, blocks: (B:60:0x0169, B:64:0x0173, B:66:0x0180, B:68:0x0185, B:78:0x01bd, B:80:0x01c2, B:81:0x01d9, B:83:0x01df, B:92:0x0209, B:94:0x0213, B:102:0x022c, B:105:0x0237, B:107:0x028a, B:110:0x0299, B:111:0x02d4, B:95:0x0218, B:97:0x021e, B:71:0x019c, B:73:0x01ad, B:74:0x01b1, B:76:0x01b7), top: B:148:0x0169 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0299 A[Catch: all -> 0x032a, Exception -> 0x032d, TryCatch #14 {Exception -> 0x032d, all -> 0x032a, blocks: (B:60:0x0169, B:64:0x0173, B:66:0x0180, B:68:0x0185, B:78:0x01bd, B:80:0x01c2, B:81:0x01d9, B:83:0x01df, B:92:0x0209, B:94:0x0213, B:102:0x022c, B:105:0x0237, B:107:0x028a, B:110:0x0299, B:111:0x02d4, B:95:0x0218, B:97:0x021e, B:71:0x019c, B:73:0x01ad, B:74:0x01b1, B:76:0x01b7), top: B:148:0x0169 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01df A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0202 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019c A[Catch: all -> 0x032a, Exception -> 0x032d, TryCatch #14 {Exception -> 0x032d, all -> 0x032a, blocks: (B:60:0x0169, B:64:0x0173, B:66:0x0180, B:68:0x0185, B:78:0x01bd, B:80:0x01c2, B:81:0x01d9, B:83:0x01df, B:92:0x0209, B:94:0x0213, B:102:0x022c, B:105:0x0237, B:107:0x028a, B:110:0x0299, B:111:0x02d4, B:95:0x0218, B:97:0x021e, B:71:0x019c, B:73:0x01ad, B:74:0x01b1, B:76:0x01b7), top: B:148:0x0169 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c2 A[Catch: all -> 0x032a, Exception -> 0x032d, TryCatch #14 {Exception -> 0x032d, all -> 0x032a, blocks: (B:60:0x0169, B:64:0x0173, B:66:0x0180, B:68:0x0185, B:78:0x01bd, B:80:0x01c2, B:81:0x01d9, B:83:0x01df, B:92:0x0209, B:94:0x0213, B:102:0x022c, B:105:0x0237, B:107:0x028a, B:110:0x0299, B:111:0x02d4, B:95:0x0218, B:97:0x021e, B:71:0x019c, B:73:0x01ad, B:74:0x01b1, B:76:0x01b7), top: B:148:0x0169 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e6 A[LOOP:0: B:37:0x00e1->B:84:0x01e6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0213 A[Catch: all -> 0x032a, Exception -> 0x032d, TryCatch #14 {Exception -> 0x032d, all -> 0x032a, blocks: (B:60:0x0169, B:64:0x0173, B:66:0x0180, B:68:0x0185, B:78:0x01bd, B:80:0x01c2, B:81:0x01d9, B:83:0x01df, B:92:0x0209, B:94:0x0213, B:102:0x022c, B:105:0x0237, B:107:0x028a, B:110:0x0299, B:111:0x02d4, B:95:0x0218, B:97:0x021e, B:71:0x019c, B:73:0x01ad, B:74:0x01b1, B:76:0x01b7), top: B:148:0x0169 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0218 A[Catch: all -> 0x032a, Exception -> 0x032d, TryCatch #14 {Exception -> 0x032d, all -> 0x032a, blocks: (B:60:0x0169, B:64:0x0173, B:66:0x0180, B:68:0x0185, B:78:0x01bd, B:80:0x01c2, B:81:0x01d9, B:83:0x01df, B:92:0x0209, B:94:0x0213, B:102:0x022c, B:105:0x0237, B:107:0x028a, B:110:0x0299, B:111:0x02d4, B:95:0x0218, B:97:0x021e, B:71:0x019c, B:73:0x01ad, B:74:0x01b1, B:76:0x01b7), top: B:148:0x0169 }] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13, types: [android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final z74.c a(java.lang.String r33, int r34, int r35, int r36) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 825
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z74.e.a(java.lang.String, int, int, int):z74.c");
    }

    public final c b(String str, int i16, int i17, int i18) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iDecode = AudioFFmpegDecodeJni.decode(i16, 1, 2, str, new d(byteArrayOutputStream, ((i18 * i16) / 1000) * 2, System.currentTimeMillis()));
        m2.j("MicroMsg.TingAudioDecoder", "onDecodeData result = " + iDecode, null);
        if (iDecode != 0) {
            m2.j("MicroMsg.TingAudioDecoder", "onDecodeData decode fail", null);
            return null;
        }
        if (byteArrayOutputStream.size() == 0) {
            return null;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        nk.d.a();
        kotlin.jvm.internal.o.d(byteArray);
        return new c(c(byteArray, 2, nk.d.f312422a), false, "", true);
    }

    public final float[] c(byte[] bArr, int i16, boolean z16) {
        int length = bArr.length - (bArr.length % i16);
        float[] fArr = new float[length / i16];
        int i17 = 0;
        if (i16 == 1) {
            while (i17 < length) {
                fArr[i17] = ((bArr[i17] & 255) - 128) * 0.0078125f;
                i17++;
            }
        } else if (i16 == 2) {
            ji5.i iVarK = ji5.p.k(ji5.p.l(0, length), 2);
            int i18 = iVarK.f280342d;
            int i19 = iVarK.f280343e;
            int i26 = iVarK.f280344f;
            if ((i26 > 0 && i18 <= i19) || (i26 < 0 && i19 <= i18)) {
                while (true) {
                    int i27 = bArr[i18] & 255;
                    int i28 = bArr[i18 + 1] & 255;
                    int i29 = z16 ? (i27 << 8) | i28 : i27 | (i28 << 8);
                    int i36 = i17 + 1;
                    fArr[i17] = ((short) i29) * 3.0517578E-5f;
                    if (i18 == i19) {
                        break;
                    }
                    i18 += i26;
                    i17 = i36;
                }
            }
        }
        return fArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int d(android.media.MediaExtractor r6) {
        /*
            r5 = this;
            int r0 = r6.getTrackCount()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L2b
            android.media.MediaFormat r3 = r6.getTrackFormat(r2)
            java.lang.String r4 = "getTrackFormat(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            java.lang.String r4 = "mime"
            java.lang.String r3 = r3.getString(r4)
            if (r3 == 0) goto L24
            java.lang.String r4 = "audio/"
            boolean r3 = wk5.i0.w(r3, r4, r1)
            r4 = 1
            if (r3 != r4) goto L24
            goto L25
        L24:
            r4 = r1
        L25:
            if (r4 == 0) goto L28
            return r2
        L28:
            int r2 = r2 + 1
            goto L6
        L2b:
            r6 = -1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: z74.e.d(android.media.MediaExtractor):int");
    }
}
