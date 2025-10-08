package yn1;

import com.tencent.mm.sdk.platformtools.m2;
import dm.f;
import dm.g;
import dm.j;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class a implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f437906d;

    public a(c cVar) {
        this.f437906d = cVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, f fVar, g gVar, boolean z16) {
        if (fVar != null) {
            fVar.toString();
        }
        if (gVar != null) {
            gVar.toString();
        }
        if (i16 == -21006) {
            m2.j("XWeb.MM.FileDownloaderXWEBProxy", "duplicate request, ignore this request, mediaId:%s", str);
            return 0;
        }
        if (i16 != 0) {
            m2.e("XWeb.MM.FileDownloaderXWEBProxy", "cdnCallback, start failed:%d, mediaId:%s", Integer.valueOf(i16), str);
            c.a(this.f437906d, str, 4, i16, null, false);
            return 0;
        }
        if (fVar == null) {
            if (gVar != null) {
                int i17 = gVar.field_retCode;
                if (i17 != 0) {
                    m2.e("XWeb.MM.FileDownloaderXWEBProxy", "cdnCallback, download fail, mediaId:%s, retCode:%d, sceneResult:%s", str, Integer.valueOf(i17), gVar);
                    c.a(this.f437906d, str, 4, gVar.field_retCode, null, gVar.field_isResume);
                } else {
                    m2.j("XWeb.MM.FileDownloaderXWEBProxy", "cdnCallback, download success, mediaId:%s", str);
                    c.a(this.f437906d, str, 3, 0, null, gVar.field_isResume);
                }
            }
            return 0;
        }
        long j16 = fVar.field_finishedLength;
        long j17 = fVar.field_toltalLength;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f437906d.f437910a;
        concurrentHashMap.containsKey(str);
        if (concurrentHashMap.containsKey(str)) {
            xf5.b bVar = ((b) concurrentHashMap.get(str)).f437907a;
            if (bVar == null) {
                m2.e("XWeb.MM.FileDownloaderXWEBProxy", "updateProgressChange, proxy_callback is null", null);
            } else {
                bVar.c(str, j16, j17);
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
