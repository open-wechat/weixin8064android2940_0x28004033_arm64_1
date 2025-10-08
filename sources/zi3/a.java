package zi3;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import dl.s2;

/* loaded from: classes10.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f445063d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CheckResUpdateCacheFileEvent f445064e;

    public a(b bVar, CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent) {
        this.f445063d = bVar;
        this.f445064e = checkResUpdateCacheFileEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = this.f445064e;
        String filePath = checkResUpdateCacheFileEvent.f51400g.f214048c;
        kotlin.jvm.internal.o.f(filePath, "filePath");
        s2 s2Var = checkResUpdateCacheFileEvent.f51400g;
        this.f445063d.l(filePath, s2Var.f214046a, s2Var.f214047b, s2Var.f214049d);
    }
}
