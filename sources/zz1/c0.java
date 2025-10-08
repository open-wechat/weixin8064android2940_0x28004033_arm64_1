package zz1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import rd5.t0;

/* loaded from: classes4.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f448336a = new c0();

    /* renamed from: b, reason: collision with root package name */
    public static final x0 f448337b = y0.a(new f2(((t0) t0.f344539d).o("MicroMsg.SyncDBCoreCoroutines")));

    public final e1 a(String str, di5.p block) {
        kotlin.jvm.internal.o.g(block, "block");
        m2.j("MicroMsg.SyncDBCoreCoroutines", "[launchAsync] start[" + str + ']', null);
        return kotlinx.coroutines.l.b(f448337b, null, null, new b0(block, null), 3, null);
    }
}
