package zv4;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.EOFException;

/* loaded from: classes8.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f447708d;

    public f(h hVar) {
        this.f447708d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            h.b(this.f447708d);
        } catch (EOFException e16) {
            m2.n("MicroMsg.UDRCheckerListener", e16, "", new Object[0]);
        }
    }
}
