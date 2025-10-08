package zx4;

import com.tencent.mm.autogen.mmdata.rpt.ChatImageWebSearchActionStruct;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes3.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f448063d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f448064e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f448065f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f448066g;

    public g(f fVar, int i16, int i17, long j16) {
        this.f448063d = fVar;
        this.f448064e = i16;
        this.f448065f = i17;
        this.f448066g = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArrO;
        f fVar = this.f448063d;
        if (w6.k(fVar.f448058f) && (bArrO = w6.O(fVar.f448058f, 0, -1)) != null) {
            try {
                String strB = z2.b(bArrO);
                kotlin.jvm.internal.o.f(strB, "getMD5String(...)");
                fVar.f448059g = strB;
            } catch (Exception unused) {
            }
            ChatImageWebSearchActionStruct chatImageWebSearchActionStruct = new ChatImageWebSearchActionStruct();
            chatImageWebSearchActionStruct.t(fVar.f448053a);
            chatImageWebSearchActionStruct.f52908e = this.f448064e;
            chatImageWebSearchActionStruct.f52909f = this.f448065f;
            chatImageWebSearchActionStruct.f52910g = fVar.f448054b;
            chatImageWebSearchActionStruct.r(String.valueOf(fVar.f448055c));
            chatImageWebSearchActionStruct.f52913j = fVar.f448056d;
            chatImageWebSearchActionStruct.p(fVar.f448057e);
            chatImageWebSearchActionStruct.s(fVar.f448059g);
            chatImageWebSearchActionStruct.f52916m = this.f448066g;
            chatImageWebSearchActionStruct.k();
        }
    }
}
