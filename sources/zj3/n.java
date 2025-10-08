package zj3;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.vlog.model.i0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f445315a = new n();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f445316b = new ConcurrentHashMap();

    public final void a(i0 scene, AudioCacheInfo audioCacheInfo) {
        o.g(scene, "scene");
        o.g(audioCacheInfo, "audioCacheInfo");
        m2.j("MicroMsg.MusicPlayFirstFrameEventManager", "publishEvent " + scene + ' ' + audioCacheInfo, null);
        sj3.b bVar = (sj3.b) f445316b.get(scene);
        if (bVar != null) {
            ((xj3.c) ((oh5.n) ((fb4.c) bVar).f227685g).getValue()).a(audioCacheInfo.f146496e);
        }
    }

    public final void b(i0 scene) {
        o.g(scene, "scene");
        m2.j("MicroMsg.MusicPlayFirstFrameEventManager", "removeEvent " + scene, null);
        f445316b.remove(scene);
    }
}
