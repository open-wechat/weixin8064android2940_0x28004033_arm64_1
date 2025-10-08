package yn1;

import com.tencent.mm.sdk.platformtools.m2;
import dm.j;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class c implements xf5.a {

    /* renamed from: c */
    public static c f437909c;

    /* renamed from: a */
    public final Map f437910a = new ConcurrentHashMap();

    /* renamed from: b */
    public final j f437911b = new a(this);

    public static void a(c cVar, String str, int i16, int i17, String str2, boolean z16) {
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) cVar.f437910a;
        m2.j("XWeb.MM.FileDownloaderXWEBProxy", "updateDownloadState, mediaId:%s, state:%d, errCode:%d, errMsg:%s, containCallback:%b", str, numValueOf, numValueOf2, str2, Boolean.valueOf(concurrentHashMap.containsKey(str)));
        if (concurrentHashMap.containsKey(str)) {
            xf5.b bVar = ((b) concurrentHashMap.get(str)).f437907a;
            if (bVar == null) {
                m2.e("XWeb.MM.FileDownloaderXWEBProxy", "updateDownloadState, proxy_callback is null", null);
            } else if (i16 == 3) {
                bVar.a(str, ((b) concurrentHashMap.get(str)).f437908b, z16);
            } else {
                bVar.b(str, i17, z16);
            }
        }
    }
}
