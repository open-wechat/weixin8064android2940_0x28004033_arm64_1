package zj3;

import ah0.v;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.util.MultiMediaVideoChecker;
import com.tencent.mm.sdk.platformtools.m2;
import e80.x0;
import e80.y0;
import f12.o2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import y00.r0;

/* loaded from: classes12.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f445285a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f445286b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f445287c = oh5.h.a(e.f445284d);

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f445288d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f445289e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    public static r0 f445290f;

    public final void a(long j16, sj3.a aVar) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = f445289e;
        Long lValueOf = Long.valueOf(j16);
        Object linkedList = concurrentHashMap.get(lValueOf);
        if (linkedList == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (linkedList = new LinkedList()))) != null) {
            linkedList = objPutIfAbsent;
        }
        ((LinkedList) linkedList).add(aVar);
    }

    public final void b(long j16, String videoPath, AudioCacheInfo audioInfo) {
        o.g(videoPath, "videoPath");
        o.g(audioInfo, "audioInfo");
        ConcurrentHashMap concurrentHashMap = f445286b;
        if (concurrentHashMap.contains(Long.valueOf(j16))) {
            m2.j("MusicCacheManager", "[extractAudioTrack] already exist", null);
            return;
        }
        bv4.m mVarC = n0.c(w00.e.class);
        o.f(mVarC, "getService(...)");
        String strD = j9.f96800a.d("audio_".concat(v.t(j16)));
        long j17 = 0;
        if (c(strD)) {
            m2.j("MusicCacheManager", "[extractAudioTrack] audio exist, length = " + ((up4.a.f(strD) / 1024.0f) / 1024.0f) + "M, feedId=" + v.t(j16), null);
        } else {
            m2.j("MusicCacheManager", "[extractAudioTrack] destPath=" + strD + " track no exist, feedId=" + v.t(j16), null);
            bv4.m mVarC2 = n0.c(jb0.v.class);
            o.f(mVarC2, "getService(...)");
            if (((o2) ((jb0.v) mVarC2)).sa(videoPath, strD)) {
                m2.j("MusicCacheManager", "[extractAudioTrack] audio length = " + ((up4.a.f(strD) / 1024.0f) / 1024.0f) + 'M', null);
                bv4.m mVarC3 = n0.c(y0.class);
                o.f(mVarC3, "getService(...)");
                x0 x0VarA = MultiMediaVideoChecker.f147146a.a(strD);
                long j18 = x0VarA != null ? x0VarA.f219713d : 0L;
                if (x0VarA == null || j18 == 0 || !c(strD)) {
                    m2.j("MusicCacheManager", "[extractAudioTrack] no audio track", null);
                    strD = "";
                }
                j17 = j18;
            } else {
                strD = "";
            }
        }
        vj3.a aVar = new vj3.a(j16, strD, j17);
        concurrentHashMap.put(Long.valueOf(j16), aVar);
        audioInfo.f146505q = (int) j17;
        audioInfo.f146500i = strD;
        audioInfo.f146501m = true;
        d(strD.length() > 0, aVar);
    }

    public final boolean c(String str) {
        return up4.a.b(str) && up4.a.f(str) > 0;
    }

    public final void d(boolean z16, vj3.a aVar) {
        long j16 = aVar.f383480a;
        m2.j("MusicCacheManager", "[notifyVideoFinish] success:" + z16 + " key:" + v.t(j16), null);
        ConcurrentHashMap concurrentHashMap = f445289e;
        LinkedList linkedList = (LinkedList) concurrentHashMap.get(Long.valueOf(j16));
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((xj3.k) ((sj3.a) it.next())).d(z16, aVar);
            }
        }
        concurrentHashMap.remove(Long.valueOf(j16));
    }
}
