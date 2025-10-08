package yb3;

import android.os.SystemClock;
import com.tencent.mm.protobuf.f;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wq4.ij4;
import wq4.p30;
import xb3.h;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lyb3/d;", "Lxb3/b;", "Lwq4/p30;", "Lwq4/ij4;", "", "cmdId", "<init>", "(Ljava/lang/String;)V", "plugin-newlife_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class d extends xb3.b<p30, ij4> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String cmdId) {
        super(cmdId);
        o.g(cmdId, "cmdId");
    }

    @Override // xb3.b
    public h a(f fVar) {
        ij4 ij4Var = new ij4();
        ij4Var.set(0, Long.valueOf(SystemClock.elapsedRealtime()));
        return new h(ij4Var, 0, null, 6, null);
    }
}
