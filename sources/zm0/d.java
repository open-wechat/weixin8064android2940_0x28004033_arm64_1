package zm0;

import com.tencent.mm.hardcoder.HardCoderJNI;

/* loaded from: classes13.dex */
public final class d implements HardCoderJNI.HCPerfManagerThread {

    /* renamed from: a, reason: collision with root package name */
    public static final d f446271a = new d();

    @Override // com.tencent.mm.hardcoder.HardCoderJNI.HCPerfManagerThread
    public final Thread newThread(Runnable runnable, String str, int i16) {
        return new Thread(runnable, str);
    }
}
