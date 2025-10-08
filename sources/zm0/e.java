package zm0;

import com.tencent.mm.hardcoder.HardCoderJNI;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f446272d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f446273e;

    public e(g gVar, di5.a aVar) {
        this.f446272d = gVar;
        this.f446273e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HardCoderJNI.stopPerformance(0);
        String serverAddr = HardCoderJNI.readServerAddr();
        HardCoderJNI.setCheckEnv((serverAddr == null || o.b(serverAddr, "")) ? false : true);
        int iInitHardCoder = HardCoderJNI.initHardCoder(serverAddr, 0, HardCoderJNI.CLIENT_SOCK, d.f446271a, null);
        m2.j(this.f446272d.f446277b, "Read remote persist.sys.hardcoder.name:" + serverAddr + " initHardCoder:" + iInitHardCoder, null);
        this.f446272d.f446278c = iInitHardCoder == 0;
        if (this.f446272d.f446278c) {
            WXHardCoderJNI.getInstance().getParameters(2, new c(this.f446272d, this.f446273e), new String[0]);
        }
    }
}
