package zn3;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import dl.s2;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f446380d;

    /* renamed from: e */
    public final /* synthetic */ CheckResUpdateCacheFileEvent f446381e;

    public g(h hVar, CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent) {
        this.f446380d = hVar;
        this.f446381e = checkResUpdateCacheFileEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = this.f446381e;
        String filePath = checkResUpdateCacheFileEvent.f51400g.f214048c;
        o.f(filePath, "filePath");
        s2 s2Var = checkResUpdateCacheFileEvent.f51400g;
        h.aa(this.f446380d, filePath, s2Var.f214046a, s2Var.f214047b, s2Var.f214049d);
    }
}
