package yl3;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes9.dex */
public final class u extends s {

    /* renamed from: e, reason: collision with root package name */
    public long f437707e;

    /* renamed from: f, reason: collision with root package name */
    public long f437708f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f437709g = true;

    /* renamed from: h, reason: collision with root package name */
    public int f437710h = -1;

    /* renamed from: i, reason: collision with root package name */
    public String f437711i = "";

    @Override // yl3.i
    public Object b(int i16, boolean z16, boolean z17, Continuation continuation) {
        return kotlinx.coroutines.l.g(p1.f293216c, new t(this, i16, null), continuation);
    }

    public final void e(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f437711i = value;
        this.f437710h = -1;
        this.f437709g = true;
        boolean z16 = x8.f182599a;
        this.f437708f = System.currentTimeMillis();
        ((ArrayList) this.f437700a).clear();
    }
}
