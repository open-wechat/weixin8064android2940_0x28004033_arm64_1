package yi3;

import android.media.MediaMetadataRetriever;
import bv4.n0;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.autogen.mmdata.rpt.CameraEditorSessionActionStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import wk5.i0;

/* loaded from: classes13.dex */
public final class d {

    /* renamed from: a */
    public static final d f437062a = new d();

    /* renamed from: b */
    public static boolean f437063b;

    /* renamed from: c */
    public static boolean f437064c;

    /* renamed from: d */
    public static long f437065d;

    /* renamed from: e */
    public static b f437066e;

    /* renamed from: f */
    public static b f437067f;

    public final void a() {
        f437063b = false;
        f437064c = false;
        f437065d = 0L;
        f437066e = null;
        f437067f = null;
        e.f437069b = null;
        e.f437070c = "";
        e.f437071d = "";
        e.f437072e = "";
        e.f437073f = 0;
        h.f437076a.m(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x00d8 A[PHI: r5
  0x00d8: PHI (r5v9 java.lang.String) = (r5v7 java.lang.String), (r5v8 java.lang.String) binds: [B:88:0x00d6, B:91:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final yi3.b b(java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yi3.d.b(java.lang.String):yi3.b");
    }

    public final b c(String str) throws Throwable {
        b bVar = new b(0L, 0L, 0L, null, 0L, 31, null);
        MediaMetadataRetriever mediaMetadataRetriever = null;
        fo.d dVar = null;
        try {
            if (str.length() == 0) {
                m2.s("MicroMsg.RecordVideo.CameraEditorReporter", "filePath empty", null);
                return bVar;
            }
            try {
                fo.d dVar2 = new fo.d();
                try {
                    dVar2.setDataSource(str);
                    String strExtractMetadata = dVar2.extractMetadata(12);
                    b bVar2 = new b(w6.l(str), x8.O(dVar2.extractMetadata(18), 0), x8.O(dVar2.extractMetadata(19), 0), strExtractMetadata != null ? i0.r(strExtractMetadata, "video/", "", false) : Platform.UNKNOWN, x8.O(dVar2.extractMetadata(9), 0));
                    try {
                        dVar2.release();
                    } catch (IOException unused) {
                    }
                    bVar = bVar2;
                    mediaMetadataRetriever = strExtractMetadata;
                } catch (Exception e16) {
                    e = e16;
                    dVar = dVar2;
                    m2.s("MicroMsg.RecordVideo.CameraEditorReporter", "getVideoInfo error: %s", e.toString());
                    mediaMetadataRetriever = dVar;
                    if (dVar != null) {
                        try {
                            dVar.release();
                            mediaMetadataRetriever = dVar;
                        } catch (IOException unused2) {
                        }
                    }
                    return bVar;
                } catch (Throwable th6) {
                    th = th6;
                    mediaMetadataRetriever = dVar2;
                    if (mediaMetadataRetriever != null) {
                        try {
                            mediaMetadataRetriever.release();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e17) {
                e = e17;
            }
            return bVar;
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public final CameraEditorSessionActionStruct d(int i16, long j16, String str, int i17) {
        CameraEditorSessionActionStruct cameraEditorSessionActionStruct = new CameraEditorSessionActionStruct();
        cameraEditorSessionActionStruct.f52814d = 1;
        boolean z16 = f437063b;
        cameraEditorSessionActionStruct.f52815e = z16 ? 1 : 0;
        cameraEditorSessionActionStruct.f52816f = f437064c ? 1 : 0;
        cameraEditorSessionActionStruct.f52817g = z16 ? 1 : i17 == 0 ? 2 : 3;
        cameraEditorSessionActionStruct.f52818h = i16;
        if (z16) {
            cameraEditorSessionActionStruct.f52820j = cameraEditorSessionActionStruct.b("CameraEnterSessionID", e.f437071d, true);
            cameraEditorSessionActionStruct.f52821k = cameraEditorSessionActionStruct.b("CameraSessionID", e.f437070c, true);
        }
        cameraEditorSessionActionStruct.f52822l = cameraEditorSessionActionStruct.b("EditSessionID", String.valueOf(f437065d), true);
        cameraEditorSessionActionStruct.f52823m = cameraEditorSessionActionStruct.b("ChatUserName", str, true);
        cameraEditorSessionActionStruct.f52824n = e(str);
        cameraEditorSessionActionStruct.f52825o = cameraEditorSessionActionStruct.b("SvrMsgID", String.valueOf(j16), true);
        return cameraEditorSessionActionStruct;
    }

    public final int e(String str) {
        if (d3.E4(str)) {
            return ((hw.a) ((iw.i) n0.c(iw.i.class))).aa(str);
        }
        return 0;
    }
}
