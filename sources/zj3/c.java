package zj3;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class c extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioCacheInfo f445280d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sj3.a f445281e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AudioCacheInfo audioCacheInfo, sj3.a aVar) {
        super(2);
        this.f445280d = audioCacheInfo;
        this.f445281e = aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((xj3.k) this.f445281e).d(((Boolean) obj).booleanValue(), new vj3.a(this.f445280d.f146496e, (String) obj2, 0L, 4, null));
        return f0.f319900a;
    }
}
