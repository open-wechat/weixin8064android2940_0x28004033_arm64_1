package yc5;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes11.dex */
public class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorService f434789a = Executors.newSingleThreadExecutor();

    @Override // yc5.a
    public void submit(Runnable runnable) {
        this.f434789a.submit(runnable);
    }
}
