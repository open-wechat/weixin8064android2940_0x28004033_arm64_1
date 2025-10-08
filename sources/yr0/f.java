package yr0;

import di5.l;
import java.util.List;
import kotlin.jvm.internal.o;
import wr0.n;
import wr0.p;
import wr0.v;

/* loaded from: classes6.dex */
public final class f extends v {

    /* renamed from: c */
    public final p f438931c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(List paths) {
        super(paths);
        o.g(paths, "paths");
        this.f438931c = p.f416761e;
    }

    @Override // wr0.v
    public n a(List imageUrls, l rawCompletionCallback) {
        o.g(imageUrls, "imageUrls");
        o.g(rawCompletionCallback, "rawCompletionCallback");
        return new d(imageUrls, null, rawCompletionCallback, null);
    }

    @Override // wr0.v
    public p d() {
        return this.f438931c;
    }

    @Override // wr0.v
    public Object e(String taskId, List generatedImagePath) {
        o.g(taskId, "taskId");
        o.g(generatedImagePath, "generatedImagePath");
        return new e(taskId, generatedImagePath);
    }
}
