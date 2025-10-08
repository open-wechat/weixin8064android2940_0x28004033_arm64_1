package ys;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes7.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug0.o f439012d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(ug0.o oVar) {
        super(0);
        this.f439012d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new LifecycleScope("Upload_FileAsyncSendFSC", this.f439012d, 4);
    }
}
