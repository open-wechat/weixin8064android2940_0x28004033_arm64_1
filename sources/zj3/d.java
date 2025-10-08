package zj3;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import y00.t0;

/* loaded from: classes12.dex */
public final class d implements t0 {

    /* renamed from: a */
    public final /* synthetic */ String f445282a;

    /* renamed from: b */
    public final /* synthetic */ AudioCacheInfo f445283b;

    public d(String str, AudioCacheInfo audioCacheInfo) {
        this.f445282a = str;
        this.f445283b = audioCacheInfo;
    }

    public void a(long j16, int i16, String path) {
        o.g(path, "path");
        f fVar = f.f445285a;
        m2.j("MusicCacheManager", "[onDownloadFinished] feedId:" + this.f445282a + " ret:" + i16 + " path:" + path + " isFileLegal:" + fVar.c(path), null);
        f.f445288d.remove(Long.valueOf(j16));
        if (i16 == 0) {
            fVar.b(j16, path, this.f445283b);
        } else {
            fVar.d(false, new vj3.a(j16, "", 0L));
        }
    }
}
