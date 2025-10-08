package yi4;

import com.tencent.mm.modelbase.n1;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final n1 f437094a;

    /* renamed from: b, reason: collision with root package name */
    public final e f437095b;

    public f(n1 netSceneBase, e callback) {
        o.g(netSceneBase, "netSceneBase");
        o.g(callback, "callback");
        this.f437094a = netSceneBase;
        this.f437095b = callback;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return o.b(this.f437094a, fVar.f437094a) && o.b(this.f437095b, fVar.f437095b);
    }

    public int hashCode() {
        return (this.f437094a.hashCode() * 31) + this.f437095b.hashCode();
    }

    public String toString() {
        return "GetDownloadAppInfoRequest(netSceneBase=" + this.f437094a + ", callback=" + this.f437095b + ')';
    }
}
