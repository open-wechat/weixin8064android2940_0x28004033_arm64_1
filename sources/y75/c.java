package y75;

import android.util.SparseArray;
import com.tencent.mm.plugin.voipmp.platform.f0;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a */
    public final i85.b f432802a;

    /* renamed from: b */
    public final b f432803b;

    /* renamed from: c */
    public final f0 f432804c;

    /* renamed from: d */
    public final SparseArray f432805d;

    public c(i85.b bufferManager, b resultHandler) {
        o.g(bufferManager, "bufferManager");
        o.g(resultHandler, "resultHandler");
        this.f432802a = bufferManager;
        this.f432803b = resultHandler;
        this.f432804c = f0.f167272b;
        this.f432805d = new SparseArray();
    }
}
